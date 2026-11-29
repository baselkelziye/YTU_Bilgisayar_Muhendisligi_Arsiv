# Ders 2 Genişletilmiş Notu: IT Güvenlik Yönetimi ve Risk Değerlendirmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yaklaşımı ve yönetimsel süreçler
- 2. BT güvenlik yönetimine genel bakış
- 3. ISO/IEC 27000 standart ailesi
- 4. BT güvenlik yönetiminin tanımı ve işlevleri
- 5. BT güvenlik yönetim süreci ve PDCA döngüsü
- 6. Kurumsal bağlam ve güvenlik politikası
- 7. Güvenlik risk değerlendirmesi yaklaşımları
- 8. Ayrıntılı risk değerlendirme süreci
- 9. Tehditler, zayıflıklar ve riskin analizi
- 10. Risk kaydı ve risk ele alma seçenekleri
- 11. Örnek olay: Silver Star Mines
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yaklaşımı ve yönetimsel süreçler

Ders lisansüstü düzeyde olduğu için temel güvenlik kavramlarının (kötü amaçlı yazılım, virüs, bot, solucan vb.) bilindiği kabul edilir. Bu kavramlarda eksiği olanların, hocanın "ön koşul" olarak paylaştığı sunuları anlayarak okuması önerilir; aksi halde üst düzey konuları algılamak zorlaşır. Ön koşul sunularının başlıkları kriptografik araçlar, kullanıcı kimlik doğrulama, erişim kontrolü, veri tabanı güvenliği, kötü amaçlı yazılımlar, hizmet reddi, saldırı tespiti, güvenlik duvarı ve tampon taşmasıdır.

Bu dersten itibaren birkaç hafta boyunca yönetimsel süreçler işlenir:

- BT güvenlik yönetimi ve risk değerlendirmesi (bu ders): güvenlik nasıl yönetilir, riskler nasıl değerlendirilir, varlıklar nedir ve varlıklara göre risk nasıl hesaplanır.
- Güvenlik kontrolleri, planlama ve prosedürler.
- Fiziksel ve altyapı güvenliği.
- İnsan kaynakları güvenliği: BT yönetimi yalnız cihazların ve altyapının değil, onları kullanan kişilerin farkındalığının ve güvenliğinin de yönetimidir.
- Güvenlik denetimi (security auditing).

Bu dersin planı: BT güvenliği kavramı, kurumsal bağlam ve güvenlik politikaları, güvenlik risk değerlendirmesinin temel kavramları ve standartları, ayrıntılı güvenlik ve risk analizi, son olarak ders kitabındaki kurgusal "Silver Star" madencilik işletmesinin güvenlik yönetimi ve risk hesabı. Bu örnekten yola çıkarak bir firmanın, üniversitenin ya da kurumun riskinin nasıl hesaplanacağı öğrenilir.

## 2. BT güvenlik yönetimine genel bakış

Slayta göre BT güvenlik yönetimi şu soruları yanıtlayan resmi bir süreçtir (ekrandan, 00:35:00):

- Hangi varlıkların korunması gerekir? (What assets need to be protected)
- Bu varlıklar nasıl tehdit edilir? (How are those assets threatened)
- Bu tehditlere karşı ne yapılabilir? (What can be done to counter those threats)

Hoca, yirmi yıl önce bilgisayar ve ağ denince yalnız bilişim firmalarının ya da büyük firmaların akla geldiğini, bugün ise bilgisayar ve ağın girmediği bir iş yapısı kalmadığını söyledi. Ayrıca güvenlik yönetimi yalnız ağ güvenliği değildir; temel güvenlik ve risk değerlendirmesi kuralları geneldir.

İlk soru, güvenliğe değer hangi varlıkların bulunduğudur. Kuyumcuda bu varlıklar mücevherlerdir, oto tamircisinde değerli alet ve cihazlardır, üniversitede kütüphanedeki kitaplar, öğrencilerle ilgili sınav evrakı ve diğer kayıtlardır. İkinci soru, bu varlıkların nasıl tehdit edilebileceğidir: kuyumcuda mücevherin çalınması, bir bilgisayar sisteminde veri tabanındaki verilerin ifşa olması, bankada kasadaki paranın çalınması. Tehditler en küçüğünden en büyüğüne kadar çıkarılmalıdır, çünkü güvenlik sorumlusu bütün olası tehditleri değerlendirmek zorundayken saldırganın bunlardan birini kullanması yeterlidir. Üçüncü soru, bu tehditlere karşı hangi savunma yöntemlerinin kullanılacağıdır. Hocaya göre güvenlik yönetimi bu üç sorunun cevabından ibarettir.

Slayttaki maddeler şunlardır:

- Kritik varlıkların maliyet etkin (cost-effective) biçimde yeterince korunmasını sağlar.
- Kurumda korunması gereken her varlık için güvenlik risk değerlendirmesi gerekir.
- Belirlenen riskleri azaltmak için hangi yönetimsel, operasyonel ve teknik kontrollerin gerektiğine karar vermek için gerekli bilgiyi sağlar.

Maliyet etkinlik için hoca şu örneği verdi: 10 lira değerindeki bir varlık için 20 liralık masraf yapılmaz. Bu, arabaya yaptırılan kasko ya da eve yaptırılan sigorta gibi düşünülebilir. Çözümler varlığı yeterli düzeyde, ama en düşük ya da etkin bir maliyetle korumalıdır. Her varlığın değeri ve tehditleri farklı olduğu için risk de ayrı ayrı ve kademeli değerlendirilir: bir kuyumcuda kasadaki ziynet eşyasının korunması ile vitrindekinin korunması ve bunlara gelebilecek tehditler aynı değildir.

Herhangi bir risk ya da tehdit durumunda hangi yönetimsel, operasyonel ve teknik adımların atılacağı, kimlerin aranacağı ve nasıl tepki verileceği önceden belirlenmeli, tercihen bir kontrol listesi (checklist) halinde tanımlanmalıdır.

## 3. ISO/IEC 27000 standart ailesi

Bilgi güvenliği için ISO/IEC 27000 serisi standartlar kullanılır. Slayttaki tablo şöyledir (ekrandan, 00:45:00):

| Standart | İçerik |
|---|---|
| 27000:2016 | "Bilgi güvenliği yönetim sistemleri: genel bakış ve terimler". Bilgi güvenliği yönetim sistemlerine genel bakış sunar, 27000 ailesinde kullanılan terim ve tanımları verir. |
| 27001:2013 | "Bilgi güvenliği yönetim sistemleri: gereksinimler". Belgelenmiş bir bilgi güvenliği yönetim sisteminin kurulması, uygulanması, işletilmesi, izlenmesi, gözden geçirilmesi, sürdürülmesi ve iyileştirilmesi için gereksinimleri belirler. |
| 27002:2013 | "Bilgi güvenliği yönetimi için uygulama kuralları". Bir kurumda bilgi güvenliği yönetimi için kılavuz ve en iyi uygulama güvenlik kontrolleri listesi içerir. Eski adı ISO 17799'dur. |
| 27003:2010 | "Bilgi güvenliği yönetim sistemi uygulama kılavuzu". Başlangıçtan bir bilgi güvenliği yönetim sisteminin tanımı ve tasarımına ilişkin uygulama planlarının üretilmesine kadar süreci ayrıntılandırır. |
| 27004:2009 | "Bilgi güvenliği yönetimi: ölçme". Kurumların bilgi güvenliği yönetim sistemi süreçlerinin ve kontrollerinin etkinliğini ölçüp raporlamasına yardımcı olur. |
| 27005:2011 | "Bilgi güvenliği risk yönetimi". Bilgi güvenliği risk yönetimi süreci için kılavuz verir. ISO 13335-3/4'ün yerini alır. |
| 27006:2015 | "Bilgi güvenliği yönetim sistemlerini denetleyen ve belgelendiren kuruluşlar için gereksinimler". Bu kuruluşlar için gereksinim ve kılavuz verir. |

Hoca bu belgelerin internetten edinilebileceğini ve risk yönetimiyle ilgili bütün belgeleri kapsadığını söyledi.

> **Ders sonrası not:** Hoca 27000 serisinin 2006'da yayımlandığını söyledi; slayttaki tabloda 27000 için 2016 sürümü yazıyor. Büyük olasılıkla anlatılan tarih serinin daha eski bir sürümüne aittir; tablodaki tarihler slayttan alınmıştır.

**Soru:** Bu standartları ezberden bilmemiz gerekiyor mu? **Cevap:** Hayır. 27000 serisinin ne olduğunu, temel olarak serinin hangi konuları kapsadığını ve neyin nerede bulunacağını bilmek yeterlidir. Bunlar ezberlenecek değil, güvenlik alanında çalışırken kullanılacak kılavuz belgelerdir.

**Soru (sohbetten):** Bu standartlara BT dünyasında uyulmaması sorun yaratır mı? **Cevap:** Evet. 27001 bugün güvenlik işi yapan birçok firmadan ve ihalelerde istenir; uyulmazsa büyük ihalelere katılmak mümkün olmayabilir. Ayrıca standartlara uymak kuruma bir disiplin ve yapılan işin farkındalığını kazandırır.

## 4. BT güvenlik yönetiminin tanımı ve işlevleri

Önceki derste gizlilik, bütünlük ve erişilebilirlikten oluşan CIA üçgeni görülmüştü; buna hesap verebilirlik, özgünlük ve güvenilirlik de eklenebilir. Slayttaki tanım şöyledir (ekrandan, 00:50:00): BT güvenlik yönetimi; gizlilik (confidentiality), bütünlük (integrity), erişilebilirlik (availability), hesap verebilirlik (accountability), özgünlük (authenticity) ve güvenilirlik (reliability) için uygun düzeylere ulaşmak ve bunları sürdürmek için kullanılan süreçtir. Yani güvenlik yönetimi bu altı kavramın hangi düzeyde sağlanacağının yönetimidir.

Bu düzeyler işin türüne bağlıdır. Bir e-ticaret sitesi işletiliyorsa erişilebilirlik, güvenilirlik ve gizlilik önemlidir. Özgünlük ise alışverişten sonraki ödeme aşamasında bankaların güvenlik altyapısına bırakılabilir. Dolayısıyla yönetilen risk, kurumun varlıklarına göre belirlenir.

Slayttaki BT güvenlik yönetimi işlevleri:

- Kurumsal BT güvenlik amaçlarını, stratejilerini ve politikalarını belirlemek.
- Kurumsal BT güvenlik gereksinimlerini belirlemek.
- Kurum içindeki BT varlıklarına yönelik güvenlik tehditlerini belirlemek ve analiz etmek.
- Riskleri belirlemek ve analiz etmek.
- Uygun önlemleri (safeguard) belirlemek: her varlık için altı kavram açısından "uygun ve yerinde" önlemler tanımlanmalıdır.
- Kurumdaki bilgi ve hizmetleri maliyet etkin biçimde korumak için gerekli önlemlerin uygulanmasını ve işletilmesini izlemek: güvenlik "kur ve çık" değildir, 7/24 izleme, kurulum ve operasyonel işlemleri de kapsar.
- Güvenlik farkındalık programı geliştirmek ve uygulamak.
- Olayları tespit etmek ve olaylara tepki vermek.

Farkındalık için hoca şöyle dedi: %100 güvenli bir sistem kurulabilir, ama kullanıcılar parolayı "1234" gibi belirlerse ya da zararlı yazılım indirip kurarsa yapılan bütün yatırım boşa gider. En büyük yatırım farkındalıktır, çünkü zincir en zayıf halkası kadar güçlüdür. Sisteme bir kez sızıldıktan sonra saldırılar dışarıdan değil, önlem alınmamış noktadan içeriden gelir.

Önlem alındıktan, para harcandıktan ve insanlar eğitildikten sonra da iş bitmez. Bir sızma ya da güvenlik ihlali olursa nasıl tepki verileceği risk yönetiminde ayrıntılı çıkarılmalıdır: sistem ne kadar sürede eski haline getirilir, kayıplar nasıl en aza indirilir, hangi yasal adımlar atılır, hangi avukat ve yönetici aranır. Güvenlik yönetimi kapsamlı (comprehensive) bir iştir.

## 5. BT güvenlik yönetim süreci ve PDCA döngüsü

### 5.1 Sürecin aşamaları

Hoca BT güvenlik yönetiminin aşamalarını bir akış şemasıyla anlattı. Girdiler kurumun BT güvenlik politikaları, şirket politikaları, yasal gereksinimler ve kanuni zorunluluklar ile kurumun varlıklarıdır. Aşamalar:

- Planlama: risk analizi yaklaşımı seçilir (temel, gayri resmi, ayrıntılı ya da birleşik), risk analizi yapılır, kontroller seçilir, güvenlik planı ve prosedürleri geliştirilir.
- Kurulum (uygulama): güvenlik kontrolleri kurulur (güvenlik duvarları alınır, sunuculardaki parola politikaları belirlenir, süreçlerin adımları ve olası zayıflıklar belirlenir), güvenlik farkındalığı ve eğitimi verilir. Yeni politikalara göre insanları eğitmek kurulumun parçasıdır.
- İzleme: güvenlik "kur ve unut" değil, hocanın deyişiyle "kur ve uykusuz geceler geçir" gibidir. Bakım, olası yeni tehditlere karşı yönetimsel değişiklikler ve güvenlik ihlali durumunda verilecek tepkiler bu aşamadadır.

<!-- BELİRSİZ: Bu akış şemasının slaytı karelerde görünmüyor; aşamalar hocanın anlatımından aktarıldı. -->

### 5.2 Planla-Uygula-Kontrol Et-Önlem Al modeli

Süreç bir yaşam döngüsüdür. Slayttaki şekil (ekrandan, 01:00:00):

```text
Girdi: İlgili taraflar, Bilgi güvenliği ihtiyaçları
        |
        v
      Planla (Plan) --> Uygula (Do) --> Kontrol Et (Check) --> Önlem Al (Act) --> Planla ...
                                              |
                                              v
                    Çıktı: İlgili taraflar için Yönetilen güvenlik
```

Önce planlama yapılır, plan uygulanır, uygulama kontrol edilir, sorunlar düzeltilip kural haline getirilir ve döngü yeniden başlar. Güvenlik "kur unut" mantığıyla çalışmadığı için döngü sürekli devam eder.

Hoca bu döngüde iki yüz bulunduğunu vurguladı: güvenlik kuralları ne kadar sıkı olursa kullanıcı etkinliğinden o kadar ödün verilir. Örneğin yüz tanıma ya da parmak izi sistemlerinde yanlış pozitif ve yanlış negatif oranları arasında en uygun nokta bulunmalıdır. Gerçekten kendisi olan bir kullanıcı, eşleşme tam olmadığı için her seferinde reddedilirse rahatsız olur ve şikayet eder.

## 6. Kurumsal bağlam ve güvenlik politikası

### 6.1 Amaçlar, stratejiler, politikalar

Güvenlik politikaları sürekli yenilenmesi ve güncellenmesi gereken yapılardır. Belli aralıklarla, gerekirse ücret ödenen üçüncü taraflara sızma testi yaptırılarak incelenmeli, değiştirilmelidir. Kurum içinde BT'nin önemi ve rolü incelenmeli, yönetimde bu konuda farkındalık oluşturulmalıdır.

Kurumun BT güvenliğinde ilk incelenmesi gereken üç şey vardır:

- Amaçlar (objectives): BT güvenliğinden ne bekleniyor, neden güvenlik önlemi alıyoruz?
- Stratejiler: bu amaçlara nasıl ulaşılacağı.
- Politikalar: amaçların nasıl hayata geçirileceğini belirleyen kurallar.

### 6.2 Güvenlik politikasının içeriği

Güvenlik politikası yalnız kurumu korumayı değil, işin gerektirdiği yasal ve kanuni zorunlulukları da karşılamalıdır; örneğin verilerin kayıt altına alınması (loglama) ile ilgili zorunluluklar ve düzenleyici kurumların istekleri politikada yer almalıdır. Slayttaki maddeler (ekrandan, 01:05:00):

- Kapsam ve amaç; amaçların iş, yasal ve düzenleyici gereksinimlerle ilişkisi.
- BT güvenlik gereksinimleri.
- Sorumlulukların atanması.
- Risk yönetimi yaklaşımı.
- Güvenlik farkındalığı ve eğitimi.
- Genel personel konuları ve yasal yaptırımlar.
- Güvenliğin sistem geliştirmeye entegrasyonu.
- Bilgi sınıflandırma şeması.
- Acil durum ve iş sürekliliği planlaması.
- Olay tespiti ve ele alma süreçleri.
- Politikanın nasıl ve ne zaman gözden geçirileceği ve politikadaki değişikliklerin kontrolü.

### 6.3 Yönetim desteği ve güvenlik sorumlusu

En büyük destek üst yönetimden gelir. Bir güvenlik sorunu yaşandığında ilk yapılması gereken üst yöneticinin ikna edilmesidir; politikaların işlemesi ve izlenmesi buna bağlıdır. Güvenlik sorumlusunun ihtiyaçları ve görevleri şunlardır:

- Sürekli ve bütünsel gözetim (supervision) ve danışmanlık sağlamak, yöneticileri sürekli bilgilendirmek.
- BT amaçlarını, stratejilerini ve politikalarını sürdürmek.
- Olaylarla ilgili işlemleri izlemek ve tepkileri vermek.
- Güvenlik farkındalık ve eğitim programlarını hazırlamak ve yönetmek.
- Diğer BT projeleriyle güvenlik etkileşimlerini izlemek ve kurulumlarını sağlamak.

Büyük kurumlarda (üniversite, banka) BT güvenliği büyük bir projedir ve ayrı bir birim tarafından yürütülmelidir. Küçük bir firmada bir kişi bu işi gayri resmi olarak izleyebilir. Hoca, yurt dışında yalnız güvenlik zafiyetlerini test eden çok sayıda üçüncü taraf firma bulunduğunu söyledi. Güvenlik sorumlusu en son para harcanan, ama sorun çıktığında ilk suçlanan kişilerdendir, çünkü alınan her önlem ve konan her kural kullanıcıya külfet gibi görünür.

Hoca, özellikle küçük yazılım firmalarında önce yazılımın yazıldığını ve güvenliğin en sonda ya da bir sorun çıkınca düşünüldüğünü söyledi. "Cehalet erdemdir" (ignorance is wisdom) mantığıyla, farkında olunmadıkça sorun yok sayılır ve masraftan kaçılır. Yasal düzenlemeler hep sonradan gelir, ama Avrupa'da, dünyada ve Türkiye'de yasal yükümlülükler giderek artmaktadır.

## 7. Güvenlik risk değerlendirmesi yaklaşımları

### 7.1 Kritik bileşenler

Slayttaki ana fikirler (ekrandan, 01:10:00): risk değerlendirmesi sürecin kritik bileşenidir; idealde kurumun her varlığı incelenmelidir, ancak bu pratikte uygulanabilir değildir. Bu yüzden önce işin kritik bileşenleri belirlenir: bunlara bir şey olursa iş durur.

Hocanın örneği: araç egzoz emisyonu ölçen bir firma, gelen aracın egzozuna cihazı takıp emisyonu ölçer, belgeyi verir ve parayı alır. Buradaki kritik bileşen ölçüm cihazıdır; cihaz olmazsa iş olmaz. Bir e-ticaret sitesinde kritik bileşen sitenin ayakta kalması ve ödemelerin güvenli yapılabilmesidir. İdeal olan her varlığın ayrı ayrı incelenmesidir, çünkü gözden kaçan küçük bir bileşen ana bileşeni çalışmaz hale getirebilir; ama büyük kurumlarda bu her zaman mümkün değildir.

Kurumun BT altyapısındaki riskleri belirleme ve azaltma yaklaşımları dört tanedir: temel (baseline), gayri resmi (informal), ayrıntılı risk analizi (detailed risk) ve birleşik (combined).

### 7.2 Temel (baseline) yaklaşım

Temel yaklaşım, en sık karşılaşılan tehditlere karşı genel kabul görmüş önlemleri kurmaktır: "kapı açıksa hırsızlık olur, kapıyı kilitle", "bilgisayar varsa antivirüs kur". Ayrıntılı risk analizi yoktur; endüstrinin en iyi uygulamalarına (best practice) ve minimum kriterlere dayanır. Bazen varlıklar çok önemli değildir ama yasal olarak yapılması gerekenler vardır; dükkanın kapısını akşam kilitlemek gibi bir minimum güvenlik düzeyi sağlanır.

Avantajları: ucuzdur, kolaydır, kolayca çoğaltılabilir (herkese aynı önlem kurulabilir). Dezavantajı: kuruma özel düşünce ve hesap yoktur, işin türüne ve varlığın değerine göre risk analizi yapılmaz. Dükkanında 10 liralık malzeme olan biri ile değerli beyaz eşya satan biri farklı risk taşırken ikisinin de önlemi kapıyı kilitlemekten ibaret olabilir. Görüntüsü çok ama genellikle az güvenlik sağlar. Daha yapısal yaklaşımlara parası olmayan kurumlara önerilebilir. Hocanın özeti: minimum para, maksimum görüntü, minimum güvenlik.

### 7.3 Gayri resmi (informal) yaklaşım

Alışılmış temel güvenlik politikasından çok pragmatik, yani uygulamaya dayalı ve faydacı risk analizleri yapılır. Analistin deneyimi ve bilgi birikimi kullanılır; ayrıntılı bilimsel bir yaklaşım yoktur. Diğer yaklaşımlara göre görece hızlı ve ucuzdur. Temel yaklaşımın göremediği birçok zayıflık belirlenip önlem alınabilir. Ancak analistin kişisel deneyimine dayandığı için bazı riskler yanlış ele alınabilir ya da gözden kaçabilir; sonuç analistin görüşlerine bağlıdır ve bu görüşler zamanla değişebilir. Hocanın örneği: bir arkadaşa "bilgisayarlarım için hangi antivirüsü önerirsin" diye sormak. BT işi yapmayan küçük ve orta ölçekli kurumlarda kullanılabilir.

### 7.4 Ayrıntılı (formal) risk analizi

Diğerlerine göre daha bilimsel ve daha pahalıdır. Slayttaki maddeler (ekrandan, 01:35:00):

- En kapsamlı yaklaşımdır.
- Resmi, yapılandırılmış bir süreçle değerlendirme yapılır: birden çok aşama, varlıklara yönelik tehdit ve zayıflıkların belirlenmesi, riskin gerçekleşme olasılığının ve sonuçlarının belirlenmesi.
- Zaman, kaynak ve uzmanlık açısından önemli maliyeti vardır.
- Kullanılması yasal bir zorunluluk olabilir.
- BT sistemleri iş hedefleri için kritik olan büyük kurumlar için uygundur.

Varlıkların tespiti, değerleri, olası tehditler, tehditlerin gerçekleşme yüzdesi ve varlığın kurum için önemi hepsi hesaba katılır; yasal gereksinimler de dahil edilebilir. BT sistemlerinin iş için kritik olduğu yazılım ya da donanım firmalarında gereklidir.

### 7.5 Birleşik (combined) yaklaşım

Temel, gayri resmi ve ayrıntılı yaklaşımların pragmatik biçimde birleştirilmesidir. Amaç makul bir güvenliği en kısa sürede ve makul bir fiyatla kurmaktır. Önce bütün sistemler için önerilen temel önlemler alınır. Sonra kurum için kritik varlıklar belirlenir, bunlara yönelik riskler ve gerçekleşme olasılıkları belirlenip ek önlemler oluşturulur. Zayıflıklar hızla tespit edilir, temel önlemler hemen alınır ve zamanla rafine edilir. Süreç daha uzundur, ama zaman içinde iyileşen ve fiyat etkin bir güvenlik hedeflenir.

## 8. Ayrıntılı risk değerlendirme süreci

Ayrıntılı risk analizi, bir kurumun BT sistemlerinin güvenlik risklerinin en doğru biçimde hesaplanmasıdır; bu yüzden ayrıntılı bir rapor çıkar ve maliyeti yüksektir. Başlangıçta güvenlik endişelerine karşı savunmanın belirlenmesine odaklanılır. Devlet kuruluşları ve büyük işletmeler için çoğu zaman yasal bir zorunluluktur.

### 8.1 Dört adım

Slayttaki şekil (ekrandan, 01:40:00):

```text
Adım 1: Değerlendirmeye hazırlık (kurumsal yönlerden türetilir)
   |
   v
Adım 2: Risk analizinin yapılması
   - Tehdit kaynaklarını ve olaylarını belirle
   - Zayıflıkları ve hazırlayıcı koşulları belirle
   - Gerçekleşme olasılığını belirle
   - Etkinin büyüklüğünü belirle
   - Riski belirle

Adım 3: Sonuçların iletilmesi   <-->  Adım 2  <-->  Adım 4: Değerlendirmenin sürdürülmesi
```

Birinci adımda organizasyonun varlıkları tek tek tespit edilir. İkinci adımda her varlık için olası tehditler, varlık üzerindeki zayıflıklar, tehdidin gerçekleşme olasılığı ve etkinin nasıl azaltılacağı belirlenir, risk hesaplanır. Üçüncü adımda sonuçlar üst yönetime iletilir. Dördüncü adımda gelen yanıtlara göre değerlendirme raporu korunur ve sürekli güncellenir.

### 8.2 Bağlamın belirlenmesi

Başlangıç aşamasında risk değerlendirmesinin temel parametreleri ve incelenecek varlıklar belirlenir. Kurumun içinde çalıştığı sosyal ve politik çevre incelenir: yapılan iş için kanuni zorunluluklar, yönetmelikler ya da şirket politikalarından doğan kısıtlar var mı? Ardından risk için bir temel (baseline) belirlenir.

Bu aşamanın en önemli kararı risk iştahı (risk appetite) ya da risk kaldırma kapasitesidir: varlıkta bir güvenlik sorunu oluşursa ne kadar risk kabul edilebilir? Sıfır risk mi, yoksa "sızılsın ama ürünleri ve sepetleri görebilsin, parasal kısımlara girmesin" gibi bir sınır mı? Kısaca bağlam aşamasında risk parametreleri, varlıklar, yasal kısıtlar, şirket politikası kısıtları, temel risk ve kabul edilebilir risk düzeyi belirlenir.

Slayttaki genel kurumsal risk bağlamı şekli (ekrandan, 01:45:00) sektörleri "daha az savunmasız"dan "daha savunmasız"a doğru bir ok üzerinde dizer:

| Konum | Okun üstündeki sektörler | Okun altındaki sektörler |
|---|---|---|
| Daha az savunmasız uç | İnşaat, Medya | Tarım, Eğitim |
| Orta | Perakende, Kamu hizmetleri (utilities) | İletişim, İmalat |
| Daha savunmasız uç | Sağlık, Bankacılık ve finans | Ulaşım, Devlet |

Hoca eğitim sektöründen örnek verdi: uzaktan bir derse kayıtlı olmayan kişilerin katılması ya da ders kayıtlarının internette açık hale gelmesi istenmeyen ama kabul edilebilir risklerdir. Sağlık, bankacılık, finans ve kamu hizmetlerine doğru gidildikçe hassasiyet artar. Kurumun risk iştahı sektöre, büyüklüğüne, varlıklarına, varlıkların değerine ve riskin gerçekleşme olasılığına göre değerlendirilmelidir.

Bankacılıkta para kaybı riski hiçbir zaman sıfır değildir. Kredi kartı ya da kredi veren bir banka geri ödeme için her önlemi alır, ama herkes ödeyemez. Bu yüzden kurumun ne kadar riski kaldırabileceği belirlenmelidir.

**Soru (öğrenci yorumu):** KVKK da örnek verilebilir mi? Kişisel veriler zaten her şirketin varlığıydı, ama Kişisel Verileri Koruma Kanunu ile bu varlıkların güvenliği daha fazla önem kazandı. **Cevap:** Evet. Bağlamın belirlenmesinde ilk adım yasal ve düzenleyici kısıtlardır (legal and regulatory constraints). KVKK hukuki bir zorunluluktur; başka hiçbir şey yapılmasa bile gereklerinin karşılanması gerekir. Hoca bunu iş yerlerindeki yangın planına da benzetti: yangında ilk kurtarılacak eşyaların kırmızı, sarı, yeşil etiketlerle önceden belirlenmesi gibi, işe başlamadan önce temel, parametreler, korunacak varlıklar, yasal kısıtlar ve risk iştahı belirlenmelidir.

### 8.3 Varlıkların belirlenmesi

Bağlamdan sonra analizde izlenecek varlıklar belirlenir. Varlıklarla ilgili personelle görüşmeler yapılır: kim kullanıyor, ne amaçla, nasıl kullanıyor, etkinliği nedir? 27000 belgelerinde de geçtiği gibi korunmaya ihtiyaç duyan her şey bir varlıktır, çünkü kurumun kendi işini yapması için bir değeri vardır. Temizlik hizmeti veren bir taşeron firma için en büyük varlık insan, yani iş gücüdür. Bankada en büyük varlık paradır. İletişim firmasında iletişim hizmetidir, yani ana faaliyet alanıdır.

## 9. Tehditler, zayıflıklar ve riskin analizi

### 9.1 Temel terimler

Risk yönetiminde dört temel terim vardır:

- Varlık (asset): korunması değerli kaynak. Sanal sunucu ve barındırma hizmeti veren bir firmada sistemin kendisi, CPU ve bant genişliği kaynaktır; bir internet servis sağlayıcıda bant genişliği bir kaynaktır.
- Tehdit (threat): henüz gerçekleşmemiş, varlığa zarar verebilecek olası güvenlik sorunu.
- Zayıflık (vulnerability): varlığın tasarımında, geliştirilmesinde ya da kurumsal süreçlerde tehditler tarafından kötüye kullanılabilecek her şey.
- Risk: tehditlerin zayıflıkları kullanarak varlığa zarar verme olasılığının (likelihood) hesabı. Risk bir sayıdır: sıfır risk, tehdidin gerçekleşme olasılığının olmadığı anlamına gelir; %20 risk, yüz tehditten yirmisinin saldırıya dönüşebileceği anlamına gelir.

Tehditler, dersin başında sayılan altı güvenlik kavramından birine yöneliktir. Gizli bilginin ifşası, telefon görüşmelerinin dinlenmesi, mesajların açığa çıkması gizliliğe tehdittir. Mesajın ya da mesajların sırasının değiştirilmesi, bir programın kendi işlevi dışında çalışır hale getirilmesi, veriye başka veri eklenmesi bütünlüğe tehdittir. Bir bankacılık ya da e-ticaret sitesine ulaşılamaması erişilebilirliğe tehdittir. Hangi tehdidin hangi kavramı hedeflediği ön koşul sunularında, örneğin kötü amaçlı yazılımlar konusunda ayrıntılı vardır.

### 9.2 Tehdit kaynakları

Slayttaki maddeler (ekrandan, 01:55:00):

- Tehditler doğal ("acts of God"), insan kaynaklı, kazara ya da kasıtlı olabilir.
- İnsan kaynaklı tehditlerin değerlendirilmesinde şunlar dikkate alınmalıdır: motivasyon, yetenek (capability), kaynaklar, saldırı olasılığı ve caydırıcılık (deterrence).
- Kurumun daha önce yaşadığı saldırılar da dikkate alınmalıdır.

Doğal tehdit örnekleri: temizlik hizmeti veren firmanın bir çalışanının sabah buzda kayıp ayağını kırması (biri bilerek buz dökmediyse ya da itmediyse), yıldırım düşmesi ya da elektrik dalgalanması nedeniyle disklerin zarar görmesi. Bunların da riski hesaplanmalıdır. İnsan kaynaklı tehditte saldırgan rakip firma ya da patrona kızgın bir çalışan olabilir; tehdit kazara ya da bilerek yapılmış olabilir. Kaynağı doğru tespit etmek gerekir.

İnsan kaynaklı tehditlerde önce motivasyon sorulur: saldırgan neden saldırsın, ne kazanacak? Motivasyon mali ya da politik olabilir; politik motivasyona örnek olarak televizyon yayınlarının ve devlet sitelerinin ele geçirildiği güncel siber saldırılar anıldı. Saldırganın kapasitesi, yani bu işi yapacak bilgisi ve finansmanı da önemlidir; para varsa yetenekli insanlar da bulunabilir. Son olarak saldırı olasılığı değerlendirilir.

### 9.3 Zayıflıkların belirlenmesi

Slayttaki maddeler (ekrandan, 02:00:00):

- Kurumun BT sistemlerinde ya da süreçlerinde kötüye kullanılabilecek kusur ve zayıflıklar belirlenir. Bu, tehdidin kurum için uygulanabilirliğini ve önemini belirler.
- Bir varlıkta risk oluşması için tehdit ve zayıflığın birlikte bulunması gerekir.
- Çıktı, tehditlerin ve zayıflıkların nasıl ve neden gerçekleşebileceklerine dair kısa açıklamalarla birlikte bir listesi olmalıdır.

### 9.4 Riskin analizi

Bu noktada temel, güvenlik gereksinimleri, tehditler ve zayıflıklar belirlenmiştir; sıra riskin hesaplanmasındadır. Risk analizinde tehdidin saldırıya dönüşme olasılığı ve dönüşürse sonuçları belirlenir. Hocanın verdiği formül:

$$\text{Risk} = \text{Tehdidin gerçekleşme olasılığı} \times \text{Kuruma maliyeti}$$

Örnek (derste sözlü, 02:01): bir tehdidin kuruma maliyeti 100.000 TL, gerçekleşme olasılığı %10 ise:

- Verilen: maliyet $= 100\,000$ TL, olasılık $= 0{,}10$.
- İşlem: $\text{Risk} = 0{,}10 \times 100\,000$.
- Sonuç: $\text{Risk} = 10\,000$ TL.

Ancak olasılığı ve maliyeti kesin sayılarla hesaplamak zordur. Bu yüzden sayısal değerlendirmeden çok nitel (kalitatif) değerlendirmeler kullanılır: "nadiren", "sıklıkla", "muhtemel" gibi. Risk analizinde ayrıca mevcut güvenlik kontrolleri incelenir: yönetimsel süreçler, operasyonel süreçler, teknik süreçler ve prosedürler bir kontrol listesiyle tek tek kontrol edilir, kilit personelle görüşülür.

### 9.5 Olasılık, sonuç ve risk düzeyleri

Olasılık (likelihood) anketlerdeki Likert ölçeğine benzer biçimde 1'den 5'e kadar derecelendirilir: 1 nadir (rare), 2 pek olası değil (unlikely), 3 olası (possible), 4 büyük olasılıkla (likely), 5 neredeyse kesin (almost certain). Ölçek kurumun sistemine göre belirlenir.

<!-- BELİRSİZ: Olasılık tablosunun slaytı karelerde görünmüyor; düzey adları hocanın anlatımındaki İngilizce terimlerden aktarıldı. -->

Sonuçlar (consequence) altı düzeyde derecelendirilir. Slayttaki tablo (ekrandan, 02:05:00):

| Derece | Sonuç | Açıklama (özet) |
|---|---|---|
| 1 | Önemsiz (insignificant) | Genellikle tek bir alanda küçük bir güvenlik ihlalinin sonucu; etki birkaç günden az sürer, düzeltmek için az harcama gerekir, kuruma somut bir zararı olmaz. |
| 2 | Küçük (minor) | Bir ya da iki alanda ihlal; etki bir haftadan az sürer, yönetim müdahalesi olmadan proje ya da ekip düzeyinde çözülebilir; somut zarar yoktur ama geriye bakınca kaçırılan fırsat ya da verimsizlik görülebilir. |
| 3 | Orta (moderate) | Sınırlı sistemik (muhtemelen süren) ihlaller; etki iki haftaya kadar sürer, genellikle yönetim müdahalesi gerekir ama proje ya da ekip düzeyinde çözülebilir; süren uyum maliyetleri olur; müşteriler ya da kamu dolaylı olarak haberdar olabilir. |
| 4 | Büyük (major) | Süren sistemik ihlal; etki 4-8 hafta sürer, önemli yönetim müdahalesi ve kaynak gerekir; üst yönetim olay boyunca doğrudan yönetimi sürdürmek zorundadır, uyum maliyetleri büyüktür; müşteriler ya da kamu olaydan haberdar olur; iş kaybı mümkündür ama beklenmez. |
| 5 | Felaket (catastrophic) | Büyük sistemik ihlal; etki 3 ay ya da daha uzun sürer, üst yönetim müdahalesi gerekir, uyum maliyetleri çok büyüktür; müşteri kaybı ya da kuruma ciddi zarar beklenir, kamuoyunda ve siyasette tartışma ve güven kaybı olasıdır; ilgili personel hakkında cezai ya da disiplin işlemi olasıdır. |
| 6 | Kıyamet (doomsday) | Birden çok büyük sistemik ihlal; etkinin süresi belirlenemez, üst yönetim şirketi kayyuma ya da büyük bir yeniden yapılanmaya götürmek zorunda kalır; üst yönetim hakkında cezai işlem beklenir, büyük iş kaybı ve kurum hedeflerine ulaşamama kaçınılmazdır; uyum maliyetleri bazı yıllar zarara yol açar, kurumun tasfiyesi olasıdır. |

Hoca bu düzeyleri risk iştahıyla ilişkilendirdi: kabul edilebilir risk bu sonuç düzeylerine göre belirlenir.

Risk düzeyi dört sınıftır: düşük (low), orta (medium), yüksek (high) ve aşırı (extreme). Olasılık (nadirden neredeyse kesine) ve sonuç (önemsizden kıyamete) bir matriste kesiştirilerek risk düzeyi bulunur. Hocanın yorumu: neredeyse kesin olasılık ile kıyamet sonucu en yüksek, yani aşırı risktir. Olasılık neredeyse kesinse küçük sonuçlarda bile risk yüksektir. Nadir olasılıkta yalnız kıyamet aşırı sayılıp diğerleri yüksek ve düşük olarak sınıflandırılabilir. Sınıflandırma tamamen etkiye ve kurumun belirlediği kısıtlara bağlıdır.

<!-- BELİRSİZ: Risk düzeyi matrisinin hücreleri karelerde görünmüyor; yalnız hocanın sözlü yorumu aktarıldı. -->

## 10. Risk kaydı ve risk ele alma seçenekleri

### 10.1 Risk kaydı (risk register)

Analiz sonunda her varlık için bir liste (risk kaydı) oluşturulur: varlık, tehdit/zayıflık, mevcut kontroller, olasılık, sonuç, risk düzeyi ve risk önceliği. Hocanın üniversite örneği (derste sözlü, 02:07):

| Varlık | Tehdit | Mevcut kontrol | Olasılık | Sonuç | Risk düzeyi | Öncelik |
|---|---|---|---|---|---|---|
| İnternet yönlendiricisi (router) | Dış saldırganın saldırısı | Yalnız yönetici parolası (ya da yönetim erişiminin ayrı bir VLAN ile sınırlanması) | Olası | Orta | Yüksek | 1 |
| Veri merkezi | Kazara yangın ya da sel | Felaket kurtarma planı yok | Pek olası değil | Büyük | Yüksek | 2 |

Yönlendirici dışarıya açık olduğu için olasılık ortanın üstündedir; hoca olasılık için "olası" ya da "neredeyse kesin", sonuç için "orta" ya da "felaket" denebileceğini, yönlendirici ele geçirilirse riskin yüksek olacağını söyledi. Veri merkezinde yangın ya da sel nadirdir, ama olursa sonucu büyük ya da felaket düzeyindedir. Elektrik kesilmesine karşı jeneratör gibi bir kontrol de mevcut kontrol olarak yazılabilir.

<!-- BELİRSİZ: Bu tablonun slaytı karelerde görünmüyor; değerler hocanın anlatımından alındı, veri merkezi satırının öncelik değeri anlatımda açık söylenmedi. -->

Tüm varlıklar tek tek çıkarılıp zayıflıklarına, mevcut kontrollerine, olasılık ve sonuçlarına göre risk düzeyi belirlenir, risk düzeyine göre yukarıdan aşağıya sıralanır ve karşı önlemler bu sıraya göre alınır.

### 10.2 Risk ele alma kararı

Karşı önlemlerde belirleyici olan risk düzeyi ve paradır; eldeki bütçeyle en yüksek güvenlik sağlanmalıdır. Öncelikli hedef, en az parayla en yüksek riskleri gidermektir; bütçe arttıkça diğer risklere de önlem alınır. Slayttaki şekil (ekrandan, 02:10:00):

```text
Risk düzeyi
 Aşırı  | Önlemi uygula
        |
        |            Yargı gerekir
        |
 Düşük  |                          Ekonomik değil, kabul et
        +---------------------------------------------------
          $            Önlemin maliyeti              $$$$$
```

Risk yüksek ve önlem ucuzsa önlem uygulanır; risk düşük ve önlem pahalıysa önlem ekonomik olmadığından risk kabul edilir; aradaki bölgede karar için yargı gerekir.

### 10.3 Risk ele alma seçenekleri

Liste yapılmış, kayıt oluşturulmuş ama para yoksa ya da belli bir düzeye kadar varsa şu seçenekler vardır. Slayttaki tanımlar (ekrandan, 02:15:00):

- Riski kabul etme (risk acceptance): iş gerekçeleriyle normalden yüksek bir risk düzeyini kabul etmeyi seçmek. Hocanın örneği: herkese kredi veren bir banka kredilerin %20'sinin dönmeyeceğini kabul eder ve bu maliyeti diğer kredi alanların fiyatına yansıtır. Bunu azaltmak için daha az kredi vermek ve müşterileri daha iyi analiz etmek gerekir, bu da maliyetlidir. Eskiden sokaktaki herkese kredi kartı verilmesi ve ödenmeyen borcun düzenli ödeyenlere yansıtılması da böyledir; elektrikteki kayıp-kaçak bedeli de benzerdir.
- Riskten kaçınma (risk avoidance): bu riski yaratan faaliyete ya da sisteme devam etmemek. En büyük güvenlik riskini oluşturan iş ya da faaliyetten vazgeçilir.
- Riski transfer etme (risk transfer): risk sorumluluğunu üçüncü bir tarafla paylaşmak. Hocanın örnekleri: kasko yaptırılamayan ve sürekli çizilen bir arabayı otoparka çekmek, evde değerli altın saklamak yerine bankaya koymak, veri merkezindeki yangın ya da hırsızlık riskini başka bir tarafa devretmek.
- Sonucu azaltma (reduce consequence): risk gerçekleşirse kuruma etkisini azaltmak için risk altındaki varlıkların yapısını ya da kullanımını değiştirmek.
- Olasılığı azaltma (reduce likelihood): zayıflığın kullanılma olasılığını düşürmek için uygun kontroller uygulamak. Kullanıcıları eğitmek ve daha sıkı güvenlik politikaları uygulamak gibi para harcamadan yapılabilecek yöntemler de bu gruptadır.

**Soru (öğrenci yorumu):** Bütçe olmadığında, örneğin veri merkezinde barındırılan bir sunucu için yedekleme, güvenlik duvarı ya da benzeri önlemlere para yoksa sunucu kullanılmayan saatlerde erişime kapatılır ya da her gün elle yedek alınır. Bu hangi seçenektir? **Cevap:** Bu, sonuçları azaltmaktır. Yedekleme alanı için ek ücret ödemek yerine yedek elle alınıp indirilir, yer dolunca eskiler silinip yenileri konur; bunlar da risk ele alma alternatifleridir.

## 11. Örnek olay: Silver Star Mines

### 11.1 Kurumun tanımı

Ders kitabındaki örnek kurgusal bir şirkettir. Slayttaki maddeler (ekrandan, 02:20:00):

- Küresel bir maden şirketinin kurgusal işletmesi.
- Büyük BT altyapısı: hem ortak hem özel yazılımlar; bir kısmı doğrudan sağlık ve güvenlikle ilgili; eskiden yalıtık olan sistemler artık ağa bağlı.
- Birleşik yaklaşıma karar verilmiş.
- Madencilik sektörü yelpazenin daha az riskli ucunda.
- Yasal ve düzenleyici gereksinimlere tabi.
- Yönetim orta ya da düşük riski kabul ediyor.

Hoca örneği şöyle anlattı: Şirket uluslararası bir madencilik firmasıdır ve büyük bir BT altyapısı vardır. Özel amaçlı yazılımlar arasında SCADA sistemleri, ray sistemleri ve özel donanımlarda çalışan sistemler bulunur; ayrıca çalışanların kullandığı veri merkezleri, sunucular ve web sitesi vardır. Maden asansörünün yazılımına müdahale edilirse insanlar ölebilir; havalandırma sistemi yazılımı da öyledir. Yani BT yapısı doğrudan sağlık ve güvenlikle ilgilidir. Eskiden bu sistemler yalıtıktı, şimdi hepsi ağa bağlıdır: havalandırmaya, asansöre ve madeni yeryüzüne çıkaran trenlere uzaktan ulaşılabilir. Şirket küresel ve bütçesi olduğu için birleşik yaklaşım seçilmiştir. Madencilik sektörü savunmasızlık yelpazesinin az riskli ucunda olsa da sağlık ve iş güvenliğiyle ilgili ciddi yasal gereksinimler vardır. Risk iştahı gereği orta ve düşük risklere para harcanmaz, yalnız yüksek ve aşırı risklere önlem alınır.

### 11.2 Varlıklar ve tehditler

Belirlenen varlıklar ve ilgili güvenlik hedefleri:

- SCADA düğümleri ve ağı: güvenilirliğine ve bütünlüğüne saldırı.
- Saklanan dosya ve veri tabanı bilgileri: bütünlüğüne saldırı (bozulma, hırsızlık, kayıp).
- Finans sistemi: erişilebilirliğine ve bütünlüğüne saldırı.
- Tedarik (procurement) sistemi: erişilebilirliğine ve bütünlüğüne saldırı.
- Bakım/üretim sistemi: erişilebilirliğine ve bütünlüğüne saldırı.
- E-posta hizmeti: finansal teklifler, siparişler ve ödemeler e-postayla yürüdüğü için gizliliğine, bütünlüğüne ve erişilebilirliğine saldırı.

### 11.3 Risk kaydı

Slayttaki risk kaydı (ekrandan, 02:25:00):

| Varlık | Tehdit/Zayıflık | Mevcut kontroller | Olasılık | Sonuç | Risk düzeyi | Öncelik |
|---|---|---|---|---|---|---|
| SCADA düğümleri ve ağının güvenilirliği ve bütünlüğü | Kontrol sisteminin yetkisiz değiştirilmesi | Katmanlı güvenlik duvarları ve sunucular | Nadir | Büyük | Yüksek | 1 |
| Saklanan dosya ve veri tabanı bilgilerinin bütünlüğü | Bozulma, hırsızlık, bilgi kaybı | Güvenlik duvarı, politikalar | Olası | Büyük | Aşırı | 2 |
| Finans sisteminin erişilebilirliği ve bütünlüğü | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, politikalar | Olası | Orta | Yüksek | 3 |
| Tedarik sisteminin erişilebilirliği ve bütünlüğü | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, politikalar | Olası | Orta | Yüksek | 4 |
| Bakım/üretim sisteminin erişilebilirliği ve bütünlüğü | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, politikalar | Olası | Küçük | Orta | 5 |
| E-posta hizmetinin erişilebilirliği, bütünlüğü ve gizliliği | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, dış e-posta ağ geçidi | Neredeyse kesin | Küçük | Yüksek | 6 |

Hocanın yorumları:

- SCADA: ağa bağlanmış olsa da güvenlik duvarları ve sunucularla korunduğu için gerçekleşme olasılığı düşüktür, ama sonucu ciddidir; bu yüzden risk yüksek ve öncelik birincidir.
- Veri tabanı: çok sayıda personel veri tabanına eriştiği için olasılık daha yüksektir, sonuç büyüktür ve risk aşırıdır.
- Finans sistemi: güvenlik duvarları ve prosedürlerle korunur, ek kontrol mekanizmaları da konabilir.
- Liste oluşturulduktan sonra maliyete göre risk ele alma seçenekleri değerlendirilir. Örneğin veri tabanları için yedekleme ve soğutma kurmak pahalıysa veri tabanı bir barındırma hizmetine aktarılarak risk transfer edilebilir.
- E-posta: saldırı olasılığı neredeyse kesindir, ama gizli bilgiler e-postayla taşınmazsa sonuç küçük kalır ve risk azaltılabilir.

> **Ders sonrası not:** Hoca veri tabanı satırında olasılığı "likely" diye okudu; slaytta "Possible" (olası) yazıyor. Tabloda slayttaki değer kullanıldı.

## Örnek Sorular

### Soru 1 (sohbetten sorulan, 01:18)

(derste sözlü, 01:18:19) ISO/IEC 27000 standartlarına BT dünyasında uyulmaması bir sorun yaratır mı?

> **Çözüm (derste verilen):** Evet. 27001 belgesi güvenlik işi yapan firmalardan ve ihalelerde istenir; uyulmazsa büyük ihalelere girilemeyebilir. Standartlara uyum ayrıca kuruma disiplin ve yaptığı işin farkındalığını kazandırır.

### Soru 2 (risk hesabı)

(derste sözlü, 02:01:12) Bir tehdidin kuruma maliyeti 100.000 TL ve gerçekleşme olasılığı %10 ise risk nedir?

> **Çözüm (derste verilen):** $\text{Risk} = 0{,}10 \times 100\,000 = 10\,000$ TL.

### Soru 3 (risk analizinin kapsamı)

(derste sözlü, 02:18:02) Bir firmanın tamamı yerine yalnız veri merkezi için risk analizi yapılabilir mi?

> **Çözüm (derste verilen):** Yapılabilir, ama küresel düşünmek gerekir. Veri merkezi yalnız odadan ibaret değildir: binası, fiziksel güvenliği, elektriği, suyu, gazı da analize girmelidir; veri merkezi bir veri merkezi firmasıymış gibi ele alınmalıdır. Yalnız odanın içindeki anahtarlar ve sunucular incelenecekse analiz daha ayrıntılı olmalı ve işletim sistemi, kullanıcılar, yardımcı programlar ve güvenlik duvarları düzeyine inmelidir.

### Soru 4 (ödev)

(derste sözlü, 02:16:05 ve 02:17:40) Gerçek ya da hayali bir kurum seçip Silver Star Mines örneğindeki gibi ayrıntılı bir risk analizi raporu hazırlayın: varlıkları çıkarın, varlıklara yönelik tehditleri ve zayıflıkları ayrıntılı belirleyin, olasılık ve sonuçları derecelendirin ve risk kaydını oluşturun.

> **Çözüm (derste verilmedi):** Rapor derste anlatılan sırayı izleyebilir: (1) bağlam: sektör, yasal kısıtlar (ör. KVKK), risk iştahı ve kabul edilebilir risk düzeyi; (2) varlık listesi ve her varlığın hangi güvenlik hedefleri (gizlilik, bütünlük, erişilebilirlik vb.) açısından önemli olduğu; (3) her varlık için tehdit kaynakları ve zayıflıklar; (4) mevcut kontroller; (5) 5 düzeyli olasılık ve 6 düzeyli sonuç ölçekleriyle derecelendirme ve risk düzeyi; (6) risk düzeyine göre sıralanmış risk kaydı; (7) her yüksek ya da aşırı risk için seçilen ele alma seçeneği (kabul, kaçınma, transfer, sonucu ya da olasılığı azaltma) ve gerekçesi.

## Dersin Toparlaması

Bu derste BT güvenlik yönetiminin üç temel soruya (hangi varlıklar, hangi tehditler, hangi önlemler) maliyet etkin yanıt arayan sürekli bir süreç olduğu görüldü. ISO/IEC 27000 ailesi bu süreç için başvurulacak kılavuzları sağlar. Süreç planlama, kurulum ve izleme aşamalarından oluşur ve Planla-Uygula-Kontrol Et-Önlem Al döngüsüyle sürekli yenilenir. Güvenlik politikası yasal zorunlulukları da kapsamalı, üst yönetim desteği almalı ve farkındalık eğitimiyle desteklenmelidir.

Risk değerlendirmesi için temel, gayri resmi, ayrıntılı ve birleşik yaklaşımlar karşılaştırıldı. Ayrıntılı değerlendirme; bağlam ve risk iştahının belirlenmesi, varlıklar, tehditler ve zayıflıkların çıkarılması, olasılık ve sonuçla risk düzeyinin bulunması, sonuçların iletilmesi ve sürdürülmesi adımlarından oluşur. Elde edilen risk kaydı, bütçeye göre hangi risklerin kabul edileceğine, hangilerinden kaçınılacağına, hangilerinin transfer edileceğine ya da azaltılacağına karar vermek için kullanılır; Silver Star Mines örneği bu adımların tamamını gösterdi. Sonraki derste güvenlik kontrolleri, planlama ve prosedürler işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
