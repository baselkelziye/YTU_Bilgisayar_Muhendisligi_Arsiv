# Ders 1 Genişletilmiş Notu: Bilgisayar Güvenliğine Genel Bakış

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin kapsamı ve önkoşul bilgiler
- 2. Temel güvenlik hedefleri: CIA üçlüsü ve güvenlik beşgeni
- 3. Etki düzeyleri
- 4. Bilgisayar güvenliğinin zorlukları
- 5. Bilgisayar güvenliği terminolojisi (RFC 2828)
- 6. Güvenlik kavramları arasındaki ilişkiler
- 7. Bilgisayar sistemindeki varlıklar
- 8. Zayıflıklar, tehditler ve saldırılar
- 9. Karşı önlemler
- 10. Tehdit eylemleri ve dağıtık sistemlerde güvenlik
- 11. Varlıklara göre tehdit örnekleri
- 12. Pasif ve aktif saldırılar
- 13. Temel güvenlik tasarım ilkeleri
- 14. Saldırı yüzeyleri ve katmanlı savunma
- 15. Güvenlik stratejisi ve standart kuruluşları
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin kapsamı ve önkoşul bilgiler

Ders, Bilgisayar Mühendisliği lisans programındaki "Bilgisayar Sistemlerinin Güvenliği" dersinin üzerine kurulan lisansüstü bir derstir. Lisans dersinde temel güvenlik kavramları verilmişti; bu derste güvenliğe daha üst bir seviyeden, önce yönetim boyutundan başlanarak bakılır, ardından lisanstaki teknik ayrıntıların üzerine çıkılır. Temel kaynak William Stallings ve Lawrie Brown'ın *Computer Security: Principles and Practice* kitabının 4. baskısıdır. Hoca kitabı, bilgisayar ve ağ güvenliği alanında çalışan ya da çalışmayı planlayan herkes için çok faydalı bir kaynak olarak tanıttı.

Ekrandaki müfredat şöyledir (ekrandan, 00:35:00):

- Genel Bakış (Overview)
- Yönetim Sorunları (Management Issues)
  - BT Güvenlik Yönetimi ve Risk Değerlendirmesi
  - BT Güvenlik Yönetiminin Uygulanması
  - Fiziksel ve Altyapı Güvenliği
  - İnsan Kaynakları Güvenliği
  - Güvenlik Denetimi (Security Auditing)
  - Hukuki ve Etik Boyutlar
- Kriptografik Algoritmalar
  - Simetrik Şifreleme ve Mesaj Gizliliği
  - Açık Anahtarlı Kriptografi ve Mesaj Kimlik Doğrulaması
- Ağ Güvenliği
  - İnternet Güvenlik Protokolleri ve Standartları
  - İnternet Kimlik Doğrulama Uygulamaları
  - Kablosuz Ağ Güvenliği

Hoca yönetim kısmında bir kurumun BT güvenliğini nasıl yöneteceğini, riskin nasıl değerlendirileceğini ve güvenlik yönetiminin nasıl kurulup uygulanacağını anlatacağını söyledi. Bilgisayar güvenliği yalnız yazılımsal saldırılar ve yetkisiz girişler olarak düşünülmemelidir: diskin çalınması gibi fiziksel saldırılar da vardır. İnsan kaynakları güvenliği, insanların bilerek ya da bilmeyerek kendi sistemlerine zarar vermesine karşı alınacak önlemleri kapsar. Kriptografi kısmında simetrik algoritmalar gizlilik açısından, asimetrik (açık anahtarlı) algoritmalar ise kimlik doğrulama açısından ele alınacaktır. Ağ güvenliğinde de kampüslerde ve şirketlerde artık yaygın kullanılan kablosuz ağların güvenliğine değinilecektir.

### 1.1 Önceden bilinmesi beklenenler

Lisansüstü ders belli bir temel üzerine kurulduğu için hoca aşağıdaki konuların bilindiğini varsayacağını söyledi (ekrandan, 00:40:00):

- Bilgisayar güvenliği teknolojileri ve ilkeleri
  - Kriptografik araçlar
  - Kullanıcı kimlik doğrulama
  - Erişim kontrolü
  - Veri tabanı ve veri merkezi güvenliği
  - Kötü amaçlı yazılımlar
  - Hizmet reddi (Denial-of-Service) saldırıları
  - Saldırı (sızma) tespiti
  - Güvenlik duvarları ve saldırı önleme sistemleri
- Yazılım güvenliği ve güvenilir sistemler
  - Tampon taşması (buffer overflow)
  - Yazılım güvenliği
  - İşletim sistemi güvenliği
  - Bulut ve IoT güvenliği

Hoca bunları somutlaştırdı: simetrik ve asimetrik şifreleme denince ne kastedildiği bilinmelidir; kötü amaçlı yazılımlar denince virüs, solucan (worm), truva atı ve botların ne olduğu, virüs ile solucan arasındaki fark ve nasıl yayıldıkları bilinmelidir; erişilebilirliğe yönelik bir saldırı olan hizmet reddi, sızma tespiti, güvenlik duvarları ve sızma önleme sistemlerinin temel mantığı bilinmelidir. Yazılımsal saldırılarda en sık kullanılan tampon taşmasının ne olduğu ve nasıl yapıldığı da önkoşuldur. Büyük sistemlerin artık bulutta çalıştığını, tost makinesinden bulaşık makinesine, klimadan kombiye kadar ev cihazlarının internete bağlanıp akıllı ev mimarisi oluşturabildiğini hatırlatan hoca, bu cihazların güvenliğine dair temel kavramların da bilinmesini beklediğini söyledi.

## 2. Temel güvenlik hedefleri: CIA üçlüsü ve güvenlik beşgeni

Slaytta ortada "veri ve servisler" (Data and services) yazan bir beşgen, çevresinde de beş güvenlik hedefi vardır: Confidentiality, Integrity, Availability, Authenticity, Accountability (ekrandan, 00:45:00). Slaytın sağ tarafındaki metin şöyledir:

- Confidentiality (gizlilik): veri gizliliği (data confidentiality), mahremiyet (privacy)
- Integrity (bütünlük): veri bütünlüğü (data integrity), sistem bütünlüğü (system integrity)
- Availability (erişilebilirlik)
- Bu üç kavram CIA üçlüsü olarak adlandırılır ve temel güvenlik hedeflerini oluşturur.
- Authenticity (özgünlük): hakiki olma, doğrulanabilme ve güvenilir olma özelliği.
- Accountability (hesap verebilirlik): bir varlığın eylemlerinin benzersiz olarak o varlığa kadar izlenebilmesi gereksinimini doğuran güvenlik hedefi.

### 2.1 Gizlilik

Gizlilik, verinin gizliliğini ve özel hayatın gizliliğini (privacy) birlikte kapsar. Ayrıntılı tanımıyla gizlilik; yetkisiz erişimin ve bilginin yetkisiz ifşasının önlenmesi, kişisel mahremiyetin ve kurumun ticari sırlarının (örneğin patentlerinin) açığa çıkmasının engellenmesidir. Bunun için bilgiye erişim sınırlandırılır ve yetkilendirilir.

Hoca bu noktada kişisel verilerin korunması kanunu (KVKK) örneğini verdi. Türkiye'de bu kanunla veri güvenliği ve gizliliği konusunda belli bir yol alındı; Avrupa'da süreç daha önce başlamıştı. Ancak bir sistemin tam olarak oturması için önce konunun algılanması ve bir duyarlılık oluşması, ardından kanunların ve yönetmeliklerin çıkması, sonra da hâkimlerin, savcıların ve kolluk kuvvetlerinin bunu nasıl işleteceğini kavraması gerekir. Firmalar belgeler imzalatsa da rahatsız edici reklam aramalarının bir anda kesilmediğini, yasa dışı aktörlerin her zaman farklı yollar bulduğunu ve yönetmeliklerin zamanla revize edilerek sistemin oturacağını söyledi.

### 2.2 Bütünlük

Bütünlük için hoca şu örneği verdi: bir arkadaşınıza e-posta, SMS ya da anlık mesajla bir mesaj ya da bir dosya gönderiyorsunuz. Bütünlük, o mesajın ya da dosyanın içeriğiyle oynanmamış, bir kısmının silinmemiş, değiştirilmemiş ve araya bir şey eklenmemiş olmasıdır.

### 2.3 Erişilebilirlik

Erişilebilirlik, sisteme, bilgiye ya da varlığa zamanında ve güvenilir biçimde ulaşılabilmesi ve bilginin kullanılabilmesidir. Hoca bunu bir e-ticaret sitesi üzerinden anlattı: sitenin 7/24 erişilebilir olması gerekir ve erişilebilir olmak, kabul edilebilir bir yanıt süresine sahip olmayı da içerir. Bir sisteme yalnız fiziksel ya da mantıksal hasar vererek zarar verilmez; sistem yerinde ve sağlam dururken kullanıcıların ona erişmesi engellenerek de zarar verilebilir.

### 2.4 Özgünlük ve hesap verebilirlik

CIA üçlüsüne son zamanlarda iki kavram daha eklenir (ekrandan, 00:50:00):

- **Authenticity:** kullanıcıların iddia ettikleri kişi olduklarının ve sisteme gelen her girdinin güvenilir bir kaynaktan geldiğinin doğrulanması. Örneğin size gelen bir mesajın gerçekten beklediğiniz kişiden gelip gelmediğinin kontrolü.
- **Accountability:** inkâr edilemezliği (nonrepudiation), caydırıcılığı, hata izolasyonunu, saldırı tespitini ve önlemeyi, olay sonrası kurtarmayı ve hukuki işlemi destekler.

Hoca hesap verebilirliği şöyle açıkladı: gelen mesajın ya da sistemdeki eylemin izlenebilmesi, bir sızma ya da zarar durumunda hatanın izole edilmesi, sızmanın tespit edilip önlenmesi ve ardından sistemin yeniden ayağa kaldırılarak gerekli hukuki ve sistemsel adımların atılması bu kavramın içindedir.

## 3. Etki düzeyleri

Bir saldırı anında yapılacak ilk iş, etkinin düzeyini belirlemektir; çünkü alınacak önlemler düzeye göre değişir. Slayttaki üç düzey şöyledir (ekrandan, 00:55:00):

| Düzey | Slayttaki tanım |
|---|---|
| Low (düşük) | Kaybın kurumun işleyişi, varlıkları ya da bireyler üzerinde sınırlı olumsuz etkisi olması beklenir. |
| Moderate (orta) | Kaybın kurumun işleyişi, varlıkları ya da bireyler üzerinde ciddi olumsuz etkisi olması beklenir. |
| High (yüksek) | Kaybın kurumun işleyişi, varlıkları ya da bireyler üzerinde ağır ya da felaket boyutunda olumsuz etkisi olması beklenir. |

Hoca üç düzeyi aynı e-ticaret sitesi örneğiyle anlattı:

- **Düşük:** Sitede kullanıcıların görüşünü almak için bir anket var. Sistem ele geçirildi ve anket verileri değiştirildi. Sızma vardır ve bir zarar vardır, ama firma için hayati değildir; anket bölümü kapatılır, olay kapanır.
- **Orta:** Saldırgan müşteri listelerini ele geçirdi. Bu ciddi bir mali zarardır, ama firma bu kaybı tolere edebiliyorsa ve firma batmıyorsa orta düzeydir.
- **Yüksek:** Saldırgan hesap ve ödeme bilgilerine ulaştı, firmanın üzerinden ciddi para transferleri yaptı, müşteri ve fatura işlemlerine erişip hayali faturalar kesti. Bu, firmanın işini kaybetmesine ve kaldıramayacağı mali kayıplara yol açar; yüksek etkidir.

Derecelendirme tamamen sistemin yapısına ve varlık sebebine bağlıdır. E-ticaret sitesindeki görüş anketinin ele geçirilmesi düşük etkili sayılırken, örneğin seçim anketleri yapan ve varlık sebebi anket olan bir kuruluş için aynı olay yüksek etkidir.

> **Hocanın vurgusu:** Bir etkiye doğru tepki verebilmek için etkiyi doğru seviyelendirmek çok önemlidir; seviyelendirme sistemden sisteme değişir.

## 4. Bilgisayar güvenliğinin zorlukları

Slayttaki on madde şöyledir (ekrandan, 01:00:00):

1. Bilgisayar güvenliği, acemiye ilk bakışta göründüğü kadar basit değildir.
2. Belirli bir güvenlik mekanizması ya da algoritması geliştirilirken bu güvenlik özelliklerine yönelik olası saldırılar her zaman düşünülmelidir.
3. Belirli servisleri sağlamak için kullanılan prosedürler çoğu zaman sezgiye aykırıdır.
4. Fiziksel ve mantıksal yerleşimin belirlenmesi gerekir.
5. Güvenlik mekanizmaları genellikle birden fazla algoritma ya da protokol içerir ve katılımcıların bazı gizli bilgilere sahip olmasını gerektirir; bu da gizli bilginin oluşturulması, dağıtılması ve korunması sorularını doğurur.
6. Saldırganın tek bir zayıflık bulması yeterlidir; tasarımcı ise kusursuz güvenlik için bütün zayıflıkları bulup gidermelidir.
7. Güvenlik hâlâ çok sık, tasarım sürecinin ayrılmaz bir parçası olmak yerine tasarım bittikten sonra sisteme eklenen sonradan akla gelen bir şeydir.
8. Güvenlik düzenli ve sürekli izleme gerektirir.
9. Kullanıcılar ve sistem yöneticileri, bir güvenlik açığı yaşanana kadar güvenlik yatırımının faydasını az görme eğilimindedir.
10. Birçok kullanıcı, hatta güvenlik yöneticileri, güçlü güvenliği bir bilgi sisteminin verimli ve kullanıcı dostu çalışmasına engel olarak görür.

Hoca bu maddeleri sektör deneyimiyle açıkladı. Güvenlik çoğu zaman basit sanılır ve hafife alınır; güvenlik bilgisi yetersiz olan biri onu küçük görebilir. Bir e-ticaret sitesi tasarlanırken bütün proje gerçekleştirilir ve sızma testleri en sona kalır; bir ağ kurulurken bütün anahtarlar, yönlendiriciler ve kenar cihazları alınır, güvenlik için ancak para kalırsa düşünülür. Güvenlik ucu açık bir kavramdır, korunan varlığın değeriyle orantılıdır. Güvenlik önlemleri genellikle kullanıcıyı rahatsız eden, kullanımı zorlaştıran ve kullanıcı dostu olmayan işlemler olarak algılandığı için baştan düşünülmez.

> **Hocanın vurgusu:** Saldırgana sistemi ele geçirmek için tek bir zayıflığı bilmesi yeterken, sistem yöneticisi bütün olası riskleri düşünüp önlem almak zorundadır. Bu önlemler yalnız mantıksal değil fiziksel saldırılara karşı da alınmalıdır.

Güvenlik, önlem almakla bitmez: bir saldırıdan sonra sistemin fiziksel ve mantıksal olarak yeniden ayağa kaldırılması ve hukuki adımlar da güvenliğin parçasıdır. Güvenlik "kur, anahtar teslim et, unut" kavramı değildir; sürekli ve düzenli olarak kontrol ve izleme gerektirir.

Hoca güvenliğin getirisinin görünmez olduğunu da vurguladı: iyi bir güvenlik sistemi kurduysanız saldırıları önlüyorsunuz demektir, yöneticiler ise "sistem zaten çalışıyor, bu yatırımın getirisi ne" diye sorar. Güvenlik, para harcanırken en son akla gelen, bir sorun olduğunda ise ilk suçlanan alandır.

## 5. Bilgisayar güvenliği terminolojisi (RFC 2828)

İnternet ve güvenlik standartlarını koyan kuruluşlardan biri IETF'tir; standartları RFC belgeleri olarak yayımlar. Bir internet teknolojisi, ağ güvenliği ya da kablosuz ağ güvenliği hakkında ayrıntılı bilgi için ilgili RFC belgesine bakmak yeterlidir. Güvenlik terminolojisi RFC 2828, *Internet Security Glossary* (Mayıs 2000) belgesinde tanımlanmıştır. Slayttaki tanımlar şöyledir (ekrandan, 01:05:00):

- **Adversary (threat agent), saldırgan:** Zararlı faaliyetler yürüten ya da yürütme niyetinde olan birey, grup, kuruluş ya da devlet.
- **Attack, saldırı:** Bilgi sistemi kaynaklarını ya da bilginin kendisini toplamaya, bozmaya, engellemeye, zayıflatmaya ya da yok etmeye çalışan her türlü kötü niyetli faaliyet.
- **Countermeasure, karşı önlem:** İstenmeyen ya da düşmanca faaliyetin işlevsel etkinliğini azaltmayı ya da casusluk, sabotaj, hırsızlık ya da hassas bilgi veya bilgi sistemlerine yetkisiz erişim ve kullanımı önlemeyi amaçlayan cihaz ya da teknikler.
- **Risk:** Bir varlığın olası bir durum ya da olay tarafından ne ölçüde tehdit edildiğinin ölçüsü; tipik olarak (1) durum ya da olay gerçekleşirse ortaya çıkacak olumsuz etkilerin ve (2) gerçekleşme olasılığının fonksiyonudur.
- **Security Policy, güvenlik politikası:** Güvenlik servislerinin sağlanmasına yönelik kriterler kümesi; sistemler ve veriler için bir güvenlik durumunu korumak amacıyla bir veri işleme tesisinin faaliyetlerini tanımlar ve sınırlar.
- **System Resource (Asset), sistem kaynağı (varlık):** Büyük bir uygulama, genel destek sistemi, yüksek etkili program, fiziksel tesis, kritik sistem, personel, ekipman ya da mantıksal olarak ilişkili bir sistem grubu.
- **Threat, tehdit:** Yetkisiz erişim, bilginin yok edilmesi, ifşası, değiştirilmesi ve/veya hizmet reddi yoluyla kurumun işleyişini (görev, işlev, imaj ya da itibar dahil), varlıklarını, bireyleri, diğer kurumları ya da ulusu olumsuz etkileme potansiyeline sahip her durum ya da olay.
- **Vulnerability, zayıflık:** Bir bilgi sisteminde, sistem güvenlik prosedürlerinde, iç denetimlerde ya da uygulamada bulunan ve bir tehdit kaynağınca istismar edilebilecek ya da tetiklenebilecek zayıflık.

> **Ek bilgi (derste anlatılmadı):** RFC 2828, 2007'de yayımlanan RFC 4949 (*Internet Security Glossary, Version 2*) ile güncellenmiştir. Güncel terim tanımları için RFC 4949'a bakılır.

Hoca bu tanımları açarken şunları ekledi. Saldırgan yalnız bir kişi ya da grup değil, bir devlet de olabilir: her şey ağ üzerinden yürüdüğü için devletler arası çatışmalar da dijital ortama taşınmıştır ve bu, yakın dönemdeki uluslararası krizlerde açıkça görülmüştür. Saldırının amacı rahatsız etmek, zarar vermek, hizmeti geciktirmek, sistemi tamamen çalışamaz hale getirmek ya da bir ticari sırrı ele geçirmek olabilir. Risk düşük, orta ya da yüksek olabilir ve verilen hizmete ve varlığın değerine bağlıdır; ne kadar çok dikkat çekiyorsanız o kadar çok saldırı alırsınız. Tehdit, zarar verme potansiyelidir. Zayıflık ise yalnız fiziksel sistemde değil, oluşturulan güvenlik politikalarında ya da altyapının kurulmasında da bulunabilen, kötüye kullanılabilecek her türlü açıktır.

## 6. Güvenlik kavramları arasındaki ilişkiler

Kavramlar arasındaki ilişki slayttaki şekilde (Figure 1.2 Security Concepts and Relationships) gösterilir (ekrandan, 01:10:00). Şekildeki oklar metin olarak şöyledir:

```text
Owners (sahipler)        --value (değer verir)-------------> assets (varlıklar)
Owners                   --impose (uygular)----------------> countermeasures (karşı önlemler)
Owners                   --wish to minimize (azaltmak ister)-> risk
countermeasures          --to reduce (azaltır)-------------> risk
risk                     --to (üzerinde)-------------------> assets
Threat agents (saldırganlar) --wish to abuse and/or may damage--> assets
Threat agents            --give rise to (yol açar)---------> threats (tehditler)
threats                  --to (yönelik)--------------------> assets
threats                  --that increase (artırır)---------> risk
```

Hoca şekli ortadaki varlıktan başlayarak anlattı. Varlık, verilen hizmete göre her şey olabilir: bir ağ hizmeti, bir web sitesinin erişilebilirliği ya da elektronik bankacılık hizmeti. Banka örneğinde amaç insanların şubelere yığılmamasıdır; site erişilemez olur, işlemler zaman aşımına düşerse varlık zarar görmüş olur.

Varlığın sahibi için varlığın bir değeri vardır ve sahip, o değere zarar gelmesin diye önlem alır ve para harcar. Harcanan para varlığın değeriyle orantılıdır: 100 liralık bir varlık için 200 lira, 10 liralık bir varlık için 100 lira harcanmaz; ama 1000 liralık bir varlık için 100 lira gözü korkutmaz. Sahibin amacı varlık üzerindeki riski en aza indirmektir. Şeklin sağ tarafındaki saldırganın amacı ise bir zayıflığı kullanarak varlığa zarar vermek, onu kötüye ya da amacı dışında kullanmaktır. Bunun için tehditler oluşturur; tehditler riski artırır, risk arttıkça sahibin alması gereken karşı önlemler de artar.

Bu kapalı bir döngüdür: ortada hiç saldırgan yoksa risk de önlem de yoktur; saldırgan çoksa risk vardır ve önlem almak gerekir.

Hoca döngünün sınırını bir şifreleme örneğiyle anlattı: şifrelemede amaç asla çözülemeyecek bir şifre elde etmek değildir; amaç, şifre çözüldüğünde bilginin artık bir değerinin kalmamasıdır. Bir ordunun askerlerine gönderdiği şifreli bir emir karşı tarafın eline geçerse, ancak emir uygulanmadan önce çözüldüğünde değerlidir; uygulandıktan sonra çözmenin pratik bir anlamı kalmaz.

## 7. Bilgisayar sistemindeki varlıklar

Bilgisayar sistemindeki varlıklar dört gruptur:

- **Donanım:** bilgisayar sisteminin kendisi, işlem birimleri, depolama birimleri, iletişim cihazları; işlemci, RAM, disk, yönlendirici ve anahtar gibi donanımsal varlıklar.
- **Yazılım:** işletim sistemi, sistem yazılımları ve uygulamalar.
- **Veri:** dosyalar ve veri tabanları; ayrıca güvenlik politikaları ve kurallarıyla ilgili veriler, şifre dosyaları ve kural dosyaları.
- **İletişim hatları ve ağlar:** geniş alan ağı bağlantıları, köprüler, yönlendiriciler, anahtarlar ve erişim noktaları.

## 8. Zayıflıklar, tehditler ve saldırılar

Slayttaki sınıflandırma şöyledir (ekrandan, 01:15:00):

- Zayıflık kategorileri
  - Bozulmuş (corrupted): bütünlük kaybı
  - Sızdıran (leaky): gizlilik kaybı
  - Erişilemez ya da çok yavaş (unavailable or very slow): erişilebilirlik kaybı
- Tehditler
  - Zayıflıkları istismar edebilir
  - Bir varlığa yönelik olası bir güvenlik zararını temsil eder
- Saldırılar (gerçekleştirilmiş tehditler)
  - Pasif: sistem kaynaklarını etkilemeden sistemden bilgi öğrenmeye ya da bilgiyi kullanmaya çalışır
  - Aktif: sistem kaynaklarını değiştirmeye ya da işleyişlerini etkilemeye çalışır
- Kaynağına göre sınıflandırma
  - İçeriden (insider): güvenlik çevresinin içindeki bir varlık tarafından başlatılır
  - Dışarıdan (outsider): çevrenin dışından başlatılır

Hoca zayıflık kategorilerinin her birinin CIA üçgeninin bir köşesine karşılık geldiğini vurguladı: neyi kaybederseniz o köşe etkilenir. Tehdit ise zayıflığı kötüye kullanma yeteneği ya da varlığa zarar verme potansiyelidir.

Tehditler eylem türüne göre pasif ve aktif olarak ayrılır. Pasif saldırı, sistemin bütünlüğüne ya da hizmetine zarar vermeyen, bilgi toplamaya yönelik saldırıdır. Örneğin ağı dinleyen (sniffing) biri ağın çalışmasına fiziksel bir etki yapmaz; amacı karşılıklı mesajlaşma bilgilerini, şifreleri ve erişim bilgilerini toplamaktır. Aktif saldırı ise sistemin işleyişini ya da veriyi değiştirmeye veya sisteme erişimi engellemeye yönelik saldırıdır.

Kaynağına göre içeriden gelen saldırılar önemli bir paya sahiptir. Hoca, uluslararası raporlara göre saldırıların yaklaşık %80'inin içeriden geldiğini söyledi. Kurum dışarıya karşı güvenlik duvarları ve politikalarla korunurken içeride maaşından, zammından ya da terfisinden memnun olmayan, bir arkadaşına ya da yöneticisine kızan bir çalışan sisteme zarar verebilir. Ya da bir çalışan sosyal mühendisliğe kanıp yöneticiden gelmiş gibi görünen bir e-postayı tıklar, sisteme botlar kurulur ve bu botlarla sisteme zarar verilir. Dışarıdan gelen saldırılar ise sistemin çevresinin (perimeter) dışından gelir.

> **Ders sonrası not:** İçeriden gelen saldırıların oranı raporlara ve tanıma göre büyük ölçüde değişir; %80 değeri büyük olasılıkla belirli raporlara dayanan bir yaklaşık değerdir ve genel bir sabit olarak alınmamalıdır.

## 9. Karşı önlemler

Slayttaki üçgen şemada karşı önlemler şöyle özetlenir (ekrandan, 01:20:00):

- Güvenlik saldırılarıyla başa çıkmak için kullanılan araçlardır: önleme (prevent), tespit (detect), kurtarma (recover).
- Karşı önlemin kendisi yeni zayıflıklar getirebilir.
- Artık (residual) zayıflıklar kalabilir.
- Hedef, varlıklar üzerindeki artık risk düzeyini en aza indirmektir.

Sistem değerlidir: iş yapılır, para kazanılır, veriler tutulur ve kanuni yükümlülükler vardır. Güvenlikteki birinci amaç saldırıyı önlemektir. Ancak bir sızma olduysa onu tespit etmek de önemlidir; "cehalet mutluluktur" mantığıyla saldırıya uğradığınızı fark etmeyip kendinizi güvende hissedebilirsiniz. Özellikle pasif saldırılarda içeri giren biri akan bütün verileri ve mesajları toplarken sisteme zarar vermediği için güvenlik sisteminin kusursuz çalıştığı düşünülebilir; bunu tespit etmek için ciddi yatırım gerekir. Saldırı tespit edildikten sonra da sistemin eski haline döndürülmesi (recover) gerekir.

Önlemler riski azaltmak için alınır. Ancak örneğin sisteme bir güvenlik duvarı eklendiğinde risk azalırken o donanım ve yazılımın kendi zayıflıkları da sisteme dahil edilmiş olur. Her önlem sistemi büyütür ve yeni zayıflık olasılığını artırır. Bu yüzden önlem için konan cihazların zayıflıkları da izlenmeli ve oradan gelebilecek saldırılar da hesaba katılmalıdır.

## 10. Tehdit eylemleri ve dağıtık sistemlerde güvenlik

### 10.1 Tehdit sonuçları ve eylemleri

Hoca tehdit sonuçlarını ve bunlara karşılık gelen eylemleri gösteren bir tabloyu özetledi: yetkisiz ifşa, yani kişisel ya da duyarlı verilerin yetkisiz kişilere açılması ya da yetkisiz kişilerce erişilmesi; verilere zarar vermekten çok erişimi engellemeye yönelik eylemler; ve sızma. Hizmetin bozulması (disruption) sonucu altında incapacitation (işlevsiz bırakma), corruption (bozma) ve obstruction (engelleme) eylemlerini saydı ve tablonun geri kalanını slayttan incelemeyi önerdi. <!-- BELİRSİZ: tehdit sonuçları tablosunun karesi yok; tablonun tamamı kareden doğrulanamadı. -->

> **Ek bilgi (derste anlatılmadı):** Kitaptaki tablo RFC 4949'a dayanır ve dört tehdit sonucunu sayar: yetkisiz ifşa (exposure, interception, inference, intrusion), aldatma (masquerade, falsification, repudiation), bozma (incapacitation, corruption, obstruction) ve gasp (misappropriation, misuse).

### 10.2 Dağıtık çok kullanıcılı sistemler

Eskiden bilgisayarlar tek görevli ve tek kullanıcılıydı (single tasking, single user). Teknoloji geliştikçe çok görevli ama tek kullanıcılı, ardından çok görevli ve çok kullanıcılı sistemler çıktı; bugün yaygın olan dağıtık (distributed) sistemlerdir. Böyle bir sistemde birden fazla bilgisayar (örneğin A ve B sistemleri), bu sistemlerdeki veriler, sistemden talepte bulunan kullanıcılar, kullanıcıların çalıştırdığı programlar, programların eriştiği veriler ve bilgisayarları birbirine bağlayan bağlantılar vardır. Bu yüzden ayrı ayrı denetlenmesi gerekenler şunlardır:

- Kullanıcıların sisteme erişimi (user access control)
- Verilerin sisteme girişi
- Kullanıcıların çalıştırdığı süreçlerin verilere erişimi
- Veriler bir sistemden diğerine iletilirken bağlantının güvenliği

Güvenlik bu nedenle karmaşık, çok seviyeli ve çok katmanlı bir kavramdır.

## 11. Varlıklara göre tehdit örnekleri

Slayttaki tablo (Computer and Network Assets, with Examples of Threats) şöyledir (ekrandan, 01:25:00):

| Varlık | Erişilebilirlik | Gizlilik | Bütünlük |
|---|---|---|---|
| Donanım | Ekipman çalınır ya da devre dışı bırakılır, hizmet reddedilir. | Şifrelenmemiş bir CD-ROM ya da DVD çalınır. | (boş) |
| Yazılım | Programlar silinir, kullanıcıların erişimi engellenir. | Yazılımın yetkisiz bir kopyası çıkarılır. | Çalışan bir program, ya çalışma sırasında hata vermesi ya da istenmeyen bir iş yapması için değiştirilir. |
| Veri | Dosyalar silinir, kullanıcıların erişimi engellenir. | Verinin yetkisiz okunması yapılır. İstatistiksel verinin analiziyle alttaki veri ortaya çıkarılır. | Mevcut dosyalar değiştirilir ya da yeni dosyalar uydurulur. |
| İletişim hatları ve ağlar | Mesajlar yok edilir ya da silinir. İletişim hatları ya da ağlar kullanılamaz hale getirilir. | Mesajlar okunur. Mesajların trafik deseni gözlemlenir. | Mesajlar değiştirilir, geciktirilir, yeniden sıralanır ya da çoğaltılır. Sahte mesajlar uydurulur. |

Hoca donanımın bütünlük hücresinin neden boş olduğunu şöyle açıkladı: donanım bir bütündür; bütünlüğünü kaybederse işlevsiz hale gelir. Donanım ya çalışır ya çalışmaz, bu yüzden donanıma özgü bir bütünlük tehdidi aklına gelmediğini söyledi.

Yazılımın bütünlüğüne yönelik tehdit iki amaçla yapılabilir. Program değiştirilerek çalışamaz hale getirilebilir; ya da program asıl işlevini sürdürürken başka işler de yapacak biçimde değiştirilebilir. Hocanın örneğinde verileri şifreleyen bir yazılım değiştiriliyor: hâlâ şifreleme yapıyor, beklenen işlemi yerine getiriyor ama arka planda işlediği verileri internet üzerinden başka bir yere gönderiyor.

İletişim satırında farkı şöyle özetledi: mesajın yok edilmesi erişilebilirliğe, okunması gizliliğe yönelik tehdittir. Bütünlük tehdidinde ise mesaj ulaşır ama gönderilen mesaj değildir: içeriği değiştirilmiş olabilir; sıralı bir mesajsa sırası değiştirilmiş olabilir; aynı mesaj tekrar edilerek farklı sıralarda farklı anlamlar çıkarılmaya çalışılabilir ya da araya uydurma mesajlar eklenmiş olabilir.

## 12. Pasif ve aktif saldırılar

Pasif saldırılar, sistemin genel işleyişini öğrenmeye çalışan ve sistemi etkilemeyen saldırılardır: iletimin ve trafiğin izlenmesi. Amaç saldırganın bilgi toplaması ve bu bilgiyi daha sonra başka aktif saldırılarda kullanmasıdır. İki türü vardır:

- Mesaj içeriğinin ele geçirilmesi (release of message contents)
- Trafik analizi (traffic analysis)

Aktif saldırılar sistemi ya da kaynağı doğrudan değiştirmeye ya da yok etmeye yöneliktir. Dört kategorisi vardır:

- Yeniden gönderme (replay)
- Kılık değiştirme, maskeleme (masquerade)
- Mesajın değiştirilmesi (modification of messages)
- Hizmet reddi (denial of service)

Hoca güvenlik gereksinimlerinin (erişim kontrolü, güvenlik kontrolleri vb.) ayrıntılarının önkoşul olarak paylaşılan lisans sunumlarında bulunduğunu söyleyerek bu kısmı hızlı geçti.

## 13. Temel güvenlik tasarım ilkeleri

Hoca temel güvenlik tasarım ilkelerini sırayla saydı:

- Mekanizma ekonomisi (economy of mechanism)
- <!-- BELİRSİZ: altyazıda "tekrar geriye dönebilme" diye geçen ilke kareden doğrulanamadı; büyük olasılıkla fail-safe defaults (güvenli varsayılanlar) kastedildi. -->
- Açık tasarım (open design)
- Yetkilerin ayrılması (separation of privilege): herkesin her yetkiye sahip olmaması, seviyeli ve hiyerarşik bir yetkilendirme mekanizması.
- En az yetki (least privilege): herkese her yetki değil, kişilere, kullanıcılara ve sistemlere ihtiyaç duydukları en az yetkinin verilmesi.
- En az ortak mekanizma (least common mechanism): rollerin mümkün olduğunca ayrılması.
- İzolasyon (isolation)
- Modülerlik (modularity)
- Katmanlama (layering)
- En az şaşırtma (least astonishment)

> **Hocanın vurgusu:** İzolasyon özellikle önemlidir, çünkü saldırıyı yerelleştirmeyi ve etkisini sınırlı tutmayı sağlar.

Hoca mekanizma ekonomisini "en az maliyetle en fazla güvenlik" olarak, en az şaşırtma ilkesini de "amaç insanları hayran bırakmak ya da şaşkına çevirmek değil, güvenliği sağlamaktır" diye yorumladı ve bu ilkeyi en önemlilerinden biri olarak gösterdi.

> **Ders sonrası not:** Hoca mekanizma ekonomisini maliyet açısından açıkladı; kitaptaki tanımda bu ilke büyük olasılıkla tasarımın mümkün olduğunca basit ve küçük tutulmasını ifade eder (basit tasarım daha kolay test edilir ve doğrulanır). En az şaşırtma ilkesi de kitapta büyük olasılıkla bir programın ya da arayüzün kullanıcıyı en az şaşırtacak biçimde davranması, yani kullanıcının beklentisine uygun yanıt vermesi olarak tanımlanır.

## 14. Saldırı yüzeyleri ve katmanlı savunma

### 14.1 Saldırı yüzeyi

Saldırı yüzeyi, bir sistemdeki erişilebilir ve istismar edilebilir zayıflıklardan oluşur. Slayttaki örnekler şunlardır (ekrandan, 01:35:00):

- Dışa açık web ve diğer sunuculardaki açık portlar ve bu portları dinleyen kod
- Güvenlik duvarının içinde sunulan servisler
- Gelen veriyi, e-postayı, XML'i, ofis belgelerini ve sektöre özgü özel veri alışverişi biçimlerini işleyen kod
- Arayüzler, SQL ve web formları
- Hassas bilgiye erişimi olan ve sosyal mühendislik saldırısına açık bir çalışan

Saldırı yüzeyleri üç grupta toplanır:

- **Ağ saldırı yüzeyi:** ağdaki bütün cihazlar, cihazlardaki açık ve denetlenmeyen portlar ve ağda kullanılan protokollerdeki zafiyetler.
- **Yazılım saldırı yüzeyi:** işletim sistemi dahil kullanılan bütün programlardaki zayıflıklar.
- **İnsan saldırı yüzeyi:** çalışanların bilerek ya da bilmeyerek, eğitim eksikliği ya da kötü niyet nedeniyle saldırıya kapı açması.

İnsan saldırı yüzeyi için hoca Stuxnet saldırısını örnek verdi. Bir ülkenin nükleer tesislerindeki motorlar SCADA sistemleriyle kontrol ediliyordu. Bir kullanıcının flash belleğiyle SCADA sistemine sızan Stuxnet zararlı yazılımı, hocanın anlatımına göre normalde 700 devir/dakikada çalışan motorların 1000 devir/dakikada dönmesini sağlarken kontrol panelinde 700 devir/dakika gösterilmesini sağladı ve tesisi fiziksel olarak çalışamaz hale getirdi.

> **Ders sonrası not:** Stuxnet'in hedeflediği sistemler büyük olasılıkla uranyum zenginleştirme santrifüjlerini süren frekans dönüştürücüler ve bunları kontrol eden Siemens PLC'leriydi; yazılım dönüş hızını normal değerin çok üstüne çıkarıp sonra çok aşağıya indirirken operatörlere normal değerler gösteriyordu. Hocanın verdiği 700 ve 1000 devir/dakika değerleri büyük olasılıkla mekanizmayı anlatmak için kullanılmış temsili sayılardır.

### 14.2 Katmanlı savunma ve risk

Güvenliğin katmanlı yapılması (layering) temel stratejilerden biridir: hem yetkilendirme hem güvenlik önlemleri katman katman kurulur. Hoca, herkesin ya kullanıcı ya yönetici olduğu ve küçük bir program kurmak ya da ağda bir işlem yapmak için bile kullanıcılara yönetici yetkisi verildiği bir yapıyı katmanı az olan sisteme örnek gösterdi. Hocanın anlatımından kurulan ilişki şöyledir:

| | Küçük saldırı yüzeyi | Büyük saldırı yüzeyi |
|---|---|---|
| Az katman (sığ savunma) | Ciddi risk (orta) | Yüksek risk |
| Çok katman (derin savunma) | Düşük risk | Orta risk |

<!-- BELİRSİZ: bu tablonun slaytı karelerde yok; tablo hocanın sözlü anlatımından kurulmuştur, az katman ve küçük yüzey hücresinin slayttaki tam adı doğrulanamadı. -->

Düzgün bir katmanlı yapı kurulduğunda, kişilere yalnız ihtiyaç duydukları kadar yetki verildiğinde ve saldırıyı izole edecek yapı oluşturulduğunda küçük saldırı yüzeyi düşük risk oluşturur. Büyük yüzey bile yalnız orta risk oluşturur, çünkü saldırıyı izole etme yeteneği vardır.

## 15. Güvenlik stratejisi ve standart kuruluşları

### 15.1 Bilgisayar güvenlik stratejisi

Slayttaki dört bileşen şöyledir (ekrandan, 01:40:00):

- **Güvenlik politikası (Security Policy):** bir sistemin ya da kurumun hassas ve kritik sistem kaynaklarını korumak için güvenlik servislerini nasıl sağladığını belirleyen ya da düzenleyen kural ve uygulamaların resmi beyanı.
- **Güvenlik uygulaması (Security Implementation):** birbirini tamamlayan dört eylem yolunu içerir: önleme (prevention), tespit (detection), yanıt (response), kurtarma (recovery).
- **Güvence (Assurance):** hem sistem tasarımını hem sistem uygulamasını kapsar; bir bilgi sisteminin, sistemin güvenlik politikasının uygulandığı biçimde çalıştığına güvenmek için gerekçe sağlayan özelliğidir.
- **Değerlendirme (Evaluation):** bir bilgisayar ürününü ya da sistemini belirli ölçütlere göre inceleme süreci; test içerir ve biçimsel analitik ya da matematiksel teknikler de içerebilir.

Hoca stratejinin kullanıcı kimlik doğrulamadan erişim kontrolüne kadar politikaların önceden belirlenmesini ve bir saldırıdan sonra geri dönmek için ne kadar süre gerektiğinin planlanmasını kapsadığını söyledi. Değerlendirme, sonraki konu olan BT güvenlik yönetiminin de temelidir: hem riskin hem varlığın değerlendirilmesi ve buna göre bir güvenlik stratejisi belirlenmesi gerekir.

### 15.2 Standart kuruluşları

Güvenlik çok geniş bir kavramdır ve saldırılar artık yerel değildir: evdeki buzdolabından çamaşır makinesine, akıllı televizyondan klimaya kadar her şeye uzaktan erişilebiliyorsa saldırganlar da uzaktan erişebilir; artık sınır yoktur. Herkesin aynı şeylerden söz edebilmesi için uluslararası standartlar gerekir. Slayttaki bilgi şöyledir (ekrandan, 01:45:00):

- Standartlar, yönetim uygulamalarını ve güvenlik mekanizmaları ile servislerinin genel mimarisini kapsamak için geliştirilmiştir.
- Bu kuruluşların en önemlileri:
  - **National Institute of Standards and Technology (NIST):** ölçüm bilimi, standartlar ve ABD hükümetinin kullanımına yönelik teknoloji ile ABD özel sektör inovasyonunun desteklenmesiyle ilgilenen bir ABD federal kurumu.
  - **Internet Society (ISOC):** internetin geleceğini ilgilendiren konularda öncülük eden profesyonel bir üyelik topluluğu; internet altyapı standartlarından sorumlu grupların çatı kuruluşu.
  - **International Telecommunication Union (ITU-T):** hükümetlerin ve özel sektörün küresel telekomünikasyon ağlarını ve servislerini koordine ettiği bir Birleşmiş Milletler kurumu.
  - **International Organization for Standardization (ISO):** çalışmaları Uluslararası Standartlar olarak yayımlanan uluslararası anlaşmalarla sonuçlanan bir sivil toplum kuruluşu.

> **Ek bilgi (derste anlatılmadı):** Hocanın daha önce RFC'leri yayımlayan kuruluş olarak andığı IETF (Internet Engineering Task Force), ISOC çatısı altında çalışan gruplardan biridir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:17:02): Saldırılar geldiği yere göre içeriden ve dışarıdan diye sınıflandırılıyor. Aktif ve pasif saldırı ayrımı neye göre yapılır?

> **Çözüm (derste verildi):** Ayrım saldırının eylemine göre yapılır. Ağı dinleyen saldırgan ağın akışına ve veri iletimine zarar vermez; amacı sistemle ilgili bilgi toplamaktır, bu pasif saldırıdır. Ağa paketler gönderip ağı işgal eden ve diğerlerinin veri gönderemez hale gelmesine yol açan saldırgan ise sistemin işleyişini etkiler, bu aktif saldırıdır.

**Soru 2** (derste sözlü, 01:25:19): Donanım varlıkları için erişilebilirliğe, gizliliğe ve bütünlüğe yönelik tehditler neler olabilir?

> **Çözüm (derste verildi):** Erişilebilirliğe tehdit, donanımın fiziksel olarak çalınması ya da devre dışı bırakılmasıdır; bu durumda hizmet verilemez. Gizliliğe tehdit, şifrelenmemiş bir CD, DVD ya da diskin çalınmasıdır. Bütünlük için hocaya göre donanıma özgü bir tehdit yoktur: donanım bütünlüğünü kaybederse işlevsiz hale gelir, yani ya çalışır ya çalışmaz (ekrandaki tabloda bu hücre boştur, ekrandan, 01:25:00).

## Dersin Toparlaması

Bu giriş dersinde bilgisayar ve ağ güvenliğinin ortak terminolojisi kuruldu. Güvenliğin temel hedefleri CIA üçlüsü (gizlilik, bütünlük, erişilebilirlik) ve buna eklenen özgünlük ile hesap verebilirlik olarak tanımlandı; bir saldırının etkisinin düşük, orta ya da yüksek olarak sistemin varlık sebebine göre derecelendirilmesi gerektiği örneklerle gösterildi. RFC 2828 tanımlarıyla saldırgan, saldırı, karşı önlem, risk, politika, varlık, tehdit ve zayıflık kavramları verildi ve bu kavramlar sahip ile saldırgan arasındaki kapalı bir risk döngüsü olarak ilişkilendirildi. Ardından donanım, yazılım, veri ve iletişim varlıklarına yönelik tehditler CIA ekseninde tablolaştırıldı, pasif ve aktif saldırı türleri sayıldı, karşı önlemlerin de yeni zayıflıklar getirdiği vurgulandı.

Dersin son kısmında temel güvenlik tasarım ilkeleri, ağ, yazılım ve insan saldırı yüzeyleri, katmanlı savunmanın riske etkisi, güvenlik stratejisinin dört bileşeni (politika, uygulama, güvence, değerlendirme) ve uluslararası standart kuruluşları ele alındı. Hoca, değerlendirme kavramının sonraki konu olan BT güvenlik yönetimi ve risk değerlendirmesinin başlangıç noktası olacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
