# Ders 5 Genişletilmiş Notu: İnsan Kaynakları Güvenliği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin yeri ve planı
- 2. Güvenlik farkındalığı, eğitimi ve öğretimi
- 3. İstihdam uygulamaları ve politikaları
- 4. İstihdamın sona ermesi
- 5. E-posta ve internet kullanım politikaları
- 6. Güvenlik olaylarına müdahale
- 7. Bilgisayar güvenliği olay müdahale ekibi (CSIRT)
- 8. Olayların algılanması, triyaj ve müdahale
- 9. Olayların belgelenmesi ve bilgi akışı
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin yeri ve planı

Ders, güvenliğin yönetimsel yönünü işleyen bölümün devamıdır. Hoca, lisansüstü bir ders olduğu için erişim kontrolü, şifreleme ve diğer temel güvenlik konularında öğrencilerin hızlı bir ön bilgisi olduğunu varsaydıklarını, bu yüzden önce yönetimsel süreçlerle başlayıp sonra teknik konulara derinlemesine gireceklerini hatırlatır. Önceki derslerde risk seviyelendirmesi, varlıkların değerlendirilmesi ve kabul edilebilir risk düzeyi; bir önceki derste ise fiziksel ve altyapı güvenliği işlenmişti. Bu derste aynı yapının insan boyutu, yani insan kaynakları güvenliği ele alınır.

<!-- BELİRSİZ: 00:11-00:20 arasında ses paraziti yüzünden altyazı büyük ölçüde boş; bu aralıkta önceki derslerin özeti ve konuya giriş yapılmış olabilir. -->

Slayttaki ders planı (ekrandan, 00:15:00):

- Güvenlik farkındalığı, eğitimi ve öğretimi (Security Awareness, Training, and Education)
- İstihdam uygulamaları ve politikaları (Employment Practices and Policies)
- E-posta ve internet kullanım politikaları (E-Mail and Internet Use Policies)
- Bilgisayar güvenliği olay müdahale ekipleri (Computer Security Incident Response Teams)

Hoca ilerleyen bir noktada dersin amacını da açıklar: teknik ayrıntının bu birkaç haftada az olmasının nedeni, konuya bir mühendis gözünün yanında bir yönetici, yürütücü ve planlayıcı gözüyle, resmin bütününe bakabilmeyi göstermektir. Bu yönetimsel bölüm bittiğinde şifrelemeye ve Kerberos gibi daha teknik konulara geçilecektir. Bugün firması olup da BT'si olmayan ya da BT ile ilgili işi olmayan kurum kalmadığı için BT güvenliği artık kurumun kendi güvenliği haline gelmiştir. Bu güvenlik binanın güvenliğinden, hırsız alarmlarından ve kapalı devre kamera sistemlerinden başlar; önceki derste deprem, sel ve toza karşı önlemler konuşulmuştu, şimdi sıra insana karşı önlemlerdedir. Hocanın ifadesiyle bir sisteme ne kadar para verilirse verilsin, sistem onu çalıştıran ve kullanan kişi kadar değerlidir.

## 2. Güvenlik farkındalığı, eğitimi ve öğretimi

### 2.1 Standartlardaki yeri ve kuruma faydaları

Güvenlik farkındalığı, eğitimi ve öğretimi konusu pek çok standartta ve standartlarla ilgili belgede öne çıkar; bunlar arasında ISO 27002 (Code of Practice for Information Security Management) ve NIST SP 800-100 (Information Security Handbook: A Guide for Managers) vardır (ekrandan, 00:20:00).

Hoca, bu tür programların kuruma (firma, şirket ya da üniversite fark etmez) ne kazandırdığını sorar ve dört temel faydası olduğunu söyler:

- Birincisi ve en önemlisi çalışan davranışını iyileştirmektir.
- İkincisi çalışanların hesap verebilirliğini artırmaktır. Eğitim vermeyen, öğretmeyen bir kurumun çalışandan herhangi bir beklentisi olamaz. Çalışanlar güvenlik politikaları, şirket politikaları ve yaptıkları işle ilgili politikalar hakkında farkındalık eğitimi aldıktan sonra bu politikalardan sorumlu tutulabilir.
- Üçüncüsü, altyazıda tam duyulmasa da, kurumun çalışan davranışlarından doğan sorumluluğunu azaltmakla ilgilidir.
- <!-- BELİRSİZ: Dördüncü fayda altyazıda duyulmuyor (00:22:25 civarı). -->

> **Ek bilgi (derste anlatılmadı):** Dersin dayandığı ders kitabı büyük olasılıkla Stallings ve Brown'un "Computer Security: Principles and Practice" kitabıdır. Bu kitapta dört fayda büyük olasılıkla şöyle sayılır: çalışan davranışını iyileştirmek, çalışanları sorumlu tutabilme yeteneğini artırmak, kurumun çalışan davranışından doğan yükümlülüğünü azaltmak ve yasal düzenlemelere ve sözleşme yükümlülüklerine uymak.

### 2.2 İnsan faktörü ve öğrenme sürekliliği

Hoca insan faktörünü bilgisayar sistemlerinin ve bilgi varlıklarının güvenliğinde belirleyici bir unsur olarak anlatır. İnsanlar hatayla ya da bilmeden güvenlik açığına yol açabilir. NIST belgesine göre kullanıcılar seviyelendirilir ve BT ile ilgili kişilere, işlerini ilgilendiren güvenlik hususlarında eğitim verilmelidir. Eğitim başlangıç, orta ve ileri olmak üzere seviyelere ayrılır. Bunun nedeni kullanıcıların çok farklı olmasıdır: bilgisayarı yalnız e-postasına bakmak için kullanan biri ile muhasebe işlemleri yapan ya da stok takip eden birinin BT kullanımı çok farklıdır; eğitim de buna göre seviyelendirilmelidir.

<!-- BELİRSİZ: 00:23-00:30 arasında altyazı kesik kesik; NIST belgesinin hangi bölümünden söz edildiği ve şeklin nasıl anlatıldığı tam anlaşılmıyor. -->

Slayttaki "BT Öğrenme Sürekliliği" (Figure 17.1 Information Technology (IT) Learning Continuum) şekli bu basamaklanmayı gösterir (ekrandan, 00:25:00). Alttan üste doğru:

| Basamak | Hedef kitle | İçerik |
|---|---|---|
| Farkındalık (Awareness) | Tüm çalışanlar | Güvenlik farkındalığı |
| Güvenlik temelleri ve okuryazarlığı | BT sistemleriyle ilgili tüm çalışanlar | Security Basics and Literacy |
| Eğitim (Training) | Rollere göre | BT sistemlerine göre işlevsel roller ve sorumluluklar: yönetme, edinme, tasarım ve geliştirme, uygulama ve işletme, gözden geçirme ve değerlendirme, kullanım |
| Öğretim (Education) | BT güvenlik uzmanları ve profesyonelleri | Öğretim ve deneyim |

Eğitim ve öğretim basamaklarının her biri B (beginning, başlangıç), I (intermediate, orta) ve A (advanced, ileri) seviyelerine ayrılır; şekildeki oklar basamaklar arasındaki ilerlemeyi gösterir.

### 2.3 Karşılaştırmalı çerçeve

Hoca üç kavramı bir tablo üzerinden karşılaştırır (ekrandan, 00:30:00):

| | Farkındalık (Awareness) | Eğitim (Training) | Öğretim (Education) |
|---|---|---|---|
| Nitelik (Attribute) | "Ne" (What) | "Nasıl" (How) | "Neden" (Why) |
| Düzey (Level) | Bilgi (Information) | Bilgi birikimi (Knowledge) | İçgörü (Insight) |
| Hedef (Objective) | Tanıma (Recognition) | Beceri (Skill) | Anlama (Understanding) |
| Öğretim yöntemi | Medya: videolar, bültenler, posterler vb. | Pratik öğretim: ders, vaka çalışması atölyesi, uygulamalı pratik | Teorik öğretim: tartışma semineri, arka plan okuması |
| Ölçme (Test measure) | Doğru/yanlış, çoktan seçmeli (öğrenmeyi tanımlama) | Problem çözme (öğrenileni uygulama) | Deneme/essay (öğrenileni yorumlama) |
| Etki süresi | Kısa vade | Orta vade | Uzun vade |

Hoca tabloyu bir örnekle açar: e-postanın ne olduğu farkındalıkta, nasıl e-posta gönderileceği eğitimde, neden gönderildiği ve arkasında neler olduğu öğretimde verilir. Farkındalıkta kişi bir şeyin ne olduğunu bilir ve tanımlar; eğitimde nasıl olduğuna dair bilgisi ve becerisi vardır; öğretimde ise konuyu içselleştirdiği için nasıl çalıştığını derinlemesine anlar.

Öğretim yöntemleri de buna göre değişir. Farkındalık için videolar, gazete ve dergiler, posterler ve kamu spotları kullanılır; bunlar medya yoluyla verilen farkındalıktır. Eğitimde pratik ağırlıklıdır: dersler ve vaka çalışmaları. Öğretimde teorik altyapı verilir: işin nasıl olduğunu zaten bilen uzmanların seminerde ya da toplantıda tartıştığı, derinlemesine okuma içeren yapılar.

Ölçme konusunda hoca şunu vurgular: çoktan seçmeli ve doğru-yanlış sorular kişinin bir şeyin nasıl olduğunu bilip bilmediğini ölçmez, yalnız ne olduğunu bilip bilmediğini ölçer. İnsan beyni bazı cevapları doğrudan hatırlamaz, anımsatıcılara (tutamaklara) ihtiyaç duyar; çoktan seçmeli soruda kişi yanlışların arasından doğruyu tanır. Bu yüzden hedef farkındalıksa bu soru türleri uygundur. Hedef eğitimse pratik problemler sorulur; örneğin bir güvenlik sızmasına ya da SQL enjeksiyonuna çözüm üretebilmek için ne olduğunu bilmek yetmez, nasıl olduğunu bilmek gerekir. Öğretimde ise ölçme ödevler, projeler ve sisteme dair çözüm önerileriyle yapılır; kişiden mevcut ve alternatif yöntemleri bilerek özgün bir ürün ortaya koyması beklenir.

Etki süresi açısından farkındalık eğitimi kısa seminerler, videolar ve posterlerle verildiği için kısa vadelidir; eğitim orta vadelidir; öğretim uzun vadelidir. Güvenlik uzmanı problem çözerek, işin nasıl olduğunu öğrenerek, arka plan okumaları yaparak ve pek çok problemle derinlemesine uğraşarak uzun vadede yetişir.

> **Hocanın vurgusu:** Yalnız eğitim (training) almış bir kişiyi çok ileri düzeydeki çekirdek güvenlik görevine koymak akıllıca değildir; o göreve gelecek kişilere uzun vadeli öğretim verilmelidir.

### 2.4 Farkındalık

Slayttaki maddeler (ekrandan, 00:40:00):

- Çalışanın dikkatini kurum içindeki güvenlik sorunlarına çeker ve onu bilgilendirir:
  - güvenliği korumaya dair sorumluluklarının ve eylemlerine getirilen kısıtlamaların farkında olmasını,
  - kullanıcıların güvenliğin kurumun iyiliği için önemini anlamasını,
  - heves uyandırılmasını ve yönetimin desteğinin (management buy-in) sağlanmasını amaçlar.
- Program kurumun ve hedef kitlenin ihtiyaçlarına göre uyarlanmalıdır.
- Güvenlik mesajı çalışanlara farklı yollarla sürekli verilmelidir.
- Tüm çalışanlara bir güvenlik farkındalığı politika belgesi verilmelidir.

Hoca amacı, çalışan o işle doğrudan uğraşmasa bile kurumdaki olası güvenlik sorunlarını (hırsızlık, bilgi ve sırların çalınması, müşteri bilgilerinin çalınması, parayla ilgili konular) bilmesini sağlamak olarak açıklar. Farkındalık çalışana yapması ve yapmaması gerekenleri gösterir, güvenliğin önemini kavratır ve yönetimin tabana yayılmasını sağlar. Çalışan, kurumun güvenlik politikalarında kendisine değer verildiğini ve kendi davranışının şirketi etkilediğini bildiğinde kendini değerli hisseder ve yönetimi paylaşır.

Farkındalık eğitimi fazla ayrıntı içermez ve hedef kitleye göre düzenlenir. Özel güvenlik personeline, temizlik ya da tedarikten sorumlu kişilere, yönetici asistanlarına, insan kaynakları personeline ya da müşteri ilişkileri çalışanlarına verilecek farkındalık eğitimi birbirinden çok farklıdır; her biri kitlenin ve kurumun o kitleden beklentisine göre verilir. Kısa vadeli olduğu için belli aralıklarla, farklı yöntemlerle (e-posta mesajları, duyurular, kısa spotlar) tekrarlanmalıdır. Hoca ayrıca güvenlik farkındalığı politika belgesinin tüm personele verilmesini, mümkünse imza karşılığı alınmasını faydalı bulduğunu söyler. Farkındalık ucuzdur ama etkisi de kısa sürer; bu yüzden farklı yollarla sürekli yenilenmelidir.

### 2.5 Eğitim (Training)

Eğitim, insanlara BT ile ilgili işlerini daha güvenli yapmaları için gereken becerileri öğretmek üzere tasarlanır: insanların ne yapması ve nasıl yapması gerektiği. Hedef kitleye göre odak değişir (ekrandan, 00:45:00):

| Hedef kitle | Odak |
|---|---|
| Genel kullanıcılar | İyi bilgisayar güvenliği pratikleri |
| Programcılar, geliştiriciler, sistem bakımcıları | Geliştiricide bir güvenlik zihniyeti oluşturmak |
| Yönetim seviyesi | Güvenlik riskleri, maliyetler ve faydalar arasında ödünleşim yapmak |
| Üst yönetim (executive) seviyesi | Risk yönetimi hedefleri, ölçme, liderlik |

Hoca geliştirici ve bakımcı grubunu şöyle açıklar: bu kişiler program geliştirirken ya da sistemin bakımını yaparken güvenliği unutmamalıdır; güvenlik akıllarında bir düşünce olarak kalmalıdır. Yönetim seviyesinde güvenlik risklerinin, güvenliğin maliyetinin ve faydalarının bilinmesi gerekir. Hoca eğitimi, hedef kitleye göre biçilmiş (tailor-made) bir farkındalık olarak da niteler.

### 2.6 Öğretim (Education)

Öğretim, işi güvenliği sağlamak olan uzmanların daha derinlemesine bilgi edinmesini sağlar. Kariyer gelişimiyle ilgilidir ve kişinin görevine uyum sağlamasına, orayı iyi yönetebilmesine yardım eder. Hoca, ağ yönetimi alanındaki sertifikalara sahip çalışanların tercih edilmesini örnek vererek bu tür eğitimlerin çalışanın kariyerinin bir parçası olduğunu söyler.

> **Ek bilgi (derste anlatılmadı):** Altyazıda "CCN ya da CCMP" diye geçen sertifikalar büyük olasılıkla Cisco'nun CCNA ve CCNP ağ sertifikalarıdır.

## 3. İstihdam uygulamaları ve politikaları

### 3.1 Genel çerçeve

Slayttaki maddeler (ekrandan, 00:50:00):

- Potansiyel erişimi olan personeli yönetmek bilgi güvenliğinin temel bir parçasıdır.
- Çalışanların ihlale karışma biçimleri:
  - doğru prosedürleri izlemeyerek bir ihlalin gerçekleşmesine farkında olmadan yardım etmek,
  - güvenlik hususlarını unutmak,
  - bir açık oluşturduklarını fark etmemek,
  - kontrolleri ya da prosedürleri bilerek ihlal etmek.

Hoca, BT sistemini kullananlardan söz edildiği için çalışanlarla ilgili politikaların, çalışanın bilerek ya da bilmeyerek bir açığa yol açması, güvenlik hedeflerini unutması ya da sistemi kötüye kullanması durumunda hangi prosedürlerin ve kontrollerin uygulanacağını içermesi gerektiğini söyler.

### 3.2 İşe alım sürecinde güvenlik

Slayttaki maddeler (ekrandan, 00:55:00):

- Amaç: "Çalışanların, yüklenicilerin ve üçüncü taraf kullanıcıların sorumluluklarını anlamasını ve düşünüldükleri rollere uygun olmasını sağlamak; hırsızlık, sahtecilik ya da tesislerin kötüye kullanımı riskini azaltmak."
- Uygun geçmiş araştırması ve tarama gerekir:
  - verilen ayrıntıların doğruluğu araştırılır.
- Çok hassas pozisyonlar için:
  - geçmiş araştırması bir araştırma ajansına yaptırılır,
  - sabıka kaydı ve kredi kontrolü yapılır.

Hoca hiçbir kişinin uygun ve yeterli bir geçmiş araştırması yapılmadan işe alınmaması gerektiğini vurgular. CV'de verilen her ayrıntının doğruluğu tek tek kontrol edilir. BT güvenlik yönetiminin yöneticisi gibi hassas bir pozisyon söz konusuysa kişinin finansal bir sıkıntısı olup olmadığına, kredi kartı borçlarını zamanında ödeyip ödemediğine de bakılır.

Hoca kredi kontrolünün mantığını sigortacılıktan örneklerle açıklar. Yurt dışında yapılan çalışmalarda sigorta şirketlerinin finansal verileri sağlık ve kaza primi hesaplamada kullandığı, borcunu ödemekte zorlanan kişilerde kronik rahatsızlıkların daha sık görüldüğü bulunmuştur. Benzer biçimde kredi kartı borcu olan sürücülere daha yüksek kasko primi biçilmesinin gerekçesi şudur: borcu olan kişinin kafası karışıktır, dalgındır; dalgın olan araç kullanırken kaza yapma riski taşır. Borcunu zamanında ödeyen kişilere ise daha düşük prim uygulanır. Hoca bu tür finansal kayıtların artık işe alımda sabıka kaydının yanında kullanıldığını, bunun hem işveren hem çalışan açısından bilinmesi gerektiğini söyler.

### 3.3 İş sözleşmeleri

Özel sektörde çalışan herkes bir sözleşme imzalar. Hoca iş sözleşmesinde temel olarak şunların yazdığını anlatır:

- Çalışanın ve kurumun birbirine ve bilgi sistemlerine karşı güvenlikle ilgili sorumlulukları.
- Bilgilerin ifşa edilmesiyle ilgili sorumluluklar.
- Kurumun güvenlik politikalarına atıf (güvenlik belgelerinde zaten bu politikalara referans verilir).
- Yukarıdakilere uyulmaması durumunda iki tarafın tabi olacağı yasal yaptırımlar.

Bunların yanında maaş, ayrılma durumunda ödenecek tazminat, karşılıklı fesihte bile aynı sektörde ne kadar süre çalışılamayacağı ve geliştirilen işlerin kime ait olacağı gibi maddeler de yer alabilir. Hocaya göre sözleşme ne kadar ayrıntılı olursa hem çalışan hem işveren için o kadar az sorun çıkar.

Hoca işe alım öncesini şöyle özetler: kişinin sabıka kaydına ve kredi bilgisine bakıldı, CV'sindeki her ayrıntı doğrulandı, sınavlar ve vaka setleriyle değerlendirildi; çok kritik pozisyonlarda üçüncü taraf firmalardan test yaptırıldı.

### 3.4 İstihdam süresince

Slayttaki maddeler (ekrandan, 01:00:00):

- Mevcut çalışanlarla ilgili amaçlar:
  - çalışanların, yüklenicilerin ve üçüncü taraf kullanıcıların bilgi güvenliği tehditlerinin ve kaygılarının, bilgi güvenliğine dair sorumluluklarının ve yükümlülüklerinin farkında olmasını sağlamak,
  - işlerinde kurumun güvenlik politikasını destekleyecek donanımda olmalarını sağlamak,
  - insan hatası riskini azaltmak.
- İstihdam süresince personel güvenliğinin iki temel unsuru:
  - kapsamlı bir güvenlik politikası belgesi,
  - sürekli bir farkındalık ve eğitim programı.
- Güvenlik ilkeleri:
  - en az yetki (least privilege),
  - görevlerin ayrılığı (separation of duties),
  - kilit çalışanlara sınırlı bağımlılık (limited reliance on key employees).

Hoca güvenliğin "yaptım, oldu" denebilecek bir iş olmadığını, her gün yeni risklerin ortaya çıktığını söyler. Kullanıcılar uyanık tutulmalı ve güvenlik politikalarını destekleyecek şekilde donanımlı olmalıdır. İnsan hatası, bilerek ya da bilmeyerek bir açığa yol açma ya da sistemin ele geçirilmesine zemin hazırlama riski taşır. İki temel unsurdan biri eksikse sorun çıkar: kurum kendi politikasını ne kadar sağlam yazarsa yazsın, çalışanını eğitmezse ve belgeyi ayrıntılandırıp çalışanlarına duyurmazsa bu ileride bir risk olarak karşısına çıkar.

Güvenlik ilkelerinin ilki en az yetkidir. Hoca en az yetkinin kişiye yetki vermemek anlamına gelmediğini, ihtiyaç duyulan yetkinin ihtiyaç kadar verilmesi olduğunu vurgular. Bunu "eşeğini sağlam kazığa bağla, hırsızı günaha sokma" atasözüyle anlatır: kişinin yetkiyi kötüye kullanmasını ya da kendi hatası yüzünden başka bir yere ulaşmasını engelleyecek ölçüde yetki verilir. İkinci ilke sorumlulukların dağıtılması, yani görevlerin ayrılığıdır. Üçüncü ilke kilit personele duyulan güvenin sınırlı tutulmasıdır.

### 3.5 Kilit çalışanlara sınırlı bağımlılık

Aradan sonra bir öğrenci bu ilkeyi sorar.

**Soru:** Kilit çalışanlara sınırlı bağımlılık konusunu biraz daha açabilir misiniz? Burada anahtar çalışanlara yeterince güvenmeyecek miyiz?

**Cevap:** Amaç zaten budur: herkese güvenilir ama her zaman bir B planı da olmalıdır, çünkü sonsuz güven olmaz. Bütün yumurtalar tek bir kişiye emanet edilmez. Özel sektörde sık karşılaşılan durum, projenin koordinatörünün her şeyi bilmesi ve o ayrıldığında firmanın "sudan çıkmış balığa dönmesidir". Burada kastedilen en tepedeki kişiye bile sınırlı güvendir. Bunun nedeni yalnız kişinin kötü niyetli olabileceği değildir; kişi bir kaza geçirebilir, hastalanabilir, ölebilir ya da işe gelemez hale gelebilir (İngilizlerin "act of God" dediği durumlar). Güvenlik denince her şeyin işleyecek bir B planı ayakta tutulmalıdır.

## 4. İstihdamın sona ermesi

Slayttaki maddeler (ekrandan, 01:30:00):

- İşten ayrılmada güvenlik amaçları:
  - çalışanların, yüklenicilerin ve üçüncü taraf kullanıcıların kurumdan düzenli biçimde ayrılmasını ya da görev değiştirmesini sağlamak,
  - tüm ekipmanın iadesinin ve tüm erişim haklarının kaldırılmasının tamamlanmasını sağlamak.
- Kritik eylemler:
  - adı tüm yetkili erişim listelerinden çıkarmak,
  - güvenlik görevlilerine eski çalışanın genel erişimine izin verilmediğini bildirmek,
  - kişisel erişim kodlarını kaldırmak, fiziksel kilitleri ve kilit kombinasyonlarını değiştirmek, erişim kartı sistemlerini yeniden programlamak,
  - çalışan kimliği, taşınabilir USB depolama aygıtları, belgeler ve ekipman dahil tüm varlıkları geri almak,
  - ilgili birimlere yazıyla ya da e-postayla bildirmek.

Hoca işten ayrılma sürecini askeri kontrol listelerine benzetir: en küçük ayrıntı bile gözden kaçırılmadan, "şunu yaptım, bunu yaptım" diye aşama aşama yürütülmelidir. Çalışan kendi isteğiyle ayrılsa da kurum tarafından ayrılsa da süreç, çalışanın, işverenin ve üçüncü tarafların (örneğin ayrılan muhasebe çalışanından ödeme bekleyen firmaların) haklarını güvence altına alır ve işin bir kişiden diğerine düzenli devrini sağlar. Erişim hakları kısmen değil bütünüyle kaldırılır.

Uygulamada süreç, kişinin adının yetkili listesinden çıkarılmasıyla başlar. Güvenlik görevlileri eski çalışanın sisteme hangi koşullarda girip giremeyeceğini anında bilmelidir. Kişinin kimlik kartı, güvenlik kodu, odasının, kasasının, çekmecesinin, sorumlu olduğu deponun ve arşivin anahtarları geri alınır; şifreyle açılan kilitler ve kartlar yeniden programlanır. USB diskler, belgeler ve diğer tüm varlıklar bu ayrılmaya göre yeniden düzenlenir ve tüm personele ve ilgili birimlere bildirim yapılır.

> **Hocanın vurgusu:** Bunu yapabilmek için kişinin yetkilerini önceden bilmek gerekir: nerelere ulaşabildiği, hangi erişimlerinin olduğu, hangi anahtarların onda bulunduğu, hangi odalara ve sistemlere girebildiği, hangi bilgisayarları kullanabildiği, hangi e-postalara erişim hakkı olduğu. Bu yüzden fiziksel güvenlikten insan kaynakları güvenliğine ve mantıksal güvenliğe kadar her şeyi içeren güvenlik yönetim belgesi ve ona bağlı belgeler çok önemlidir.

## 5. E-posta ve internet kullanım politikaları

Kurumsal yazışmalar, talimatlar ve cevaplar artık kurumsal e-postayla yürür; ofis çalışanlarının önündeki bilgisayarda kurumun interneti vardır. Bu kaynakların iş amaçlı kullanımı ve hangi koşullarda kişisel kullanıma açık olduğu politikada açıkça yazılmalıdır. Hoca, şirket internetinin, bilgisayarının ve e-postasının kişisel amaçlarla kullanılmasının iş akdinin feshi için makul neden sayıldığı pek çok iş mahkemesi kararı bulunduğunu belirtir.

Bu politikalar kullanıcıyı şu açılardan ilgilendirir: iş zamanında işle ilgisiz etkinliklere ne ölçüde izin verildiği; bilgisayarın ve iletişim kaynaklarının (şirket telefonu, internet paketi, tablet, akıllı telefon) nasıl ve ne amaçla kullanılacağı; bu cihazlara zararlı yazılım bulaşması riskleri ve olası zararları.

Slayttaki önerilen politika başlıkları (ekrandan, 01:40:00):

| | | | |
|---|---|---|---|
| Yalnız iş amaçlı kullanım (Business use only) | Politika kapsamı (Policy scope) | İçerik sahipliği (Content ownership) | Gizlilik (Privacy) |
| Davranış standardı (Standard of conduct) | Makul kişisel kullanım (Reasonable personal use) | Yasa dışı etkinlik yasağı (Unlawful activity prohibited) | Güvenlik politikası (Security policy) |
| Şirket politikası (Company policy) | Şirket hakları (Company rights) | Disiplin işlemi (Disciplinary action) | |

Hoca başlıkları şöyle açar:

- Her belgede ilk olarak verilen kaynakların yalnız iş amacıyla, belli kriterler dahilinde kullanılabileceği yazar.
- E-postanın, internetin ve bilgisayarın içeriği bütünüyle firmaya aittir; o cihazda kişisel dosyalar, fotoğraflar ya da projeler dahil kişiye ait hiçbir şey olamaz. Şirket telefonu verildiyse oradaki uygulamalar, görüşmeler ve mesajlaşmalar da firmaya aittir.
- Gizlilik başlığı firmanın belge ve bilgilerinin gizliliğinin nasıl korunacağını ve kişisel kullanımla ilgili sorumlulukları kapsar.
- Davranış standardı ve yasak etkinlikler: hakaret ya da küfür içeren e-posta atılmaması, istenmeyen ve yasaklı sitelere girilmemesi.
- Güvenlik politikaları: hangi programların nasıl kurulacağı gibi kurallar; ayrıca firmanın kendi politikaları ve hakları.
- Bunlara uyulmaması durumunda çalışanın hangi disiplin işlemlerine maruz kalacağı da belgede yer almalıdır.

## 6. Güvenlik olaylarına müdahale

Hoca bu noktaya kadar yapılanları özetler: kişi işe alındı, çalıştırıldı, işten ayrılma prosedürleri ve e-posta/internet politikaları görüldü. Her şey politikalara uygun yapılsa, herkes imzalatılsa, farkındalık eğitimleri ve kritik noktadaki kişilere teknik eğitimler verilse bile bir güvenlik olayı yaşanabilir: bir sızma, bir saldırı, fiziksel altyapıya karşı hırsızlık ya da vandallık, bilgilerin sızması, belgelerin ifşa olması. Bu olaylara nasıl cevap verileceği de önceden belgelenmelidir.

Slayttaki maddeler (ekrandan, 01:45:00):

- Olaylara müdahale prosedürleri çoğu kurum için temel bir kontroldür:
  - prosedürler bir olayın kurum üzerindeki olası sonuçlarını yansıtmalı ve uygun bir müdahaleye izin vermelidir,
  - prosedürlerin önceden geliştirilmesi paniği önlemeye yardım eder.
- Olay müdahale yeteneğine sahip olmanın faydaları:
  - sistematik olay müdahalesi,
  - kayıp, hırsızlık ve hizmet kesintisini en aza indirmek için daha hızlı kurtarma,
  - olay işleme sırasında edinilen bilgiyi gelecekteki olaylara daha iyi hazırlanmak için kullanma,
  - olaylar sırasında doğabilecek hukuki sorunların doğru yönetilmesi.

Hoca önceden belirlenmiş prosedürlerin değerini şöyle anlatır: olay anında hangi tepkilerin verileceği, önce kimin harekete geçeceği, hangi sunuculara ne yapılacağı ve kimlere haber verileceği belgelenmiş ve ilgili kişilerce biliniyorsa, panikle değil planlı hareket edilir. Sistematik ve erken müdahale en az zararla, en az kayıpla olaya cevap vermeyi ve hızla normale dönmeyi sağlar. Planlı tepkiler belgelendiği için gelecekteki benzer ya da farklı olaylara karşı plan revize edilebilir.

Hoca "olay" kavramını geniş tutar: hırsızlık, yangın, sel, elektrik dalgalanması ya da kesintisi, çok kritik bir personelin işten ayrılması, bir kavga ya da yaralama. Bunların hepsi BT sisteminin mantıksal yapısına, insan kaynağına ve fiziksel altyapısına zarar verip sistemin çalışmasını engelleyebileceği için bir müdahale planı gerekir.

<!-- BELİRSİZ: 01:44-01:59 arasında ders kesintiye uğradı ve kayıtta ders anlatımı yok; hoca kaldığı yerden devam etti. -->

## 7. Bilgisayar güvenliği olay müdahale ekibi (CSIRT)

### 7.1 Ekibin sorumlulukları

Kurum bir Bilgisayar Güvenliği Olay Müdahale Ekibi (Computer Security Incident Response Team, CSIRT) kurmalıdır. Hoca ekibin sorumluluklarını dört madde olarak sayar:

- Olayı hızlıca algılamak. Belki kurum bir açıktan etkilenmiş, verileri çalınmıştır ama henüz fark etmemiştir; belki kurumun e-posta sistemi üzerinden bilgi alınıyor, başkalarına e-posta atılıyor ya da personele sahte e-postalar gönderilip onlar kandırılmaya çalışılıyordur. Bunu tespit etmek ekibin işidir.
- <!-- BELİRSİZ: İkinci sorumluluk altyazıda duyulmuyor (02:02:30-02:02:56). -->
- Olaya yol açan ve istismar edilen zayıflığı gidermek.
- Son olarak, asıl görev olarak bilgisayar sistemini yeniden ayağa kaldırmak.

> **Ek bilgi (derste anlatılmadı):** Ders kitabında CSIRT'in sorumlulukları büyük olasılıkla "olayları hızla algılamak, kayıp ve tahribatı en aza indirmek, istismar edilen zayıflıkları gidermek ve bilgisayar hizmetlerini geri yüklemek" diye sayılır; bu durumda duyulmayan madde kayıp ve tahribatın en aza indirilmesidir.

### 7.2 Güvenlik olayı nedir?

Hoca güvenlik olayını korunmak istenen hizmetler üzerinden tanımlar: klasik gizlilik-bütünlük-erişilebilirlik üçlüsüne önceki derslerde başka hizmetler de eklenmişti. Slayttaki tanım (ekrandan, 02:05:00): "Bir sistemde gizlilik, bütünlük, erişilebilirlik, hesap verebilirlik, özgünlük ve güvenilirlik gibi klasik güvenlik hizmetlerinden birini ya da birkaçını tehdit eden her eylem."

> **Ders sonrası not:** Hoca CIA'ya "iki tane daha eklemiştik" ve "bu beş durum" der; slayttaki tanımda ise altı hizmet sayılır (gizlilik, bütünlük, erişilebilirlik, hesap verebilirlik, özgünlük, güvenilirlik).

Olay türleri (ekrandan, 02:05:00):

- Bir sisteme yetkisiz erişim:
  - görmeye yetkili olunmayan bilgiye erişmek,
  - bilgiyi görmeye yetkili olmayan birine aktarmak,
  - erişim mekanizmalarını atlatmaya çalışmak,
  - başka birinin şifresini ve kullanıcı kimliğini kullanmak.
- Sistemdeki bilginin yetkisiz değiştirilmesi:
  - değerli olabilecek bilgiyi bozmaya çalışmak,
  - bilgiyi yetkisiz olarak değiştirmeye çalışmak,
  - bilgiyi yetkisiz biçimde işlemek.

### 7.3 Terimler

Hoca olay müdahalesinde kullanılan terimleri sıralar:

- **Eser/iz (artifact):** Ekibin sistem üzerinde aradığı izler: Truva atları, solucanlar, saldırganın kullandığı betikler, yetki yükseltmek için kullanılan rootkit'ler.
- **CSIRT:** Güvenlik ihlaline ya da saldırıya karşı hızla önlem alan ve sistemi eski haline getirmekten sorumlu ekip.
- **Etki alanı (constituency):** CSIRT'in yetki alanı; hangi kullanıcılardan ve kurumun hangi kısımlarından sorumlu olduğu.
- **Olay (incident):** Yukarıda tanımlanan tehdit.
- **Triyaj (triage):** Gelen bilgilerin alınması, sınıflandırılması ve işlenmesi sürecinin ayrıntılandırılması.
- **Zayıflık (vulnerability):** Bilinen anlamıyla açık.

## 8. Olayların algılanması, triyaj ve müdahale

### 8.1 Olayların algılanması

Slayttaki maddeler (ekrandan, 02:10:00):

- Olaylar kullanıcılar ya da yönetim personeli tarafından algılanabilir:
  - personel, sistem arızalarını ya da anormal davranışları bildirmeye teşvik edilmelidir.
- Otomatik araçlar:
  - sistem bütünlüğü doğrulama araçları,
  - kayıt (log) analiz araçları,
  - ağ ve konak tabanlı saldırı tespit sistemleri (IDS),
  - saldırı önleme sistemleri.

Hoca örnekler verir: kullanıcıya kendisinin atmadığı bir e-posta atılmış gibi görünebilir ya da tanıdık birinden geliyormuş gibi görünen bir e-posta gelebilir. Sistem odasının normalden fazla ısınması ya da bir sunucunun ağ bağlantı ışığının aşırı iletişim varmış gibi yanıp sönmesi gibi olağandışı durumları fark eden personel, bunu amirine bildirmeye cesaretlendirilmelidir. Personel cesaretlendirilmezse olayın hızla algılanmasının önü kesilir; oysa hocaya göre saldırıların büyük çoğunluğu kullanıcılar tarafından hızla fark edilebilir.

Otomatik araçlar sistemin bütünlüğünü doğrular ve sistemi gerçek zamanlı izler. Bazıları kullanıcıların, sistemin ya da ağın normal davranışını yapay zeka, makine öğrenmesi ve derin öğrenme ile çıkarır, sapmalara göre amirleri uyarır, hatta otomatik cevap verir. IDS, IPS ya da ikisini birleştiren IDPS (intrusion detection and prevention systems) sistemleri ile sistem gerçek zamanlı analiz edilip olaylar anında tespit edilebilir.

### 8.2 Triyaj

Triyajın amacı, olay işlenirken hizmetle ilgili ve etkilenen her noktaya dair elde edilen bilgilerin sınıflandırılmasını ve belgelenmesini sağlamaktır. Bu, hizmetlerin tek elden yönetilmesi, kontrol edilmesi ve bilgilerin tek elden toplanmasıyla olur. Triyaj sırasında olayı doğru kategorize edebilmek için yeni bilgi istenebilir. Olay sistemin pek çok noktasını ilgilendiriyorsa zayıflıkla ilgili bilgilerin paylaşılması, giderilmesi için gerekli eğitimlerin verilmesi ve nasıl düzeltileceği ile etkisinin nasıl azaltılacağının bildirilmesi de triyajın kapsamındadır. Triyajda elde edilen bilgiler sonraki süreçlerin revize edilmesinde de kullanılır.

### 8.3 Olaylara müdahale adımları

Olaylara müdahale için belgelenmiş prosedürler olmalıdır. Slayttaki prosedür adımları (ekrandan, 02:15:00):

```text
1. Nedenin nasıl belirleneceğini ayrıntılandırmak
      |
      v
2. Olaydan kurtulmak için yapılacak eylemi tanımlamak
      |
      v
3. Tipik olay kategorilerini ve her birine müdahale yaklaşımını belirlemek
      |
      v
4. Kritik kararları verecek yönetici personeli ve onlara nasıl ulaşılacağını belirlemek
      |
      v
5. Güvenlik ihlallerinin hangi durumlarda polis ya da ilgili CERT gibi
   üçüncü taraflara bildirileceğini belirlemek
```

Hoca adımları şöyle açar. Önce olayın nedeni ayrıntılı biçimde belirlenir: bu olaya ne sebep oldu, nasıl oluştu. Sonra olaydan kurtulmak ve eski hale dönmek için yapılan eylemler ayrıntılı olarak yazılır. Üçüncü adımda kurumun bütün olaylar için genel bir çerçeve planı olduğu hatırlanır: gelen olayın mevcut kategorilerden hangisine girdiği belirlenir ve gerekiyorsa o kategoriye karşı alınacak tepkiler revize edilir. Dördüncü adımda kritik kararları verecek yöneticiler bilgilendirilir ve onlara nasıl ulaşılacağı tanımlanır. Yöneticilerin bilgilendirilmesinin nedeni, olayın üçüncü tarafları ya da hukuki süreçleri ilgilendirebilmesidir; örneğin müşteri bilgileri çalındıysa ilgili üçüncü taraflara yönelik yasal adımlar atılmalıdır. Hoca müdahalenin aşamalarını bu şekilde beş başlıkta toplar.

### 8.4 Olay işleme yaşam döngüsü

Hoca olaya müdahalenin döngüsel bir süreç olduğunu vurgular. Akış şöyledir:

```text
Bilgi kaynakları: kullanıcı bildirimleri, çağrı merkezi, üçüncü taraflar,
                  saldırı tespit sistemleri, e-posta
        |
        v
     Triyaj  --> Zayıflık (vulnerability) raporu  (planın revizyonu için)
        |    --> Bilgi talebi (ör. e-posta sistemi yöneticisinden)
        |
        v
  Olay raporu (incident report)
        |
        v
  Olay işleme döngüsü:
     Analiz (ne oldu, nasıl oldu?)
       -> İlgili kişilere/birimlere erişim (iletişim bilgisi)
       -> Bilgi ve müdahalenin koordinasyonu
       -> Teknik destek (ekip içinden ya da dışarıdan uzman)
       -> (gerekirse başa dön)
        |
        v
     Çözüm
```

Triyaj ekibi tüm bilgileri toplar. Bu bilgiye göre bir zayıflık raporu hazırlayabilir; bu rapor planın revize edilmesinde işe yarar. Eksik bilgi varsa üçüncü taraf birimlerden bilgi isteyebilir; örneğin yardım masasından ve çağrı merkezinden e-postayla ilgili sorunlar geldiyse e-posta sisteminin yöneticisinden bilgi talep eder. Bilgiler bir olaya işaret ediyorsa triyaj olayı raporlar ve olay işleme başlar: önce olay analiz edilir, sonra gerekli kişilere ulaşılır, bilgi ve müdahale koordine edilir, ardından teknik destek gelir. Teknik destek ekip içinde verilemiyorsa ekibin ulaşabileceği dış uzmanlardan yardım alınır. Bu süreç çözüme ulaşana kadar döngü halinde sürer.

<!-- BELİRSİZ: Döngü şekli karelerde yakalanmadı; akış hocanın 02:17-02:19 arasındaki anlatımından kuruldu. -->

## 9. Olayların belgelenmesi ve bilgi akışı

### 9.1 Olayların belgelenmesi

Hocaya göre en kritik nokta olayın belgelenmesidir. Slayttaki maddeler (ekrandan, 02:20:00):

- Belgeleme, olaya müdahalenin hemen ardından yapılmalıdır:
  - olayın hangi zayıflıktan kaynaklandığı belirlenir,
  - gelecekte olayı önlemek için bunun nasıl giderilebileceği yazılır,
  - olayın ve verilen müdahalenin ayrıntıları kaydedilir,
  - kurumun sistemlerine ve risk profillerine etkisi değerlendirilir.

Hoca belgelemenin "sıcağı sıcağına" yapılması gerektiğini vurgular: hangi zayıflığın nasıl oluştuğu, ne olduğu ve neye yol açtığı açıkça yazılmalıdır. Benzer saldırılara gelecekte cevap vermek ya da onları önlemek için yapılması gerekenler hemen ayrıntılandırılmalıdır. Olayın etkileri, hangi birimlerin ve dosyaların etkilendiği ve hangi tepkilerin verildiği de yazılır; hukuki bir süreç başlarsa kimin hangi eylemi yaptığı belgelenmiş olur. Olayın kurum varlıklarına karşı oluşturduğu risk profili güncellenir; gerekli karşı önlemler (countermeasure) ya da riski transfer etmek gibi çözümler de hemen ardından belgelenir.

### 9.2 Olay işleme hizmetine giden ve ondan gelen bilgi akışı

Dersin son slaytında, bir kurumun güvenlik hizmetleri ile olay işleme (incident handling) hizmeti arasındaki bilgi akışı örnekleri verilir (ekrandan, 02:25:00):

| Hizmet | Olay işlemeye giden bilgi | Olay işlemeden gelen bilgi |
|---|---|---|
| Duyurular (Announcements) | Mevcut saldırı senaryosu uyarısı | İstatistik ya da durum raporu; dikkate alınacak ya da araştırılacak yeni saldırı profilleri |
| Zayıflık işleme (Vulnerability Handling) | Belirli zayıflıkların istismarına karşı nasıl korunulacağı | Yeni zayıflıkların olası varlığı |
| Zararlı yazılım işleme (Malware Handling) | Belirli zararlı yazılımın kullanımının nasıl tanınacağı; zararlı yazılımın etkisi/tehdidi | Olaylarda zararlı yazılım tespitine dair istatistikler; yeni zararlı yazılım örneği |
| Eğitim/Öğretim (Education/Training) | Yok | Pratik örnekler ve motivasyon bilgisi |
| Saldırı tespit hizmetleri (Intrusion Detection Services) | Yeni olay raporu | Kontrol edilecek yeni saldırı profili |
| Güvenlik denetimi ya da değerlendirmesi (Security Audit or Assessments) | Sızma testi başlangıç ve bitiş takviminin bildirimi | Yaygın saldırı senaryoları |
| Güvenlik danışmanlığı (Security Consulting) | Yaygın tuzaklar ve tehditlerin büyüklüğü hakkında bilgi | Pratik örnekler/deneyimler |
| Risk analizi (Risk Analysis) | Yaygın tuzaklar ve tehditlerin büyüklüğü hakkında bilgi | Kayıp istatistikleri ya da senaryoları |
| Teknoloji takibi (Technology Watch) | Olası gelecekteki saldırı senaryolarına karşı uyarı; yeni araç dağıtımına dair uyarı | İstatistik ya da durum raporu; dikkate alınacak ya da araştırılacak yeni saldırı profilleri |
| Güvenlik araçları geliştirme (Development of Security Tools) | Etki alanının kullanımına yeni araçların sunulması | Ürün ihtiyacı; mevcut uygulamalara dair görüş |

Hoca tabloyu birkaç satırla açıklar. Bir olay olduğunda duyurular hizmetinden olay işlemeye mevcut saldırı senaryolarına dair uyarı gelir; olay sonunda ise istatistikler ve raporlar çıktı olarak döner. Eğitim/öğretim hizmetinden olay işlemeye bir bilgi akışı yoktur, ama olaya müdahale edildikten sonra buradaki pratik örnekler eğitimde ve öğretimde kullanılabilir. Saldırı tespit hizmetlerinden yeni olay raporu gelir ve buna göre kurallar ve saldırı profilleri güncellenebilir. Risk analizinde de temel saldırı senaryoları olay sonuçlarına göre güncellenebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:20:07): Güvenlik farkındalığı, eğitimi ve öğretimi programlarının bir kuruma faydaları nelerdir?

> **Cevap (derste verilen):** Hoca dört temel fayda olduğunu söyler. Birincisi ve en önemlisi çalışan davranışını iyileştirmek, ikincisi çalışanların hesap verebilirliğini artırmak (eğitim verilmeden çalışan sorumlu tutulamaz), üçüncüsü kurumun çalışan davranışından doğan sorumluluğunu azaltmaktır. <!-- BELİRSİZ: Dördüncü fayda altyazıda duyulmuyor. -->

**Soru 2** (derste sözlü, 01:26:31): Kilit çalışanlara sınırlı bağımlılık ilkesi, anahtar çalışanlara güvenilmeyeceği anlamına mı gelir?

> **Cevap (derste verilen):** Hayır. Herkese güvenilir ama sonsuz güven olmaz; her zaman işleyecek bir B planı tutulur ve bütün bilgi ve yetki tek bir kişiye bağlanmaz. Neden yalnız kötü niyet değil; kişi kaza geçirebilir, hastalanabilir, ayrılabilir. Kilit kişinin ayrılmasıyla projesi çöken firmalar buna örnektir.

**Soru 3** (derste sözlü, 02:17:01): Olaya müdahale neden döngüsel bir süreçtir?

> **Cevap (derste verilen):** Triyaj ekibi farklı kaynaklardan gelen bilgileri toplar; bilgiler bir olaya işaret ediyorsa olay işleme başlar ve analiz, ilgili kişilere ulaşma, bilgi ve müdahalenin koordinasyonu ve teknik destek adımları çözüme ulaşana kadar tekrar eder. Ayrıca olaydan elde edilen bilgiler ve zayıflık raporları genel müdahale planının revize edilmesinde kullanılır; böylece süreç kendini besler.

**Soru 4** (ekrandan, 00:30:00): Farkındalık, eğitim ve öğretim; nitelik, öğretim yöntemi, ölçme biçimi ve etki süresi açısından nasıl karşılaştırılır?

> **Cevap (slayttan):** Farkındalık "ne" sorusuna cevap verir, medya (video, bülten, poster) ile verilir, doğru-yanlış ve çoktan seçmeli sorularla ölçülür, etkisi kısa vadelidir. Eğitim "nasıl" sorusuna cevap verir, ders, vaka çalışması ve uygulamalı pratikle verilir, problem çözmeyle ölçülür, etkisi orta vadelidir. Öğretim "neden" sorusuna cevap verir, tartışma semineri ve arka plan okumasıyla verilir, deneme (essay) ile ölçülür, etkisi uzun vadelidir.

## Dersin Toparlaması

Bu derste güvenliğin yönetimsel yönü insan kaynakları açısından ele alındı. Önce insanların farkında olmadan ya da bilerek açık yaratabileceği gerçeğinden hareketle farkındalık, eğitim ve öğretim ayrımı yapıldı: farkındalık tüm çalışanlara "ne" olduğunu kısa vadeli ve ucuz yollarla anlatır, eğitim rollere göre "nasıl" yapılacağını öğretir, öğretim ise güvenlik uzmanlarına "neden"i kavratan uzun vadeli bir süreçtir. Ardından bir çalışanın kurumdaki yaşam döngüsü izlendi: işe alımda geçmiş araştırması ve sözleşme, istihdam süresince kapsamlı politika belgesi ve sürekli eğitim ile en az yetki, görevlerin ayrılığı ve kilit çalışanlara sınırlı bağımlılık ilkeleri, ayrılışta ise kontrol listesi titizliğiyle erişim haklarının kaldırılması ve varlıkların geri alınması. E-posta ve internet kullanım politikalarının içermesi gereken başlıklar da bu çerçevede görüldü.

Dersin ikinci bölümünde, her şey doğru yapılsa bile yaşanabilecek güvenlik olaylarına karşı önceden hazırlanmış müdahale prosedürleri ve bunları yürüten CSIRT anlatıldı. Olayın tanımı, olay türleri, algılama yolları (personel bildirimi ve otomatik araçlar), triyaj, beş adımlı müdahale prosedürü, döngüsel olay işleme süreci ve olayın hemen ardından yapılması gereken belgeleme işlendi. Hoca, insan kaynakları güvenliğinin bu dersle tamamlandığını ve bir sonraki derste yönetimsel bölümün bir sonraki konusuna geçileceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
