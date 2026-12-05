# Ders 1 Çalışma Özeti

## Genel Konular

- Satış İşlemi Kullanım Senaryosu Metninden Kullanım Senaryosu Şemasının Çizilmesi
  - Market kasası (satış noktası) örneğinde "Satış İşlemi" kullanım öyküsü ele alındı: birincil aktör kasiyer; ilgililer kasiyer, satıcı ve müşteri; ön koşul "kasiyerin kimliği doğrulanır"; son koşullar "ödeme tahsil edilir, satış kaydedilir, fiş yazılır" (ekrandan, 00:15:00).
  - Şemada yalnız her kullanım senaryosunun birincil aktörü gösterilir. İlgililer ve ilgi alanlarında geçen diğer aktörler şemayı karmaşıklaştırdığı için eklenmez; ancak başka bir kullanım senaryosunun birincil aktörüyse o senaryoyla birlikte çizilir.
  - Aktör ile kullanım senaryosu arasındaki etkileşim (*interaction*) düz çizgiyle, oksuz çizilir.
  - Ön koşul (login) ve her satışta mutlaka yapılan adımlar (yeni satış başlatma, ödeme tahsili, fiş basma) `«include»` ilişkisiyle bağlandı. Her ödemede olmayan provizyon ve ödeme türleri (nakit, kredi kartı, yemek kartı) ödeme tahsilinin varyasyonu olarak `«extend»` ile bağlandı (ekrandan, 00:35:00).
  - Fişi sistemin (kasanın) bastığı düşünülerek "Fiş basma" senaryosunun birincil aktörü olarak "Sistem" aktörü eklendi (ekrandan, 00:25:00).
  - Yemek kartında normal fiş yerine makbuz basıldığı için "Makbuz basma" senaryosu eklendi: yemek kartı ile ödeme makbuz basmayı içerir (`«include»`), makbuz basma da fiş basmanın varyasyonudur (`«extend»`) (ekrandan, 00:40:00).
- Kullanım Senaryoları Arasında Kalıtım (Genelleme)
  - UML kullanım senaryosu şemalarında sınıf şemasındaki kalıtım okunun (*generalization*) aynısı kullanılabilir. Alt kullanım senaryosu üst senaryonun bütün adımlarını içerir, bazı adımları değiştirebilir ya da yeni adımlar ekleyebilir.
  - Makbuz basma, fiş basmanın özelleşmiş hâli olarak kalıtımla da gösterilebilir: kalemler aynı biçimde yazılır, yalnız matbu başlık bilgisi basılmaz (bazı adımlar "override" edilir). Hoca bu örnekte `«extend»` gösterimini tercih ettiğini, kalıtımın da yanlış olmayacağını söyledi.
  - Sınıflar arası kalıtım örneği bulmak kolaydır (kalem, tükenmez kalem, versatil kalem; yapıştırıcı ve alt türleri), kullanım senaryoları arası kalıtıma ise nadiren gerek duyulur.
- Nesneye Yönelik Çözümlemede Sınıfların Belirlenmesi
  - Kullanıcı gereksinimleri belgesi ve kullanım senaryosu metinlerindeki isimler (*noun*) taranarak aday sınıflar elde edilir (ekrandan, 01:05:00).
  - Aday, şu üç kuraldan birini sağlamalıdır (ekrandan, 01:05:00):
    - Saklanan bilgi: Sistemin çalışması süresince bu varlığın durumu saklanmalıdır.
    - Gereksinim duyulan hizmetler: Bu varlığın hizmetlerine ihtiyaç duyan başka varlıklar vardır.
    - Gerekli varlıklar: Problemin çözümü ile ilgili bilgi üreten veya problemin çözümü için bilgi tüketen varlıklar.
  - Kuralları sağlamayan adaylar başka bir sınıfın üye alanı olarak değerlendirilebilir (sınıftan üye alana "demote" etmek).
- Market Kasası Örneğinde Aday Sınıfların Değerlendirilmesi
  - Derste oluşturulan aday listesi ve kararlar (ekrandan, 02:05:00):

    | Aday | Karar | Gerekçe |
    |---|---|---|
    | Kasa | + | Üç kuralı da sağlar |
    | Alış-veriş | − | Satış ile eş anlamlı |
    | Rapor | − | Aslında olur, basitlik için alınmadı |
    | Müşteri | − | Mevcut gereksinimlerde yok; sadakat uygulaması olsaydı olurdu |
    | Fiş | − | Mevcut gereksinimlerde yok; fiş/fatura ayrımı olsaydı olurdu |
    | Satış | + | Satılanlar saklanmalı, toplam ve fiş için gerekli |
    | KDV | − | Ürünün üye alanı |
    | Şube | + | Fiş başlığındaki şube bilgileri ve ürün kataloğu |
    | Kasiyer | + | Login durumu ve kullanıcı bilgileri saklanır |
    | Ürün | + | Barkod, tanım, fiyat, KDV saklanır; başka sınıflar hizmetine ihtiyaç duyar |
    | Ödeme | + | Toplam hesaplanınca tahsilat/provizyon için gerekli |
    | Barkod | − | Ürünün üye alanı |
    | Ürün tanımı | − | Ürünün üye alanı |
    | Fiyat | − | Ürünün üye alanı |
    | Toplam bedel | − | Ödemenin üye alanı (derste soru işaretiyle bırakıldı) |
    | Mal | − | Ürün ile eş anlamlı |

  - Eş anlamlı adaylardan daha kısa ve anlamlı olan seçilir; müşterinin terimleriyle konuşmak önemlidir.
- Alan Modeli (Sınıf Şeması) ve İlişkilerin Belirlenmesi
  - Sınıflar Violet UML aracında çizildi; ilişki türleri sahiplik, kullanma ve kalıtımdır. Her sınıfın en az bir üye alanı olmalıdır; ilişkiler de üye alan olarak kendini gösterir.
  - Derste çizilen model (ekrandan, 02:10:00): Kasa 1 → * Satış; Şube 1 ◇ 1..* Kasa (her şubede en az bir kasa); Kasa 1 → 0..1 Kasiyer (login yoksa boş); Satış * → 1 Kasiyer; Şube 1 → * Ürün (tek yönlü, ürün hangi şubede satıldığını bilmek zorunda değil); Satış 1 → 1..* SatışKalemi; SatışKalemi 1 → 1 Ürün; Satış 1 → 1 Ödeme.
  - Üye alanlar: Ürün (tanım, barkod: String; fiyat, KDV: double), Satış (tarih: Date), SatışKalemi (adet: int), Kasa (şubesi: Şube), Şube (kasalar: LinkedList<Kasa>).
  - Barkod, başında sıfır ya da harf olabildiği ve sayısal türe sığmayabildiği için `String` tutulur.
- Satış Kalemi Örüntüsü ve "Primitive Obsession" Kod Kusuru
  - Adet üründe tutulursa her yeni satış önceki satışın adedinin üzerine yazar ve geçmiş satışlar tutarsız görünür.
  - Satışta paralel diziler (`ürünler[]`, `adetler[]`) tutmak çalışır ama "Primitive Obsession" adlı kod kusurudur (*code smell*); doğru modelleme değildir.
  - Doğru çözüm ara sınıf: Satış birden fazla SatışKalemi içerir, her SatışKalemi bir ürünle ilişkilidir ve adet onda tutulur. Aynı örüntü müşteri–abonelik–tarife ilişkisinde de görülür.
- Nesneye Yönelik Tasarıma Giriş
  - Tasarım "nasıl?" sorusuna yanıt arar; analizdeki alan modeli yardımcı nesnelerle zenginleştirilir. İşlem grupları nesne tasarımı (problem alanı nesneleri) ve sistem tasarımıdır (alt yapı ve gereçler) (ekrandan, 02:15:00).
  - Sistem katmanı bileşenleri: yazılım mimarisi (istemci-sunucu, eşler arası, olay tabanlı vb.), kullanıcı arayüzü, veri yönetimi, ağ programlama. Bu katman çoğunlukla hazır altyapılarla (framework) kurulur; dersin odağı nesne tasarımıdır.
  - İyi tasarımın öznel ölçütleri: problemle aynı düzeyde parçalara ayrılabilirlik, birleştirilebilirlik, anlaşılabilirlik, süreklilik (küçük değişikliklerin az sınıfa yayılması) ve koruma (büyük değişikliklerin az yayılması).
- Bağlaşım (*Coupling*) ve Uyum (*Cohesion*)
  - Bağlaşım, bir parçanın ilişkide olduğu diğer parçaların (sınıfların, nesnelerin değil) sayısıdır; düşük olması istenir. Uyum, bir parçanın sorumluluklarının birbirine yakın alanda olma düzeyidir; yüksek olması istenir.
  - İki tasarımın bağlaşım karşılaştırması toplam ve en büyük bağlaşım ölçütleriyle yapıldı; dolaylı bağlaşım yarım ağırlıkla katıldığında ölçütler çelişti (ekrandan, 02:30:00).
  - Kalıcılık (veritabanı) örneğinde ayrı bir veritabanı sınıfı (V) içeren tasarım daha fazla bağlaşıma rağmen daha yüksek uyum ve katmanlı mimari sağladığı için seçildi (ekrandan, 02:40:00).
  - Tasarım kalıpları (*design patterns*): modellemede sık karşılaşılan problemlere doğru, esnek çözüm önerileri. Yazılım geliştirme alanında çalışacak herkesin bilmesi gerektiği vurgulandı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kullanım Senaryosu Şeması Bir Akış Şeması Değildir
  - Şema işlerin akış sırasını anlatmaz. Kasiyerden login'e, login'den satışa ok çizmek yanlıştır; aktörden kullanım senaryosuna yalnız düz çizgi çizilir.
  - Bu nedenle fiş basma "Satış include Fiş basma" olarak çizildi, "Ödeme tahsil → Fiş basma" diye çizilmedi.
- Include ve Extend Yönleri
  - Değerlendirmede en az bir `«include»` ve en az bir `«extend»` olup olmadığına ve bütün okların doğru yönde olup olmadığına bakılır. Kararsız kalıp okların yarısını bir yöne, yarısını öbür yöne çizmek konunun bilinmediğini gösterir.
  - Hem etiketin hem ok yönünün doğru ve tutarlı olması gerekir: `«include»` temel senaryodan dahil edilene, `«extend»` varyasyondan temel senaryoya doğru çizilir.
- Kopuk Adacıklar
  - Kullanım senaryosu şemasında birbirine bağlı olmayan adacıklar bir eksiklik işareti olabilir, ama her zaman hata değildir.
  - Sınıf şemasında ise adacık olmamalıdır; bütün program bileşenleri bir şekilde ilişkilidir, adacık bir şeyin unutulduğunu gösterir.
- Çift Yönlü İlişkilerden Kaçınma
  - Çift yönlü ilişkilerde tutarlılığı korumak daha fazla iş gerektirir. Temel ihtiyaçlar tek yönlü ilişkiyle karşılanabiliyorsa tek yönlü tercih edilir.
  - Kasiyerin yaptığı satışları bulmak için kasadaki satışları tek tek taramak biraz daha verimsizdir; ama bu sorgu sık yapılmadığı için kabul edilebilir.
- Adet Bilgisinin Yeri
  - Adet bilgisini ürüne koymak geçmiş satışları bozar; paralel diziler ise kod kusurudur. Ara sınıf (SatışKalemi) en doğru yerdir.
- Uyum, Bağlaşım Metriğinden Önce Gelebilir
  - Veritabanı örneğinde bağlaşım sayısı yanıltıcı oldu. Veritabanı değiştiğinde (ör. ticari bir veritabanından açık kaynak birine geçildiğinde) birinci tasarımda yüzlerce iş mantığı sınıfı, ikincisinde yalnız V sınıfı değişir.

## Kısa Tekrar Notları

- Aktör–kullanım senaryosu bağlantısı: düz çizgi, ok yok.
- `«include»`: her durumda yapılan adım (ön koşul login, yeni satış başlatma, ödeme tahsili, fiş basma).
- `«extend»`: yalnız bazı durumlarda yapılan varyasyon (provizyon, nakit / kredi kartı / yemek kartı, makbuz basma).
- Kullanım senaryoları arasında kalıtım mümkün ama nadiren gerekir.
- Sınıf bulma: isimleri tara, üç kuraldan (saklanan bilgi, gereksinim duyulan hizmetler, gerekli varlıklar) birini sağlayanı sınıf yap, sağlamayanı üye alan yap.
- Eş anlamlıları ele (alış-veriş = satış, mal = ürün).
- Market modelinde sınıflar: Kasa, Satış, SatışKalemi, Ürün, Şube, Kasiyer, Ödeme.
- Adet SatışKalemi'nde, toplam bedel Ödeme'de tutulur.
- Paralel ilkel dizi kullanmak "Primitive Obsession" kod kusurudur.
- İyi tasarım: düşük bağlaşım, yüksek uyum. Genelde biri ötekini getirir.
- Bağlaşım ölçütleri: toplam bağlaşım, en büyük bağlaşım; dolaylı bağlaşım katılıp katılmayacağı kalite politikasına bağlıdır.
- Kalıcılık işini ayrı bir sınıfa vermek katmanlı mimari ve yüksek uyum sağlar.

## Detaylı Açıklamalar

- Kullanım senaryosu şemasının metinden çizilmesi: Derste önceki haftalarda yazılan "Satış İşlemi" kullanım öyküsü adım adım şemaya aktarıldı. İlk olarak birincil aktör (kasiyer) ve ana senaryo (satış) çizildi. Ön koşul olan kimlik doğrulama, her satışta zorunlu olduğu için "Satış `«include»` Login" olarak bağlandı. Login'in de bir birincil aktörü olmalıdır; kasiyer ile login arasındaki çizgi eklendi. Ana öyküdeki "yeni bir satış işlemi başlatır" adımının ayrıntısı (hangi tuşa basılacağı vb.) ayrı yazılacağı için "Yeni satış başlatma" senaryosu `«include»` ile eklendi. Satış kalemi oluşturma ve toplam hesaplama gibi adımlar senaryo metninde ayrıntılı yazıldığından ayrı senaryo yapılmadı. Geçersiz barkod ve ürün silme gibi alternatif akışlar, aynı metinde ayrıntılı tarif edildiği için ayrıca gösterilmedi; ayrıntıları başka bir yerde yazılsaydı `«extend»` ile satışa bağlanacaktı.
- Ödeme ve fiş varyasyonları: Ödeme tahsili her satışta yapıldığı için `«include»` ile bağlandı. Kredi kartı ve yemek kartı ödemelerinde provizyon alınır, nakitte alınmaz; bu yüzden provizyon `«extend»` ile gösterildi. Nakit, kredi kartı ve yemek kartı ödeme tahsilinin varyasyonları olarak `«extend»` oklarıyla ödeme tahsiline bağlandı (ekrandan, 00:35:00). Yemek kartı ödemesinde normal fiş yerine logolu, matbu bir makbuz basılır. Bu durum iki ilişkiyle modellendi: "Yemek Kartı `«include»` Makbuz basma" ve "Makbuz basma `«extend»` Fiş basma" (ekrandan, 00:40:00). Şema şöyle okunur: satışta fiş basılır, bazı durumlarda fiş yerine makbuz basılır ve yemek kartıyla yapılan ödemelerde makbuz mutlaka basılır.
- Sınıfların belirlenmesi: Analizin son aşamasında problem alanındaki varlıklar, nitelikleri ve aralarındaki ilişkiler sınıf şemasıyla belirlenir. Varlıkların bir adı olduğu için gereksinim belgesindeki isimler işaretlenir. İlk turda çekinmeden bütün isimler alınır, sonra üç kurala göre elenir. Sıfatlar genelde bir varlığın niteliğini, yani bir üye alanı gösterir. Ancak sıfat aramaya gerek yoktur; isimleri değerlendirirken üye alanlar zaten ortaya çıkar. Derste önce gereksinim metninden (kasa, alış-veriş, rapor, müşteri, fiş, satış, KDV, şube), sonra kullanım senaryosu metninden (kasiyer, ürün, ödeme, barkod, satış kalemi, ürün tanımı, fiyat, toplam bedel, mal) adaylar çıkarıldı (ekrandan, 01:10:00). Harici bütçe ve envanter sistemleri ve merkez sunucu, problemi odaklı tutmak için kapsam dışı bırakıldı.
- Adayların gerekçeleri: Kasa, satışları saklar, barkod okuma ve ürün silme gibi modları vardır ve bilgi üretir; üç kuralı da sağlar. Rapor, biçim ayarları (kenar boşlukları, grafikler) ve dönemsel sorgular düşünülürse alınabilirdi, ama problemi odaklı tutmak için alınmadı. Müşteri yalnız sadakat kartı uygulaması olsaydı gerekirdi (ad, telefon gibi bilgiler, kampanyalar); mevcut gereksinimlerde yoktur. Fiş, saklanan bilgilerden üretilen bir çıktıdır ve kendine özgü biçimi yoktur; fiş/makbuz/fatura ayrımı dahil edilseydi alınabilirdi. Şube, fiş başlığındaki firma, şube adı ve adresi bilgileri ile ürün kataloğunu tutma sorumluluğu nedeniyle alındı. Hoca bu aşamada şubenin üç kuraldan ikisini sağladığını, tasarımda üçüncüsünün de ortaya çıkacağını belirtti. Kasiyer, fişe adı yazılacağı ve login durumu tutulacağı için alındı; hoca ders notundaki çözümde kasiyerin yer almadığını, login burada devreye alındığı için eklendiğini söyledi.
- Sınıf şemasının kurulması: Kasa ile Satış arasında 1 → * ilişki kuruldu (o gün hiç satış olmayabilir). Şube ile Kasa arasında, kasanın şubenin demirbaşı olması ve taşınma/bakım kurallarının bulunabilmesi nedeniyle parça-bütün (elmas) ilişkisi ve 1..* nicelik kullanıldı. Kasa ile Kasiyer arasında 0..1 ilişki vardır: login yoksa değer boştur. Satış ile Kasiyer arasında da "bu satışı hangi kasiyer yaptı" sorusu için tek yönlü ilişki kuruldu. Ürün, hangi şubelerde satıldığını bilmek zorunda olmadığı için Şube'den Ürün'e tek yönlü 1 → * ilişki kuruldu. Ürüne elmas konsaydı "bir ürün yalnız bir şubede satılır" anlamı çıkardı (ekrandan, 02:00:00).
- Satış kalemi tartışması: Adet önce Ürün'e konmaya çalışıldı. Bir müşteri 24 şişe su, sonraki müşteri 1 şişe aldığında üründeki adet her seferinde değişir. Geçmişe dönük hesapta bütün satışlar son yazılan adetle satılmış gibi görünür. Satışa tek bir adet alanı konamaz, çünkü bir satış birden fazla ürün içerir. Satışa `ürünler[]` ve `adetler[]` paralel dizileri koymak aynı indis üzerinden çalışabilir (ekrandan, 01:55:00), ama bu "Primitive Obsession" kod kusurudur. Hoca *code smell* terimini "kod kusuru" diye çevirdiğini söyledi: hata değildir, kullanılan programlama yaklaşımının önerilerine uymayan, esnek olmayan bir çözümdür. Doğru çözümde Satış ile Ürün arasındaki ilişki kırılır, araya SatışKalemi sınıfı girer. Adet SatışKalemi'nin üye alanıdır. Hoca, müşterinin terimini (satış kalemi) kullanmanın daha sonra müşteriyle aynı dili konuşmayı kolaylaştıracağını söyledi. Aynı örüntü servis sağlayıcı örneğinde de vardır: müşteri ile tarife doğrudan ilişkilendirilmez. Arada başlangıç ve bitiş tarihlerini tutan bir Abonelik sınıfı bulunur.
- Ders notundaki alan modeliyle karşılaştırma: Ders notundaki model (ekrandan, 02:10:00) şöyledir: SatışKalemi (miktar: int) 1 —içerir→ 1 Ürün (tanim: String; fiyat, kdv: double; barkod: String); Satış (tarih: Date) 1 ◆ 1..* SatışKalemi; Satış 1 —içerir→ 1 Ödeme (miktar: double); Şube (ad, adres: String) 1 —stoklanır→ * Ürün; Şube ◆ Kasa; Kasa —kaydeder→ Satış. Hoca, ders notunda Kasa → Satış ilişkisinde yıldızın düştüğünü belirtti. Derste çizilen modelde ise ek olarak Kasiyer vardır; ödeme miktarının (toplam bedel) her seferinde yeniden hesaplanmaması için Ödeme'de tutulması gerektiği vurgulandı.
- Bağlaşım hesabı örneği: Tasarım I'de A → B → C, Tasarım II'de A → B ve A → D vardır (ekrandan, 02:25:00). Sınıf bağlaşımları I için bağ(A)=1, bağ(B)=1, bağ(C)=0; II için bağ(A)=2, diğerleri 0. Toplam bağlaşım ikisinde de 2'dir. En büyük bağlaşım ise I'de 1, II'de 2'dir; hoca bu ölçüte göre önce I'i seçti. A'nın C'ye dolaylı bağımlılığı yarım ağırlıkla katılınca I'de bağ(A)=1,5, toplam 2,5, en büyük 1,5 oldu (ekrandan, 02:30:00). Bu kez toplam ölçüte göre II, en büyük ölçüte göre I daha iyi çıktı; kesin bir kazanan belirlenemedi.
- Uyum ve katmanlı mimari örneği: Tasarım I'de A, B ve C kendilerini veritabanına kendileri yazıp okur. Tasarım II'de bu sorumluluk, A, B ve C ile ilişkili ayrı bir V sınıfına verilir (ekrandan, 02:35:00). Bağlaşım sayıldığında II daha kötü görünür (karede I için 5 ve çift yönlü 8, II için 6 ve çift yönlü 11; ekrandan, 02:40:00). Yine de doğru karar II'dir. Çünkü veritabanı değiştiğinde (lisans maliyeti, açık kaynak veya farklı türde bir veritabanına geçiş) yalnız V sınıfı değişir. I'de her sınıf hem iş mantığı hem kalıcılık sorumluluğu taşır, uyum düşüktür. II'de iş mantığı katmanı ile veritabanı katmanı ayrılmıştır.
  - <!-- BELİRSİZ: Tasarım II'nin çift yönlü bağlaşım toplamı karede 11 yazıyor; karedeki çizgiler sayıldığında büyük olasılıkla 10 (6 tek yönlü ilişki, bunların 4'ü çift yönlü). Sonuç (II'nin bağlaşımı daha yüksek) değişmez. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
