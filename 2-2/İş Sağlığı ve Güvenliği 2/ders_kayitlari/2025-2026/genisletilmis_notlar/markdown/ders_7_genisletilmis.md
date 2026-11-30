# Ders 7 Genişletilmiş Notu: Makine ve Ekipman Güvenlik Sistemlerine Giriş

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Makine Emniyeti Neden Gerekli?
- 2. Tanımlar: Makine, Ekipman ve Makine Emniyeti
- 3. Endüstriyel Makinelerin Tarihsel Gelişimi
- 4. Makine Sistemlerinin Sınıflandırılması ve Ana Bileşenleri
- 5. Modern Makinelerde Otomasyon
- 6. Güvenlik Standartları
- 7. Makine Arızalarının Etkisi
- 8. Enerji Kaynakları, Ergonomi ve Malzemeler
- 9. Bağlantı Elemanları, Yağlama ve Bakım
- 10. Kilitle-Etiketle (LOTO) Uygulaması
- 11. CAD/CAM, Arıza Nedenleri ve Arıza Analizi
- 12. Yapay Zekâ, Endüstri 4.0 ve Büyük Veri
- 13. Sürdürülebilir ve Geleceğin Makine Sistemleri
- 14. Hidrolik, Pnömatik Sistemler ve Elektrik Motorları
- 15. Güç Aktarma, Fren ve Sızdırmazlık Elemanları
- Örnek Sorular

## 1. Makine Emniyeti Neden Gerekli?

Bu haftayla birlikte dersin makine ve ekipman güvenliği bölümüne geçildi. Sunumun başlığı "Makine ve Ekipman Güvenlik Sistemlerine Giriş"tir (ekrandan, 00:15:00). Hoca konuya, makine nedir, ekipman nedir, makine emniyeti bunlardan nasıl ayrılır ve bu sistemlere neden ihtiyaç duyulur sorularıyla girdi.

Sanayide makineleşme giderek daha çok tercih edilmektedir. Bunun nedeni, işin insan hatasından çok sisteme dayanması ve sistemde hata olmamasına yönelik düzenlemeler yapılabilmesidir. İş sağlığı ve güvenliği açısından bakılan nokta ise bu sistemin güvenli olup olmadığıdır: makine vardır ve makinenin bir kontrol mekanizması vardır. Bu kontrolün hem siber saldırılara karşı hem de fiziksel müdahalelere karşı korunması gerekir.

Hoca örnek olarak bir alüminyum fabrikasını verdi. Fabrikada makineler sürekli olarak ince, kâğıt gibi alüminyum parçalar üretir. Çalışanların makinelere ulaşmaması için çok basit bir önlem olarak çevreye bir çit çekilir ya da alana yalnız yetkili kişinin girmesini sağlayan sistemler kurulur. Makine ve ekipman güvenliği dediğimiz şey temelde budur: izinsiz ve yetkilendirilmemiş müdahalelerin önlenmesi.

## 2. Tanımlar: Makine, Ekipman ve Makine Emniyeti

Slaytta iki tanım yer aldı (ekrandan, 00:20:00):

| Kavram | Tanım |
|---|---|
| Makine | Belirli bir işi yapmak için tasarlanmış, genellikle hareketli parçalardan oluşan sistem. |
| Ekipman | Bir işi kolaylaştırmak veya bir makinenin işlevini desteklemek için kullanılan araçlar ve gereçler. |

Hoca makine ile ekipmanın farklı şeyler olduğunu, makine emniyetinin ise bu ikisinden de tamamen farklı bir süreç olduğunu vurguladı. Makine emniyeti, bir sistemin korunmasıyla ilgilidir; kaba tabirle sürecin istenmeyen ve yetkisiz biçimde baltalanmaması için kurulan düzendir.

### 2.1 Benzetmeler

Hoca kavramı iki gündelik örnekle somutlaştırdı:

- **Bina giriş sistemi:** Bir binaya girerken aşağıda bir diyafon (giriş) sistemi vardır; şifreyi bilmeyen kişi giremez. Makine emniyetinin mantığı da budur.
- **Elektrik panosu:** Elektrik uzmanlık gerektirdiği için bir elektrik panosuna herkesin erişebilmemesi gerekir.

İş yerlerinde çalışanın şöyle bir düşünce yapısı olabilir: işin bitmesi için acele eder, "ben zaten bundan anlıyorsam bundan da anlarım" diyerek kendi işi dışındaki bir işe girişir ve bu sırada kaza meydana gelir. Hocaya göre makine emniyetinin ortaya çıkış nedeni tam olarak budur.

Bu noktada hoca, dersin ilerleyen kısmında ayrıntılandıracağı LOTO kavramını kısaca tanıttı. LOTO, İngilizce "lockout, tagout" ifadesinin kısaltmasıdır; Türkçede kilitleme ve etiketleme olarak karşılanır. Bir noktayı kilitleyen kişi, orayı açabilen tek kişidir; anahtarlar yalnız yetkilendirilmiş kişilerde bulunur. Başka biri ancak yetkiliden izin alarak ya da yetkili kişi gelip işlemi yaparak oraya müdahale edebilir. LOTO hem makineyi hem sistemi hem de insanı korumayı amaçlayan makine emniyeti sistemlerinden biridir; hepsi değil, yalnız biridir.

## 3. Endüstriyel Makinelerin Tarihsel Gelişimi

Slayttaki zaman çizelgesi dört aşamadan oluşur (ekrandan, 00:25:00):

| Sıra | Aşama | Açıklama |
|---|---|---|
| 1 | Buhar Makinesi | Sanayi Devrimi'nin başlangıcı. |
| 2 | Elektrik Motorları | Daha verimli ve kompakt makineler. |
| 3 | Bilgisayar Kontrollü Makineler | Otomasyonun yaygınlaşması. |
| 4 | Yapay Zekâ Entegrasyonu | Akıllı ve özerk sistemler. |

### 3.1 Sanayi Devrimi'nin toplumsal arka planı

Hoca tarihsel gelişimin en başına Sanayi Devrimi'ni koydu ve onun zeminini hazırlayan olaylardan biri olarak 1789 Fransız İhtilali'ni andı. İhtilalle birlikte derebeylikler yıkılmış, sanayileşme hızlanmıştır. Hoca öğrencilere ihtilalin sebeplerini sordu; sohbetten gelen cevapla birlikte ekonomik çöküş ve sosyal eşitsizlik başlıca sebepler olarak sayıldı.

Bir diğer etken Amerika'daki bağımsızlık mücadelesinin kazanılmasıdır. Bu zafer, krallıkların ve onların içindeki derebeyliklerin hâkim olduğu Avrupa'yı etkilemiştir. Derebeylik ile kastedilen feodal sistemdir. Feodal sistemin çözülmesinin büyük sebeplerinden biri makinelerin gelişmesi, diğeri özgürlükçü düşüncelerin yayılmasıdır.

Hoca süreci şöyle özetledi: Feodal düzende işçiler krallıkların topraklarında çalışır. İşçiler daha fazla para kazanmak için şehirlere kaçar; şehirde daha çok çalışırlar ama daha çok kazanırlar. Krallıklardaki çalışan sayısı azaldıkça feodal sistem çöker. Sanayinin özellikle ortaya çıktığı yer Londra, yani Birleşik Krallık'tır. 1800'lü yılları anlatan film ve dizilerde yoğun sanayi, toz toprak içinde çalışan insanlar dikkat çeker. Hoca bu olayların bir anda olmadığını, bir şeylerin uzun süre söylendiğini ve sonunda "bardağın taştığını", yani 50-100 yıl süren süreçlerin sonucunda gerçekleştiğini vurguladı. Bu yüzden endüstriyel makinelerin tarihsel gelişimi, çalışan sağlığı ve güvenliği açısından büyük önem taşır.

> **Ders sonrası not:** Hoca Amerikan bağımsızlık mücadelesinin "İngilizlere karşı ya da Fransızlara karşı" kazanıldığını söyledi; Amerikan Bağımsızlık Savaşı İngiltere'ye karşı verilmiştir, Fransa sömürgecilerin yanında savaşa katılmıştır. Hoca ayrıca Birinci Dünya Savaşı'nı ateşli silahların ilk kullanıldığı savaş olarak andı; barut ve ateşli silahlar yüzyıllar önce kullanılmaya başlanmıştı. Birinci Dünya Savaşı'nın yeniliği büyük olasılıkla makineli tüfek, tank ve kimyasal silah gibi sanayi üretimi silahların kitlesel kullanımıdır.

### 3.2 Buhardan elektriğe

Buhar makinelerinin üretimi özellikle Birleşik Krallık'ta yaygınlaştı, ardından Amerika ve diğer ülkeler bu yola girdi. Hoca buhar makinesinin en önemli uygulamalarından biri olarak demiryollarını andı. Demiryollarının önemini, elektrik motorlarına nasıl geçildiğini ve Henry Ford'un kurduğu otomobil şirketinin Amerika'nın sanayileşmesindeki yerini anlatan belgesellerin konuyu kavramaya yardım edeceğini söyledi.

Elektrik motorlarıyla birlikte daha verimli ve kompakt makineler ortaya çıktı. Buharlı makineler yapılıyordu ama insanlar daha fazlasını istiyordu: daha hızlı, daha ileri giden ve daha az efor gerektiren makineler.

### 3.3 Bilgisayar kontrolü ve yapay zekâ

Ardından bilgisayar kontrollü makineler geldi. Hoca, bilgisayar kontrollü makinenin temel mantığının ortaya çıkışında Alan Turing'in adını ve bir savaş ortamının etkisini andı. Son dönemde ise yapay zekâ entegrasyonu yaşanmaktadır. Hoca yapay zekânın günlük cihazlara inmesinin yaklaşık son 15 yıla ait olduğunu, ancak bu alandaki çalışmaların 1980'ler ve 1990'lardan beri sürdüğünü belirtti.

> **Ders sonrası not:** Hoca Alan Turing'i "ilk olarak makine öğrenmesini sağlayan kişi" diye andı. Turing hesaplanabilirlik kuramının ve makine zekâsı sorusunun öncülerindendir; "makine öğrenmesi" teriminin ve ilk öğrenen programların ortaya çıkışı büyük olasılıkla 1950'lerin sonundaki başka çalışmalara dayanır.

## 4. Makine Sistemlerinin Sınıflandırılması ve Ana Bileşenleri

### 4.1 Sınıflandırma

Hoca makine sistemlerini dört grupta topladı:

| Sınıf | Örnekler |
|---|---|
| Üretim makineleri | Metal işleme, plastik enjeksiyon |
| Taşıma makineleri | Konveyör, forklift, vinç |
| Enerji üretim makineleri | Jeneratör, türbin |
| Tarım makineleri | Traktör, biçerdöver |

<!-- BELİRSİZ: Sınıflandırma slaytı karelere düşmedi; tablo altyazıdan kuruldu. -->

Hoca bu sınıflardan plastik enjeksiyonu özellikle öne çıkardı. Bunun nedeni, geri dönüşüm süreçlerinin ülkemizde son dönemde çok yoğun biçimde yaygınlaşmasıdır.

### 4.2 Ana bileşenler

Makinelerin temel bileşenleri motorlar, dişliler, rulmanlar ve kontrol sistemleridir:

- **Motor:** Hareketi üreten temel elemandır.
- **Dişliler:** Motorun hareketini ileterek makinenin çalışmasını sağlar.
- **Rulmanlar:** Sürtünmeyi azaltır.
- **Kontrol sistemleri:** Makineyi yönetir ve makinenin zarar görmesini engeller.

Hoca motorların temel çalışma prensibine girmeye gerek görmeden devam etti.

## 5. Modern Makinelerde Otomasyon

Otomasyon slaytı, döngü biçiminde birbirini izleyen üç bileşen gösterir: 1 sensörler, 2 kontrol üniteleri, 3 aktüatörler (ekrandan, 00:35:00). Slayt metni şöyledir: "Otomasyon, verimliliği artırır ve insan hatalarını azaltır. Modern makinelerde yaygın olarak kullanılır. Sensörler, kontrol üniteleri ve aktüatörler otomasyonun temelini oluşturur."

Hoca bu konunun bilgisayar mühendisliği öğrencilerinin ilgi alanına daha yakın olduğunu belirtti. Önceki haftalarda daha çok iş sağlığı tarafının işlendiğini, son haftalarda ise iş güvenliği tarafına geçildiğini hatırlattı.

### 5.1 Sensörler ve sensörün devre dışı bırakılması

Hocaya göre sensörler iş güvenliğinde birinci sıradadır. Ancak uygulamada şöyle bir sorun yaşanır: işin ilerlemesi için çalışanlar sensörleri kapatır ve bu yüzden kaza kaçınılmaz hâle gelir.

Hocanın verdiği örnekte bir makinenin, el yaklaşınca makineyi durduran bir sensörü vardır; amaç el kaptırma gibi bir iş kazasını önlemektir. Çalışan işi hızlı yapmak için makineye daha yakın çalışmak ister. Yaklaştıkça sensör onu algılayıp makineyi durdurduğu için çalışan sensörü kapatır. Sensör kapalı olduğu için elini makineye kaptırır ve iki parmağı kopar.

Otomasyon sistemlerinde en mantıklı ve en kolay çözümlerden biri, hareket algılandığında makinenin doğrudan durmasıdır; yani motorun ve çalışmanın kesilmesi. Hoca bunun yanında işin yönetimi ve organizasyonunun da önemli olduğunu, ancak bu dersin kapsamı dışında kaldığı için oraya girmeyeceğini söyledi.

### 5.2 Kontrol üniteleri ve aktüatörler

Sensörler makineyi kullanan kişiyi korurken, kontrol üniteleri yetkilendirilmiş kişilere yöneliktir. Elektrik panosu örneğinde olduğu gibi kontrol üniteleri uzmanlık gerektirir; herhangi bir kişinin bu ünitelere müdahale etmemesi için LOTO sürecinin işletilmesi gerekir. Aktüatörler ise hareketi ve enerjiyi işe dönüştüren elemanlardır. Bu üç bileşen birlikte bir süreç oluşturur.

## 6. Güvenlik Standartları

Hoca slaytta ISO, ANSI ve OSHA'yı andı. ANSI, Amerikan Ulusal Standartlar Enstitüsü'dür; OSHA, ABD'deki İş Sağlığı ve Güvenliği İdaresi'dir. Bunlara ek olarak Avustralya'nın kendi standartları, İngiltere merkezli NEBOSH, Rusya'nın ve Asya ülkelerinin kendilerine özgü standartları vardır.

<!-- BELİRSİZ: Güvenlik standartları slaytı karelere düşmedi. Altyazıda ISO için "Türk Ulusal Standartlar Örgütü İSO" geçiyor; ISO, Uluslararası Standardizasyon Örgütü'dür, Türk Standardları Enstitüsü ise TSE'dir. Hocanın hangisini kastettiği net değil. -->

Hoca standartların ülkeden ülkeye farkına bir sınav sorusu üzerinden örnek verdi: elektrikle ilgili yangınlar Türkiye'de ayrı bir yangın sınıfı olarak tanımlanmamıştır, oysa Amerika'da C sınıfı yangın olarak ayrıca sınıflandırılır.

> **Ders sonrası not:** Hoca elektrik yangınlarının Avustralya'da ve Amerika'da C sınıfı olduğunu söyledi. ABD'de (NFPA) elektrik yangınları C sınıfıdır; Avustralya'da ise büyük olasılıkla E sınıfı olarak ayrı tutulur, C sınıfı orada yanıcı gazlara karşılık gelir. Türkiye'nin de izlediği Avrupa standardında elektrik için ayrı bir sınıf yoktur.

## 7. Makine Arızalarının Etkisi

Bir makinenin arızalanması iş kazalarıyla doğrudan ilişkilidir. Hoca konuyu, teknik bir gezi kapsamında görülen bir boya fabrikası örneğiyle anlattı. İş güvenliği biraz da maliyet açısından değerlendirilir. Fabrikada makinelerle ilgili en çok korkulan şey, makinenin durması değildir. Boya üretiminde toluen gibi kimyasallar büyük bir karıştırma makinesine girer, karışır ve ürün olarak çıkar. En çok korkulan şey, makinenin içinde kalmış bir tortunun ya da yabancı bir maddenin karışmasıdır. Ürünün kötü çıkması bundan daha az korkutucudur. Bu makineler bir kazan büyüklüğünde değil, çok daha büyüktür ve giriş açıklığı çok küçüktür. Bir insanın içine girip temizlemesi çoğu zaman mümkün değildir; mümkün olsa bile temizlikten sonra makinenin yeniden devreye alınması ayrı bir süreç gerektirir.

Hoca temel mantığı bir benzetmeyle açıkladı: bir aracın motoruna benzin yerine yanlışlıkla su konduğunu düşünün. Motor kullanılamaz hâle gelir; ya yeni motor gerekir ya da araçtan vazgeçilir. Fabrikadaki makine için de durum aynıdır.

Arızanın etkileri böylece üç başlıkta toplanır: üretim kaybı, onarım maliyetleri ve güvenlik riski. Çalışanların tercihi, ürün kalitesiz çıksa bile makinenin içinin zarar görmemesidir; aksi hâlde çok büyük bir maliyet, çok büyük bir zaman kaybı ve bir güvenlik riski ortaya çıkar.

<!-- BELİRSİZ: "Makine Arızalarının Etkisi" slaytının sütun başlıkları karelerde okunmuyor; üç başlık altyazıdan alındı. -->

## 8. Enerji Kaynakları, Ergonomi ve Malzemeler

### 8.1 Makinelerde enerji kaynakları

Slayttaki karşılaştırma şöyledir (ekrandan, 00:40:00):

| Enerji kaynağı | Özellik |
|---|---|
| Elektrik | Yaygın ve kolay kontrol edilebilir. |
| Hidrolik | Yüksek güç ve hassasiyet. |
| Pnömatik | Hızlı ve ekonomik. |

Slayt metni: "Makinelerde kullanılan başlıca enerji kaynakları elektrik, hidrolik ve pnömatiktir. Her birinin kendine özgü avantajları ve dezavantajları vardır." Hoca tek başına elektriğin her durumda en iyisi olduğunu söyleyemeyeceğimizi, ama çoğunlukla tercih edildiğini ekledi.

### 8.2 Makinelerin tasarımında ergonomi

Hoca ergonomiye bir soruyla girdi: bir iş yerinin ya da makinenin ergonomik tasarımı cinsiyet açısından neye göre yapılır, kullanıcıların yüzde 95'ini kapsayacak biçimde erkeğe göre mi, yoksa kadına göre mi? Sohbetten gelen cevabı onaylayarak tasarımın genellikle erkeğe göre yapıldığını söyledi.

Gerekçesini tavan yüksekliği örneğiyle açıkladı. Bir iş yerinin tavan yüksekliği en uzun kullanıcı olma ihtimaline göre belirlenir. Hocanın verdiği yaklaşık değerlerle Türkiye'de ortalama erkek boyu 1,70 ile 1,80 m arasında, kadın boyu 1,60 ile 1,65 m civarındadır. Ortalama erkek boyunun üzerine 20-30 cm pay eklenerek belirlenen bir yükseklikten 1,65 m boyundaki bir kadın da rahatça yararlanır; tersine, kadın boyuna göre yapılan bir alan uzun boylu bir erkek için yetersiz kalır. İş daha çok kadınlara yönelikse tasarım kadınlara göre yapılır; ancak sanayide, ofislerde ve bina inşaatında ortalama üzerine 20-30 cm gibi bir pay eklenerek projenin gereğine göre hareket edilir.

> **Ders sonrası not:** Antropometrik tasarımda genel ilke, kullanıcıların büyük olasılıkla 5. ile 95. yüzdelik dilimi arasını kapsamaktır. Hocanın tavan ve kapı yüksekliği örneği gibi açıklık (boşluk) ölçüleri büyük kullanıcıya, yani 95. yüzdelik erkeğe göre seçilir; buna karşılık uzanma mesafesi, kumanda yeri gibi erişim ölçüleri küçük kullanıcıya, büyük olasılıkla 5. yüzdelik kadına göre seçilir. Yani "her şey erkeğe göre tasarlanır" genellemesi yalnız açıklık ölçüleri için geçerlidir.

<!-- BELİRSİZ: Ergonomi slaytı karelere düşmedi; altyazıda oranlar bozuk geçiyor ("%95", "195", "%65"), tavan yüksekliği için "1.85" ve "2.5" değerleri net değil. -->

### 8.3 Makinelerde kullanılan malzemeler

Slayttaki karşılaştırma (ekrandan, 00:45:00):

| Malzeme | Özellik |
|---|---|
| Çelik | Yüksek mukavemet ve dayanıklılık. |
| Alüminyum | Hafif ve korozyona dayanıklı. |
| Plastik | Hafif ve çeşitli şekillerde üretilebilir. |

Slayt metni: "Makinelerde kullanılan malzemeler, makinenin performansını ve ömrünü etkiler. Çelik, alüminyum ve plastik gibi malzemeler yaygın olarak kullanılır."

Hoca alüminyumla ilgili ilginç bir gerçek hikâyeye değindi: iş güvenliğindeki "sıfır iş kazası" kavramı bir alüminyum şirketi tarafından ortaya atılmıştır. Hikâyenin ayrıntısına girilmedi.

> **Ek bilgi (derste anlatılmadı):** Bu hikâye büyük olasılıkla, aynı derste anılan "Alışkanlıkların Gücü" kitabında da anlatılan, ABD'li bir alüminyum üreticisinin 1980'lerin sonunda göreve gelen yöneticisinin şirketin bütün önceliğini iş kazalarını sıfıra indirmeye vermesi ve bunun şirketin genel verimliliğini de artırması öyküsüdür.

## 9. Bağlantı Elemanları, Yağlama ve Bakım

### 9.1 Makine elemanları ve bağlantı şekilleri

Makine parçaları cıvatalar, kaynaklar ve perçinlerle birleştirilir. Bağlantılar kalıcı ve yarı kalıcı olarak ayrılır. Makine elemanları ve bağlantı şekilleri makinenin güvenliği ve dayanıklılığı için önemlidir.

<!-- BELİRSİZ: Altyazıda "cıvatalar, kaynaklar, kalıcı bağlantılar, perçinler, yarı kalıcı bağlantılar" diye geçiyor; slayt karelere düşmediği için hangi elemanın hangi gruba yazıldığı doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** Makine bilgisinde cıvatalı bağlantılar genellikle sökülebilir bağlantı, kaynak ve perçin ise sökülemez (kalıcı) bağlantı olarak sınıflandırılır.

### 9.2 Yağlama ve bakımın önemi

Yağlama ve periyodik bakım sürtünmeyi azaltır, aşınmayı önler ve makinenin ömrünü uzatır. Periyodik bakım, makinenin doğru kullanılıp kullanılmadığını da ortaya çıkarır ve kullanım hakkında geri bildirim sağlar. Amaç makineyi on yıllarca kullanabilmektir.

Hoca örnek olarak bir Japon otomobil üreticisinin motorlarını verdi. Bu motorların bu kadar uzun ömürlü olmasının bir sebebi bakım, diğer sebebi testlerdir: ürün testleri tam geçmeden kesinlikle üretime çıkarılmaz.

## 10. Kilitle-Etiketle (LOTO) Uygulaması

Aradan sonra hoca, kendi çektiği, örnek amaçlı bir prototip pano üzerindeki LOTO fotoğraflarını ekranda gösterdi (ekrandan, 01:05:00).

### 10.1 Elektrik sigortasında kilitleme

İlk örnek bir elektrik sigortası üzerindedir. Sanayide bir makinenin çalıştırılmaması gereken durumlar olur; örneğin makinenin içinde temizlik yapılıyordur. Bu durumda sigortanın kolunun üzerine özel bir aparat takılır ve bu aparata bir asma kilit asılır. Fotoğraftaki panoda iki örnek vardı:

- Sigorta kolunu kilitleyen bir aparata asılmış, üzerinde "DANGER / LOCKED OUT / DO NOT REMOVE" yazan sarı bir asma kilit.
- Kırmızı bir sigorta kilitleme aparatına asılmış, üzerinde "PROPERTY OF" yazan ve sahibinin bilgisinin yazılacağı boş satırları olan siyah bir asma kilit.

Kilidin ya da etiketin üzerine kimin çalıştığı, ne zaman başladığı ve ne kadar süre çalışılacağı yazılır. Anahtar kilidin yanında bırakılmaz. Kilitlerin renk kodları vardır; örneğin bir renk elektriği temsil eder ve bu kodlar çalışanlara bildirilir.

Temel mantık, yetkilendirilmemiş ya da uzman olmayan kişilerin uzmanı olmadıkları işlere el sürmemesidir. Kilitleme sayesinde biri orada çalışırken başka bir kişi gelip sigortayı açamaz. Sigorta açıldığında sistem çalışır; makinenin bakımı ortasında sistemin çalışması kazaya yol açar.

### 10.2 Vanalarda kilitleme

İkinci örnek vanalardır. Bir hatta bakım yapılırken gazın gelmemesi istenir. Vana da bir aparatla kilitlenir; bunun da bir renk kodu vardır (örneğin kırmızı). Üzerine mutlaka orada kimin çalıştığı, kimin kilitlediği ve çalışmanın ne zamana kadar süreceği yazılır. Hoca bunun LOTO sisteminin temel mantığını gösteren bir örnek olduğunu belirtti. Hidrolik sistemlerdeki valfler de bu etiketleme ve kilitleme düzenekleriyle korunur.

## 11. CAD/CAM, Arıza Nedenleri ve Arıza Analizi

### 11.1 Makine tasarımında CAD/CAM yazılımları

Bilgisayar destekli tasarım (CAD) ve bilgisayar destekli imalat (CAM), makine tasarımında ve imalatında yaygın olarak kullanılır. Bu yazılımlar tasarım sürecini hızlandırır ve hassas üretim sağlar. Daha kaliteli ve daha standart bir süreç ortaya çıkarır. Temel amaçlarından biri insan müdahalesini azaltıp standartlaşmayı artırmaktır.

### 11.2 Makine arızalarının nedenleri

Makine arızalarının üç temel nedeni aşırı yüklenme, yanlış kullanım ve bakım eksikliğidir. Hoca bakım eksikliğinin ve yanlış kullanımın en büyük nedenler arasında olduğunu vurguladı.

Otomobil motoru örneğine dönerek üreticinin yaklaşımını şöyle anlattı: motor düzenli ve zamanında bakım görürse, önerilen yağ ve yakıt kullanılırsa üretici motora garanti verir. Yanlış kullanım ve bakım eksikliğinde ise motor bozulur.

Aşırı yüklenme ve yanlış kullanım için hoca, telefonlarımızın da birer makine olduğunu hatırlattı. Bir filmde bir fermuarın bile bir makine olduğunun gösterildiğini, yanlış kullanılırsa onun da bozulacağını söyledi.

### 11.3 Makine arıza analizi yöntemleri

Slayttaki yöntemler (ekrandan, 01:10:00):

| Yöntem | Açıklama |
|---|---|
| Görsel inceleme | Gözle kontrol. |
| Titreşim analizi | Titreşimleri ölçme. |
| Yağ analizi | Yağın içeriğini inceleme. |

Slayt metni: "Makine arıza analizi, arızanın nedenini tespit etmek için kullanılır. Görsel inceleme, titreşim analizi ve yağ analizi gibi yöntemler yaygın olarak kullanılır."

Görsel inceleme en basit yöntemdir ve bir kılavuz gerektirmez. Hoca bunlara ürün kontrolünü de ekledi: makine ürün çıkarıyor ama ürünün kalitesi yeterli değilse, sorun makinede, sistemde ya da ilk ham maddede olabilir. Titreşim ve yağ analizleri de makinede bir arızanın gelişip gelişmediğini ortaya çıkarabilir.

## 12. Yapay Zekâ, Endüstri 4.0 ve Büyük Veri

### 12.1 Makine öğrenmesi ve yapay zekâ uygulamaları

Hoca bu konularda öğrencilerin kendisinden daha hâkim olduğunu belirterek kısa geçti. Makine öğrenmesi ve yapay zekânın makinelerdeki üç uygulaması tahmine dayalı bakım, optimizasyon (verimliliği artırma) ve kalite kontrol (hataları tespit etme) olarak sayıldı.

Tahmine dayalı bakıma otomobiller örnek verildi. Bakım aralığı belli bir kilometre olarak belirlenir, ama bakım ihtiyacı daha önce de doğabilir; örneğin yağ eksilmişse ya da bir sızıntı varsa. Yeni araçlar bu durumu ve arızaları sürücüye bildirir, sürücü de buna göre bakıma gider. Hoca bu özelliğin son 10-15 yıldır araçlarda bulunduğunu belirtti.

<!-- BELİRSİZ: Bakım aralığı altyazıda "15-2000 kilometre" diye bozuk geçiyor, büyük olasılıkla 15.000 km kastedildi. Yapay zekâ uygulamaları slaytı karelere düşmedi. -->

### 12.2 Endüstri 4.0 ve makine sistemleri

Endüstri 4.0 slaytı üç bileşenli bir döngü gösterir (ekrandan, 01:15:00): 1 IoT (Nesnelerin İnterneti), 2 bulut bilişim, 3 büyük veri. Slayt metni: "Endüstri 4.0, makine sistemlerini daha akıllı ve bağlantılı hale getiriyor. IoT, bulut bilişim ve büyük veri, Endüstri 4.0'ın temelini oluşturur." Hoca yapay zekâ temelli yaklaşımların bugün çok daha etkin olduğunu ekledi.

### 12.3 Büyük veri ve davranış: market zinciri örneği

Hoca büyük veriyi, "Alışkanlıkların Gücü" kitabında geçen gerçek bir olayla anlattı. Amerika'daki bir market zincirinde, 1990'ların sonu ile 2000'lerin başında, kupon sistemi çok yaygındı (ABD'de kupon ve kart puanı sistemi hâlâ aktiftir). Şirketteki bir çalışan, müşterilerin alışveriş verilerini kullanarak onların neye ihtiyaç duyduğunu, hatta neye ihtiyaç duyabileceğini önceden tahmin eden ve buna göre kupon gönderen bir yazılım geliştirdi. Amaç, müşterinin alışkanlıklarına göre ihtiyacını bir ay kadar önceden kestirip davranışını yönlendirmekti.

Bir gün sistem genç bir kıza hamilelik ürünleri için indirim kuponları gönderdi. Kızın babası bunu görünce şirkete şikâyette bulundu. Birkaç ay sonra kızın gerçekten hamile olduğu ortaya çıktı. Şirket bunu kızın kimlik bilgisiyle ilişkilendirilmiş alışverişlerinden, hangi ürünleri aldığından ve bunun ne anlama gelebileceğinden çıkarmıştı.

Hoca bugün büyük verinin çok daha geniş olduğunu belirtti: sosyal medya, arama motoru ve video konferans hesaplarımız gibi her şey birer veridir ve algoritmalar bu verilerle davranışlarımızı şekillendirebilir. Büyük verinin varlığı bir şeydir, onun davranışları nasıl şekillendirebileceği ayrı bir şeydir. Aynı yaklaşım makine sistemlerinde de geçerlidir: makinelere veri yükledikten sonra makinelerin, örneğin iş makinelerinin, nasıl hareket edeceği bu verilerle yönlendirilir.

## 13. Sürdürülebilir ve Geleceğin Makine Sistemleri

### 13.1 Sürdürülebilir makine sistemleri

Sürdürülebilir makine sistemlerinde enerji verimliliği, geri dönüşüm ve çevre dostu olma önem taşır. Bir makine bu niteliklere sahip değilse, örneğin 60 yıllık bir endüstri makinesiyse, doğaya zarar vermemesi için gerekli filtrasyon ve uyumlaştırma işlemleriyle iyileştirilir.

### 13.2 Geleceğin makine sistemleri

Gelecekte öne çıkacak alanlar olarak 3D yazıcılar, otonom robotlar ve nanoteknoloji sayıldı. Nanoteknoloji moleküler düzeyde üretim demektir ve temel mantığı daha az maliyetle daha fazla verim elde etmektir. Hoca bunların zaten bugün de var olan teknolojiler olduğunu vurguladı.

Bu sistemlerin güvenliğini sağlamak ayrı bir sorundur. Özellikle otonom robotlarda siber güvenlik ve etik konuları önemlidir. Hoca bilim kurgu filmlerindeki temel temanın duygu olduğunu, robotlarda duygu bulunmadığını hatırlattı. Güvenlik sistemleri ve etik ilkelerin robotlara ne kadar işlenebildiği, yapay zekânın öğrenmesinde etiğin ne ölçüde yer alabildiği tartışmalı konulardır; güvenlik açısından özellikle siber güvenlik öne çıkar.

## 14. Hidrolik, Pnömatik Sistemler ve Elektrik Motorları

### 14.1 Hidrolik sistemler

Hidrolik sistemlerin üç elemanı pompa, silindir ve valflerdir:

- **Pompa:** Sıvıyı hareket ettirir.
- **Silindir:** Doğrusal hareket üretir.
- **Valfler:** Akışı kontrol eder.

Hoca, LOTO bölümünde gösterilen etiketleme ve kilitleme düzeneklerinin bu valflerde kullanıldığını hatırlattı.

### 14.2 Pnömatik sistemler

Pnömatik sistemler sıkıştırılmış havayla çalışır; doğrusal hareket üretir ve akışı kontrol eder. Elemanları kompresör, silindir ve valflerdir. Hocanın hatırlatma yolu şudur: "hidro" sözcüğü suyu, yani sıvıyı akla getirir; pnömatik ise havayla ilgilidir. İki sistemde temel mantık aynıdır, yalnız biri sıvıyla, diğeri havayla çalışır.

### 14.3 Elektrik motorları

Slayttaki motor türleri (ekrandan, 01:20:00):

| Sıra | Tür | Açıklama |
|---|---|---|
| 1 | AC motorlar | Alternatif akım motorları. |
| 2 | DC motorlar | Doğru akım motorları. |
| 3 | Servo motorlar | Hassas kontrol sağlar. |

Slayt metni: "Elektrik motorları, makinelerde yaygın olarak kullanılan enerji dönüştürücülerdir. AC motorlar, DC motorlar ve servo motorlar farklı uygulama alanlarına sahiptir."

## 15. Güç Aktarma, Fren ve Sızdırmazlık Elemanları

### 15.1 Dişli kutuları

Dişli kutularının temel amaçları hız azaltma, hız artırma ve yön değiştirmedir.

### 15.2 Rulmanlar

- **Bilyalı rulmanlar:** Düşük sürtünme.
- **Makaralı rulmanlar:** Yüksek yük kapasitesi.
- **Konik rulmanlar.**

<!-- BELİRSİZ: Konik rulmanların slayttaki açıklaması altyazıda geçmiyor. -->

### 15.3 Kayış ve kasnak sistemleri

Kayış-kasnak sistemleri basit ve ekonomiktir; farklı hız oranlarıyla güç aktarır, titreşimi sönümler ve daha sessiz çalışma sağlar. Hoca otomobillerdeki triger kayışını örnek verdi ve onu motordaki titreşimi sönümleyen ve tekerleklerin doğru biçimde dönmesini sağlayan bir kayış-kasnak sistemi olarak anlattı.

> **Ders sonrası not:** Hoca triger kayışının tekerlekleri döndürdüğünü söyledi. Triger (zamanlama) kayışı, motorda krank milini eksantrik miliyle eş zamanlı döndürerek supapların doğru zamanda açılıp kapanmasını sağlar; tekerleklere güç aktarmaz. Kayış-kasnak sistemlerinin titreşim sönümleme ve sessiz çalışma özelliği genel olarak doğrudur.

### 15.4 Fren sistemleri

Fren sistemleri üçe ayrılır:

| Fren türü | Özellik |
|---|---|
| Disk fren | Yüksek performans. |
| Kampana fren | Ekonomik çözüm. |
| Hidrolik fren | Güçlü ve hassas. |

Hoca bu sistemlerin hepsinin performans düşünülerek tasarlandığını belirtti.

### 15.5 Sızdırmazlık elemanları

Sızdırmazlık elemanları O-ringler, keçeler ve contalardır. Özellikle sıvı ve gazla çalışan alanlarda contaların önemi çok büyüktür. Uygun conta ve uygun sızdırmazlık sağlanmazsa akışkanlar birbirine karışabilir ya da dışarı sızabilir; yanıcı bir gaz sızıntısı küçük bir kıvılcımla patlamaya yol açabilir. Hoca bunu evlerdeki muslukların contalarıyla açıkladı: iyi bir conta suyu sızdırmaz. Gaz hattında da gaza uygun conta kullanılmalıdır; conta, kullanım yerine göre seçilmelidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:21:01): Fransız İhtilali'nin sebepleri nelerdir?

> **Cevap (derste verildi):** Sohbetten gelen cevapla birlikte başlıca sebepler ekonomik çöküş ve sosyal eşitsizlik olarak sayıldı. Hoca buna Amerika'daki bağımsızlık mücadelesinin Avrupa'ya etkisini ve feodal düzenin çözülmesini ekledi.

**Soru 2** (derste sözlü, 00:40:50): Bir iş yerinin ya da makinenin ergonomik tasarımı cinsiyet açısından neye göre yapılır: kullanıcıların yüzde 95'ini kapsayacak biçimde erkeğe göre mi, kadına göre mi?

> **Cevap (derste verildi):** Hoca sohbetten gelen "erkeğe göre" cevabını onayladı. Gerekçe olarak tavan yüksekliği gibi ölçülerin en uzun kullanıcıya göre seçilmesi gerektiğini, böylece daha kısa boylu kullanıcıların da alandan yararlanabileceğini söyledi. İş ağırlıklı olarak kadınlara yönelikse tasarım kadınlara göre yapılır.

> **Ders sonrası not:** Bu cevap açıklık ölçüleri (tavan, kapı, geçiş yüksekliği) için geçerlidir. Erişim ölçüleri (uzanma mesafesi, kumanda yeri) büyük olasılıkla küçük kullanıcıya, yani 5. yüzdelik kadına göre seçilir; amaç kullanıcıların 5. ile 95. yüzdelik dilimi arasını kapsamaktır.

## Dersin Toparlaması

Bu derste makine ve ekipman güvenliği konusuna giriş yapıldı. Makine, ekipman ve makine emniyeti kavramları ayrıldı; makine emniyetinin özünün izinsiz ve yetkisiz müdahalenin önlenmesi olduğu vurgulandı. Endüstriyel makinelerin buhar makinesinden yapay zekâya uzanan gelişimi, makine sistemlerinin sınıfları ve ana bileşenleri, otomasyonun sensör, kontrol ünitesi ve aktüatörden oluşan yapısı, güvenlik standartları, arızaların maliyet ve güvenlik etkileri, enerji kaynakları, ergonomi ve malzemeler ele alındı. Sensörün devre dışı bırakılmasıyla yaşanan el kaptırma örneği ve kilitle-etiketle (LOTO) uygulamasının elektrik sigortası ve vana örnekleri, makine emniyetinin uygulamadaki karşılığını gösterdi.

Dersin ikinci yarısında arıza nedenleri ve analiz yöntemleri, yapay zekâ destekli tahmine dayalı bakım, Endüstri 4.0'ın IoT, bulut bilişim ve büyük veri bileşenleri, sürdürülebilir ve geleceğin makine sistemleri ile hidrolik, pnömatik, elektrik motorları, dişli kutuları, rulmanlar, kayış-kasnak, fren ve sızdırmazlık elemanları kısaca tanıtıldı. Hoca, makine emniyeti konusunun sonraki derslerde ayrıntılı süreçlerle sürdürüleceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
