# Ders 4 Genişletilmiş Notu: Android Geliştirme Ortamı, MVC/MVVM Tasarım Desenleri ve Uygulama Bileşenleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. JIT ve AOT Derlemenin Tekrarı
- 2. Android ile Geliştirme Yapılabilecek Cihazlar
- 3. Native Geliştirme için Gereken Yazılım ve Donanım
- 4. Fizibilite ve Arayüz Geliştirme
- 5. Tasarım Desenleri: MVC
- 6. MVVM ve MVC ile Karşılaştırma
- 7. Android Uygulamasının Temelleri: Diller, APK ve App Bundle
- 8. Uygulama Bileşenleri
- 9. Intent
- 10. AndroidManifest.xml, XML ve JSON
- 11. Uygulama Kaynakları
- 12. Device Configuration Changes
- 13. İzinler ve Runtime İstekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. JIT ve AOT Derlemenin Tekrarı

Ders, ilk üç haftadaki genel terminolojinin bittiğini ve artık Android programlamaya daha yakından bakılacağını söyleyerek başladı. Geçen hafta Android işletim sisteminin katmanlı mimarisi konuşulmuştu: en altta Linux çekirdeği ve sürücüler, üstünde donanım soyutlama katmanı (HAL), onun üstünde native C/C++ kütüphaneleri ve Android Runtime, en üstte Java API Framework ve sistem uygulamaları (ekrandan, 00:20:00). Hoca bu derste ağırlıklı olarak Java API Framework katmanındaki yöneticileri (Activity, Location, Package, Notification, Telephony, Window yöneticileri, Content Provider, View System) kullanacaklarını, alt katmanlara yalnız zaman zaman değineceklerini hatırlattı.

Ardından geçen dersin son konusu olan just-in-time (JIT) ve ahead-of-time (AOT) derleme soruldu.

**Soru:** JIT ve AOT nedir, artıları ve eksileri nelerdir? **Cevap (bir öğrenci):** JIT'te uygulama kullanılmadan hemen önce, yani başlatıldığı anda derlenir; kullanıcı bu derlemeyi bekler, sonra uygulama çalışır. AOT'ta uygulama kurulduğu anda bir kez derlenir, sonraki açılışlarda tekrar derlemeye gerek kalmaz. AOT'un artısı zamandır: her açılışta derleme yapılmadığı için ciddi zaman kazanılır. Eksisi ise platformda bir değişiklik olduğunda önceden derlenmiş sürümle uyumsuzluk çıkabilmesi ve bunun hataya yol açabilmesidir. Başka öğrenciler de derlenmiş kodun diskte yer kaplamasını eksi olarak ekledi.

Hoca, AOT'un JIT'e göre önemli bir performans kazancı getirdiğini, ama Google'ın Android için ikisinin birleşimini kullanmaya karar verdiğini anlattı. Dalvik sanal makinesinin yerine artık Android Runtime (ART) kullanılıyor. Java ya da Kotlin ile geliştirilen kod bir sanal işlemci üzerinde çalışır ve oradan makine kodu üretilerek dönüşüm sağlanır.

> **Ek bilgi (derste anlatılmadı):** ART, Android 5.0 ile Dalvik'in yerini almış ve ilk sürümlerde yalnız AOT kullanmıştır. Android 7.0 ile birlikte büyük olasılıkla karma bir yaklaşıma geçilmiştir: uygulama önce JIT ile çalışır, sık kullanılan kod parçaları profillenir ve cihaz boştayken AOT ile derlenir.

## 2. Android ile Geliştirme Yapılabilecek Cihazlar

**Soru:** Android Studio'yu kurduğunuzda kaç farklı türde cihaz için geliştirme seçeneği geliyor? **Cevap (öğrenciler):** akıllı saat, tablet ve telefonlar, Android Auto, Android Things ve televizyonlar.

Hoca bunları tahtaya şöyle yazdı (ekrandan, 00:30:00):

- Telefon ve tabletler (Phone and Tablets)
- Akıllı saatler (Smart watches)
- Akıllı TV (Smart TV)
- Araçlar (Auto)
- Android Things

Android Things, Android çalıştırabilen IoT cihazlarını ifade eder. Bu seçenekler hem arayüz açısından farklı öneriler sunar hem de arka planda kullanılan kütüphaneler açısından farklılık gösterir. Bu yüzden Android Studio kurulduktan sonra bir proje açarken hangi ortam için geliştirme yapılacağına karar vermek kritik bir adımdır.

## 3. Native Geliştirme için Gereken Yazılım ve Donanım

Hoca, bir Android uygulaması geliştirmek için hangi donanım ve yazılımlara ihtiyaç olduğunu sordu. Bir öğrenci yazılım olarak Android Studio'yu, donanım olarak PC ya da macOS bir bilgisayarı söyledi. Başka bir öğrenci SDK'ları ekledi. Hoca, Android Studio'nun tümleşik geliştirme ortamı (IDE) olarak gerektiğini ama tek başına yetmediğini belirtti ve listeyi tamamladı (ekrandan, 00:35:00):

| Yazılım | Donanım ve test ortamı |
|---|---|
| JDK (Java Development Kit) | PC, masaüstü ya da dizüstü bilgisayar |
| JRE (Java Runtime Environment) | macOS, Linux ya da Windows |
| Android SDK | Emülatör ve/veya Android işletim sistemli akıllı telefonlar ve diğer cihazlar |
| Android NDK (isteğe bağlı) | |
| Android Studio IDE | |

- **JDK ve JRE:** native geliştirme yapılıyorsa gereklidir.
- **NDK:** zorunlu değildir; alt seviye bir geliştirme yapılmak isteniyorsa kurulur.
- **Android Studio:** native geliştirme için olmazsa olmaz seçeneklerden biridir. IntelliJ IDEA altyapısı üzerine kurulmuştur ve hocanın hatırladığına göre 2013'ten beri kullanılmaktadır.
- **Test ortamı:** testleri ve kontrolleri yapmak için emülatör ya da Android işletim sistemli bir telefon veya başka bir cihaz gerekir.

Hoca burada önemli bir ayrıma dikkat çekti: Android uygulaması yalnız Android Studio ile değil, cross-platform araçlarla da geliştirilebilir. Bu yüzden "Android uygulaması geliştirmek" ile "native Android uygulaması geliştirmek" aynı kavram değildir.

Kurulumun yapılacağı donanımın da gereksinimleri vardır. Android Studio her donanımda çalışmayabilir; Linux, macOS ve Windows için ayrı gereksinimler bulunur. Hoca bunları kabaca en az 4 GB RAM (bazı işletim sistemlerinde tavsiye edilen 8 GB) ve yaklaşık 4 GB disk alanı olarak verdi. Bu gereksinimler karşılanmadan sorunsuz kodlama yapmak zordur.

### 3.1 Bu Derste Native Geliştirme ve Java

**Soru:** Bu ders kapsamında uygulama geliştirirken cross-platform araçları kullanabilir miyiz? **Cevap:** Hayır. Cross-platform geliştirme derste zaman zaman konuşulacak, ama kod geliştirmede beklenti native geliştirmedir. Dersin amaçlarından biri native geliştirmeye yakından bakmaktır; cross-platform deneyimi olanlar da bu deneyimi derste kullanmamalıdır.

**Soru:** Java mı, Kotlin mi kullanılacak? **Cevap:** Ders boyunca Java kullanılacak. Amaç Java'yı ya da Kotlin'i öğretmek değil, uygulama tasarlarken Android'in özelliklerini kullanmak için aracı bir dil kullanmaktır. Kotlin görece daha yeni bir dil olduğu ve öğrencilerin Java temeli olduğu için Java ile ilerlemek iki taraf için de daha kolaydır.

## 4. Fizibilite ve Arayüz Geliştirme

### 4.1 Fizibilite Çalışması

Hoca bu gereksinimleri neden anlattığını, ara ve bitirme projelerinde öğrencileri en çok fizibilite konusunda uyardıklarını söyleyerek açıkladı. Önce geliştirilecek uygulamanın native mi, cross-platform mu yoksa mobil web mi olacağı belirlenir; geliştirme ortamı ve uygulamanın çalışacağı ortam buna göre önem kazanır. Ardından şu sorular sorulmalıdır:

- Uygulama ne tür telefonlarda çalışacak?
- En düşük API seviyesi ne olarak belirlendi?
- O API seviyesindeki telefonların donanımı uygulamanın performans ihtiyacını karşılayabilecek mi?

Donanım ile yazılımın birbirinin gereksinimlerini ne kadar karşıladığına ayrıntılı bakılmazsa, çok iyi bir uygulama yalnız belli bir telefon gamında çalışıp diğerlerinde çalışmayabilir. Bu bilgi kullanıcıya verilmezse geliştiricinin itibarı kötü etkilenir: hocanın benzetmesiyle 100 kişi mutlu olurken 1000 kişi mutsuz olabilir.

Hoca, girişimcilikle ilgilenenler için doğru planlamanın da çok önemli olduğunu ekledi. Bir fikri hayata geçirmek için gereken ekipmanın (personel, donanım, yazılım) maliyeti hesaplanmalı; geri dönüşü görmek için pazardaki potansiyel müşteriler ve yıllık satış öngörülmelidir. Bu ekonomik boyut, teknik bilgi kadar şirketin devamlılığı açısından önemlidir. Arayüz geliştirme için bazı firmaların macOS bilgisayar talep etmesi de geliştirme ortamının bağlayıcı olabileceğine bir örnektir.

### 4.2 Arayüz ve Kod Tarafı

Mobil uygulamalarda kod geliştirmenin iki ana tarafı vardır: bir yanda arayüzdeki widget'lar ve UI bileşenleri, diğer yanda toplanan verinin işlenmesini ve saklanmasını sağlayan Java kodları.

Arayüz önce çeşitli mockup araçlarıyla tasarlanabilir. Android Studio içindeki Layout Editor ile butonlar, metin alanları ve spinner'lar sürüklenip yerleştirilebilir; her şeyi tek tek XML ile yazmak zorunlu değildir. Hoca ödev ve projelerde, derste gösterilen bileşenlerin ötesinde uygulamanın gerektirdiği farklı bileşenlerin araştırılıp kullanılmasını istedi. Örneğin bir doğum günü ya da rezervasyon tarihi kullanıcıdan alınacaksa bunun için picker'lar ve spinner'lar vardır; hangisinin daha iyi olacağı üzerine düşünmek gerekir.

> **Hocanın vurgusu:** Layout Editor'de konumlandırılan UI bileşenlerinin telefona ve emülatöre yansıması aynı olmayabilir. Görünümün uyumlu olması için XML koduna müdahale edebilmek, onu belli oranda anlamak ve sözdizimi hakkında fikir sahibi olmak gerekir. Ezberden çok neyin ne olduğunun farkında olmak önemlidir.

## 5. Tasarım Desenleri: MVC

### 5.1 Tasarım Deseni Nedir?

Hoca mobil uygulama geliştirirken kullanılan tasarım desenlerini sordu.

**Soru:** Design pattern nedir, neden vardır, mobilde hangileri kullanılır? **Cevap (bir öğrenci):** Uygulamaların daha derli toplu, teste daha açık ve daha rahat geliştirilebilecek şekilde yazılması için izlenen yollardır; örnek olarak MVVM verilebilir.

Hoca tanımı genişletti: Tasarım desenleri yalnız mobil uygulamalar için değil, herhangi bir uygulamanın belli kurallara ve standartlara uygun geliştirilmesi, test edilebilirliğinin ve okunabilirliğinin artırılması için kullanılan kurallar bütünüdür. Bu desenler sayesinde bakım (maintenance) sırasında yapılacak değişiklikler olabildiğince rahat ve kolay yapılır. Veri, ön yüz ve bu veriyi işleyen mekanizma birbirinden ayrıldığında ön yüzde yapılan bir değişiklik bütün kodun yeniden ele alınmasını gerektirmez, arka plandaki bir değişiklik için de ön yüze müdahale edilmez. Böylece kod daha hızlı geliştirilir, eksiklikler ve hatalar daha çabuk çözülür ve her şey çalışmaya devam ederken ("on the fly") küçük müdahalelerle güncelleme yapılabilir.

Mobil uygulamalarda temelde iki tasarım deseni kullanılır (ekrandan, 00:45:00):

- **MVC:** Model-View-Controller
- **MVVM:** Model-View-ViewModel

### 5.2 MVC Deseni

Daha eski ve yaygın olan MVC, yukarıda sayılan yetenekleri kabaca sağlar. Hoca deseni tahtada adım adım çizdi (ekrandan, 00:45:00):

1. Kullanıcı bir View ile etkileşir (User interacts with a view).
2. View, Controller'ı uyarır (View alerts controller); bütün aksiyonlar Controller'a aktarılır.
3. Controller'da gerçekleşen değişiklikler Model tarafına yansıtılır.

<!-- BELİRSİZ: MVC diyagramının sonraki adımları ve okları karelerde görünmüyor; altyazıda bu bölüm büyük ölçüde bozuk. -->

**Soru:** Business ve presentation logic açısından bakarsak Model, View ve Controller neyi temsil eder? **Cevap (bir öğrenci, tahmin olarak):** Controller, View'daki bir butona tıklandığında verilecek tepkinin hangi modele dönüşeceğini, yani sayfanın nasıl şekilleneceğini kontrol eder; sayfalar arası geçişi ya da bir bölümün büyümesini de yönetebilir.

Hoca rolleri şöyle netleştirdi:

- **Model:** verinin saklandığı, verinin yönetiminden sorumlu kısımdır. Bir veri saklamak istendiğinde arka planda bir sınıf yazılır, ondan bir nesne oluşturulur ve veri o sınıfta tutulur. Bütün bu sınıflar ve nesneler Model'e karşılık gelir.
- **View:** presentation logic'tir; sahip olunan verinin kullanıcıya gösterildiği kısımdır.
- **Controller:** business logic'tir; ön yüz ile arkadaki veri arasında yapılması gereken işlemlerden sorumludur.

Bu ayrımın nedeni, arka planda yapılacak bir değişikliğin ön planı, ön plandaki bir değişikliğin de arka planı ilgilendirmemesidir. Yapılar ayrık olduğunda ve aralarında doğru ilişkiler kurulduğunda değişiklik yapmak çok daha kolaydır. MVC standart ve çok kabul gören bir desendir, ama bazı dezavantajları vardır; MVVM bu yüzden ortaya çıkmıştır.

## 6. MVVM ve MVC ile Karşılaştırma

### 6.1 MVVM Deseni

Aradan sonra hoca MVVM'in yapısını çizdi (ekrandan, 01:05:00):

```text
+--------+                    +-----------+  ------->  +--------+
|  View  | <-- Data Binding -->| ViewModel |            | Model  |
+--------+                    +-----------+  <- - - -  +--------+

 Presentation ve Presentation Logic           Business Logic ve Data
```

Burada Controller'ın yerini ViewModel almıştır ve daha iç içe geçmiş bir yapı vardır. Ön tarafta sunulan veri ile bu veri sunulurken yapılan işlemler (presentation ve presentation logic) birbirine yaklaştırılmıştır.

**Soru:** MVVM, MVC'ye göre nerede fark yaratıyor; neden giderek daha çok tercih ediliyor? **Cevap (bir öğrenci):** Veri ViewModel üzerinden ileri ve geri yönde Controller'a göre daha hızlı hareket ettiği için olabilir. Hoca bunu doğruladı: Bu yüzden MVVM, single page application'larda ve verinin çok sık gidip geldiği, değiştiği uygulamalarda daha başarılı ve daha performanslı bir yapı sağlar. Ayrıca MVVM'de birim testleri daha kontrollü ve uygun biçimde yapılır; MVC'de birim testleri için daha çok çaba harcamak gerekir. Birim testleri bir uygulamada yapılması gereken ilk test adımlarıdır; bunları hızlandırmak uygulamanın markete ve gerçek hayata daha çabuk ulaşmasını sağlar.

> **Hocanın vurgusu:** Bu, MVC'nin kötü olduğu anlamına gelmez. Tasarım deseni kullanmak, özellikle kodun yeniden kullanılabilirliği (code re-usability) açısından çok önemlidir. Hangi desen seçilirse seçilsin verinin işlendiği kısım ile sunulduğu kısmı birbirinden ayırmak çok kritiktir.

### 6.2 Farklar

Hoca iki desenin farklarını tahtaya yazdı (ekrandan, 01:10:00):

| | MVC | MVVM |
|---|---|---|
| Giriş noktası | Controller uygulamanın giriş noktasıdır | View uygulamanın giriş noktasıdır |
| Bire-çok ilişki | Controller ile View arasında | View ile ViewModel arasında |
| Referans | View'un Controller'a referansı yoktur | View'un ViewModel'e referansları vardır |

Hoca, giriş noktasındaki bu farkın iki desen arasındaki hız farkını belirleyen nüans olduğunu söyledi.

**Soru:** Son yazılan özelliğin (View'un ViewModel'e referansı olması) MVVM'e getirdiği dezavantaj nedir? **Cevap (bir öğrenci, tahmin olarak):** Verinin ViewModel'de çok daha düzenli ve tam istenen yapıda tutulması gerekir; MVC'de Model'deki veri View'a geçtikten sonra doğrudan görüntülenmeyebilirken burada ViewModel'de hazır olmalıdır, bu da işi zorlaştırır. Hoca bunu kabul edip kendi diliyle ifade etti: View ile ViewModel arasındaki ilişki sıkılaştırılıp bağlantı sayısı artırıldığında bir karmaşıklık doğar. MVVM yapısı doğru kurulmazsa ya da uygulama çok karmaşıksa yönetilebilirlikte sıkıntı oluşur.

> **Hocanın vurgusu:** MVVM, MVC'den sonra üretildi diye daha iyi değildir. MVC'nin uygun olduğu uygulamalar ve MVVM'in uygun olduğu uygulamalar vardır. Verinin çok sık değiştiği uygulamalar ve single page application'lar MVVM ile, diğer uygulamalar MVC ile oluşturulur.

### 6.3 Dezavantajlar ve Avantajlar

Hoca son olarak iki desenin zorluklarını ve MVVM'in avantajlarını yazdı (ekrandan, 01:15:00):

| MVC | MVVM |
|---|---|
| Bu modeli okumak, değiştirmek, birim testine tabi tutmak ve yeniden kullanmak zordur | Karmaşık data binding'ler olduğunda hata ayıklama (debugging) süreci karmaşıklaşır |
| MVC'nin Model bileşeni kullanıcıdan ayrı test edilebilir | Ayrı birim testi kolaydır ve kod olay güdümlüdür (event-driven) |

MVVM'in avantajları:

- Bakımı ve testi kolaydır (easy to maintain and test).
- Bileşenleri yeniden kullanmak kolaydır (easy to reuse components).

Hoca özetle MVC'nin birçok artısı olsa da değişiklik ve birim testi açısından MVVM'e göre geride kaldığını; ancak katmanlar arasındaki karmaşık ilişki büyüdükçe MVVM'in de yetersiz kalabildiğini söyledi.

### 6.4 Soru-Cevaplar

**Soru:** Bu iki desen bir tür state management yöntemi mi? Web ve cross-platform geliştirmede benzer şeyler state management başlığı altında anlatılıyordu. **Cevap:** Bu desenler yalnız akıllı telefon uygulamalarına ait değil, genel uygulama geliştirme desenleridir. Amaç data logic'i, business logic'i ve presentation logic'i birbirinden ayırmaktır. Zamanla test case'lerin artması ve kullanıcı etkileşiminin yoğunlaşmasıyla eski desenlerin bazı yetersizlikleri ortaya çıktı. MVC'de bir döngü vardır; MVVM'de ise döngü yerine doğrudan tek bir hat üzerinde iletişim vardır. Döngü işi yavaşlatır. ViewModel ile presentation'ın, yani presentation ile business logic'in birbirine yaklaşmasıyla, verinin sık işlendiği ve ön yüzde sık değiştiği framework'lerde bu yapılar daha çok tercih edilmeye başlandı. İş hayatında bir takımın parçası olunduğunda, ön yüz ve arka plan farklı kişilerce yürütüldüğü için bu desenlerin faydası çok daha yakından görülür.

> **Ders sonrası not:** Hoca bu tür framework'lere örnek olarak Django'yu verdi. Django büyük olasılıkla kendi belgelerinde MVVM değil, MVC'ye yakın bir "Model-Template-View" (MTV) deseni olarak tanımlanır.

**Soru:** MVP'den bahsetmedik; tasarım desenleri arasındaki yeri nedir? **Cevap:** Mobil tarafta öne çıkan iki desen MVC ve MVVM olduğu için MVP'ye özellikle girilmedi. MVC ve MVVM şu an bilinmesi gereken en temel iki desendir; MVP ders kapsamı dışında bırakıldı.

## 7. Android Uygulamasının Temelleri: Diller, APK ve App Bundle

### 7.1 Uygulama Girişi

Bu bölümden sonra hoca slaytlara geçti. İlk uygulamayı geliştirmek için bilinmesi gereken temel bilgiler bu hafta başlıyordu. Slayta göre (ekrandan, 01:35:00):

- Uygulamalar birden fazla giriş noktası sunar: bileşenler (Activity, BroadcastReceiver, Service, ...) ve uygulama ikonu, farklı bir activity, bildirim, farklı bir uygulama gibi giriş yolları.
- Uygulamalar farklı cihazlara uyum sağlar: farklı ekran boyutları için farklı layout'lar.

Bir uygulama içinde genellikle birden fazla activity bulunur. Activity'ler arasında haberleşme olduğu gibi uygulamalar arasında da haberleşme yeteneği vardır.

### 7.2 Sandbox

Her uygulama kendi sandbox'ında, ayrı bir süreç olarak ve diğerlerinden izole biçimde çalışır. Geliştirici bu bağlantıyı kurmadıkça A uygulamasının B uygulamasıyla yetki (privilege) anlamında ortak bir noktası olmaz. Hoca bunu her uygulamanın tamamen ayrı sanal makinelerde çalışması gibi düşünmeyi önerdi. Bu sayede zararlı bir uygulamanın başka bir uygulamayı etkileme ihtimali en aza indirilir.

### 7.3 Cihaz Çeşitliliği

iOS ile Android karşılaştırılırken en büyük sıkıntının cihaz gamı olduğu söylenmişti: hem donanım farklılıkları hem de üreticilerin uyguladığı politikalar yüzünden Android bu cihazlara uyum için ek çaba harcar. Bunların en önemlisi, farklı ekran boyutlarına sahip cihazlar için üretilen layout'ların uyumlu olması ve X cihazındaki görüntünün Y cihazında da aynı hissi vermesidir. Geliştiriciden büyük ekran, küçük ekran ve farklı çözünürlükler için ayrı medya dosyaları sağlaması ve belirli donanımlar için çözümler üretmesi beklenir.

### 7.4 Diller ve Kaynak Dosyaları

Slayta göre Android uygulamalarında kullanılan diller Kotlin, Java ve C++'tır; kod ve kaynak dosyaları APK'ya derlenir. APK bir arşiv dosyasıdır (Android Package); tek bir APK dosyası bir Android uygulamasının bütün içeriğini taşır ve Android cihazlar uygulamayı bu dosyayla kurar (ekrandan, 01:40:00).

> **Ders sonrası not:** Hoca Kotlin, Java ve C++'ın SDK ile doğrudan kullanılabildiğini, NDK kurulursa C ile de geliştirme yapılabildiğini söyledi. C ve C++ kodu büyük olasılıkla her iki durumda da NDK araçlarıyla derlenir; SDK tek başına C++ derlemez.

En önemli ayrım, bir yanda programlama dilleriyle yazılmış kodların, diğer yanda kaynak dosyalarının bulunmasıdır.

**Soru:** Kaynak dosyalarına (resource file) örnek verebilir misiniz? **Cevap (öğrenciler):** XML dosyaları; drawable dosyaları ve görseller. Hoca ekledi: Layout için kullanılan bütün XML'ler, dil çevirilerinin (örneğin İngilizce ve Fransızca karşılıkların) tutulduğu strings.xml, multimedya dosyaları, ikonlar, renkler (color XML) kaynak dosyasıdır. Programlama dili dışındaki, arayüze ve medyaya yönelik bütün dosyalar kaynak dosyası sayılır. Kod ve kaynak dosyaları APK altında bir arşiv dosyasında birleştirilir.

### 7.5 Android App Bundle

**Soru:** APK'nın yeni sürümünün adı neydi? **Cevap (bir öğrenci):** App Bundle.

**Soru:** APK'ya göre artısı nedir, neden yeni bir format üretildi? **Cevap (öğrenciler):** Bir öğrenci dosya boyutunun daha küçük olabildiğini, belki sıkıştırmayla ilgili olduğunu söyledi; hoca sıkıştırmada da ilerleme olsa da asıl sebebin bu olmadığını belirtti. Başka bir öğrenci, cihazlara yönelik farklı şeylerin farklı dosyalarda yazılabildiğini, APK'da bunların hepsinin tek dosyada birleştiğini, App Bundle'da ise parçalar halinde dağıtıldığını söyledi; hoca bunun doğru olduğunu belirtti.

Hocanın açıklaması şöyleydi: Cihaz çeşitliliği için oluşturulan farklı dosyalar, APK'da telefonun özelliklerine bakılmadan bütün seçenekleriyle birlikte yüklendiği için çok daha şişkin bir APK oluşuyordu. Google şöyle bir çözüm üretti: uygulama yüklenecek cihazın özelliklerine bakılır ve yalnız ona uygun görseller, layout'lar ya da yüklenmesi gereken dosyalar o cihaza aktarılır. Geliştirici bütün cihazları gözeterek bir tasarım yapar ve bir dosya havuzu oluşturur. Marketten uygulamayı indiren kişinin cihazının marka ve modeli Google tarafında analiz edilir ve havuzdan yalnız o cihazda çalışması gereken dosyalar (daha çok layout ve kaynak dosyaları; yüksek ya da düşük çözünürlüklü tasarımlar gibi) gönderilir. Böylece boyuttan ciddi tasarruf sağlanır ve kullanıcı memnuniyeti yükselir. APK da App Bundle da hem kod hem kaynak dosyalarını içerir.

### 7.6 APK'nın İçindeki Dosyalar ve R.java

**Soru:** APK'nın içinde hangi dosyalar yer alır? **Cevap:** Hoca şunları saydı:

- **AndroidManifest.xml:** uygulamanın ayarlarının, izinlerinin, en düşük hangi sürümde çalışacağının ve activity'lerin birbiriyle ilişkisinin tanımlandığı XML dosyasıdır; olmazsa olmazdır.
- **Layout dosyaları.**
- **strings.xml:** dil dönüşümlerinde yardımcı olan dosyalar.
- **R.java.**

**Soru:** R.java nedir? **Cevap:** Bir öğrenci sohbetten açıklama yazdı; hoca da şöyle açıkladı: Her kaynak dosyasına ve kaynak içindeki her bileşene bir ID verilir. Java ya da Kotlin kodu ile XML dosyaları ve medya dosyaları gibi kaynaklar, bu ID'lerin tutulduğu tek bir dosya üzerinden birbirine bağlanır. Bu dosya Android Studio tarafından otomatik üretilir.

> **Hocanın vurgusu:** R.java üzerinde değişiklik yapılmamalıdır; açılıp elle değiştirilirse bütün yapıyı bozma ihtimali vardır. Ama böyle bir dosyanın varlığını bilmek çok önemlidir.

> **Ek bilgi (derste anlatılmadı):** R.java derleme sırasında üretilen bir Java kaynak dosyasıdır. APK'ya kaynak kod olarak değil, büyük olasılıkla diğer sınıflarla birlikte derlenmiş halde (classes.dex içinde) girer; kaynakların ID tablosu ise resources.arsc dosyasında tutulur.

## 8. Uygulama Bileşenleri

Slayta göre uygulama bileşenleri bir Android uygulamasının temel yapı taşlarıdır (ekrandan, 01:50:00). Temel yapı taşları Activities, Services, Broadcast Receivers ve Content Providers'tır; bunlara AndroidManifest dosyası ve uygulama kaynakları (App Resources) eşlik eder. Hoca, bu dört bileşenin her uygulamada bulunmak zorunda olmadığını, ama temel olarak bunların kullanıldığını; Intent gibi başka bileşenlerin de bulunduğunu belirtti.

### 8.1 Activity

**Soru:** Activity nedir? **Cevap:** Hoca bir öğrencinin yarım kalan cevabından sonra şöyle tanımladı: Android'de her görünür ekran, her kullanıcı arayüzü bir activity olarak adlandırılır. Gmail gibi bir e-posta istemcisi düşünüldüğünde giriş yapılan ekran bir activity'dir, girişten sonra menülerin bulunduğu ekran bir activity'dir, e-postaların listelendiği ekran bir activity'dir, e-posta yazılan ekran da bir activity'dir. Görsel arayüzü olan her iş ekranı activity olarak tasarlanır ve bu activity'ler arasında veri aktarılarak kullanıcı için bir uygulama kurulur. Activity'ler kullanıcıyla doğrudan etkileşimi olan ve görsel bir layout'a sahip olmak zorunda olan yapılardır.

**Soru:** E-posta adresi ve şifrenin alındığı sayfa tek bir activity mi, yoksa doldurulan her alan ayrı bir activity mi? **Cevap:** O sayfa tek bir activity'dir; sayfadaki bütün aksiyonlar o activity içinde gerçekleşir. Ancak bir activity'yi alt parçalara bölen yapılar vardır; bunlara fragment denir. Hoca activity ile fragment ilişkisini süreç (process) ile iş parçacığı (thread) arasındaki ilişkiye benzetti.

Daha sonra slayttaki tanım üzerinden activity'ye döndü: Activity, kullanıcıyla etkileşime geçilen giriş noktasıdır ve tek bir ekran olarak tasarlanır.

**Soru:** Başka uygulamalardan activity örnekleri verebilir misiniz? **Cevap (öğrenciler ve hoca):**

- Bankacılık uygulamasında hesap detayının görüldüğü sayfa, EFT sayfası ve havale sayfası ayrı activity'lerdir; hepsi kullanıcıyla etkileşim içerir.
- Bir yemek siparişi uygulamasında mekanların listelendiği ekran bir activity'dir.
- Bir havalimanı uygulamasında gelen ve giden uçakların, saatlerin, inip kalkmadıklarının gösterildiği ekranların her biri activity'dir.
- Bir öğrenci, Android Studio'nun proje açarken harita activity'si, reklam activity'si gibi seçenekler sunduğunu hatırlattı.

Hoca bu son noktayı açtı: Android Studio açıldığında varsayılan olarak ne tür bir activity oluşturulmak istendiğini sorar: blank activity, empty activity, harita ve reklam activity'leri gibi 7-10 kadar hazır şablon vardır. Bunlar eskiden 2-3 taneydi, her yıl sayısı arttı.

> **Hocanın vurgusu:** Bu ders boyunca en çok uğraşılacak bileşen activity'dir. Bir activity ekranının hem layout'uyla ilgilenmek, hem kullanıcıdan alınan bilgiyi işleyip yeniden gösteren bir yapı kurmak, hem de bu veriyi arka planda saklayacak sınıfları, yani Model tarafını tasarlamak gerekecek.

Activity'ler için ekran ve layout tasarımı önem kazanır. Relative layout, linear layout, table layout, grid view gibi ekranı farklı biçimlerde kullanmayı sağlayan layout'lar ve edit text, button, image button gibi UI bileşenleri vardır. Derste Android 8.0 hedeflenerek geliştirme yapılacağı söylendi. O tarihte bilinen son kararlı sürüm 11, test aşamasındaki sürüm 12'ydi.

### 8.2 Service

Service, arka planda çalışan, daha çok uzun vadeli ve bir ön yüz gerektirmeyen işlerin yapıldığı yapıdır. Slayttaki tanıma göre (ekrandan, 02:00:00):

- Arka planda uzun süren işlemleri yapmak ya da uzak süreçler için iş görmek üzere çalışan bir bileşendir.
- Kullanıcı arayüzü sağlamaz.
- Sistem, kullanıcıyı daha doğrudan ilgilendiren işler için RAM'e ihtiyaç duyarsa service'i sonlandırabilir (ve daha sonra yeniden başlatabilir).

Örnekler: Arka planda bir dosya indirmek için bir ön yüz gerekmez; indirmeyi yapan bir service yeterlidir. Müzik dinlerken şarkı geçişlerini kontrol eden panel dışında müziğin çalmasını sağlayan bir arka plan service'i yaratılır.

Her arka plan işi service ile yazılmaz. Service özellikle uzun süren işler içindir; kısa süren işler için Android'in sunduğu başka yardımcı bileşenler vardır. Zamanla arka plan işleri kategorilere ayrıldı: eskiden ağırlıkla service çalıştırılırken artık WorkManager, JobScheduler gibi yeni bileşenler var. Ama tamamen arka planda çalışacak, arayüzü olmayan ve uzun süre çalışacak bir yapı söz konusuysa service kullanılır.

Service'in en büyük dezavantajı, kaynak ihtiyacı doğduğunda ilk ortadan kaldırılabilecek yapılardan biri olmasıdır. Örneğin RAM yetmediğinde Android, ön yüzü olmadığı için kullanıcının kritik bir işini doğrudan yapmadığı varsayılan arka plan service'lerini ilk feda edilecek yapılar arasında görür.

### 8.3 Broadcast Receiver

**Soru:** Broadcast Receiver nedir? **Cevap (bir öğrenci):** Android işletim sistemiyle uygulamalar arasındaki iletişimle ilgilenir. Hoca bunun yanlış olmadığını, ek olarak uygulamaların kendi aralarındaki iletişimi de belli oranda kontrol eden ve izleyen bir yapı olduğunu söyledi.

Örneğin şarj belli bir seviyenin altına düştüğünde, telefon şarja takıldığında ya da çıkarıldığında, Wi-Fi'a bağlanıldığında, uçak moduna geçildiğinde işletim sistemi bu durum değişikliğini yayınlar (broadcast). Bu bilgiyi takip eden ve ona ihtiyaç duyan uygulamalar, o durum için bir aksiyon kodladılarsa o anda aksiyonu çalıştırır. Diyelim ki bir veri aktarımı yalnız Wi-Fi'a bağlanınca yapılsın isteniyor; geliştiricinin bunu sürekli takip etme şansı yoktur. Uygulamaya bu kod yazılır; işletim sistemi "Wi-Fi'a bağlandım" yayınını ürettiği anda uygulama arka planda veriyi aktarmaya başlar.

**Soru:** Bu bir tür event listener mı? **Cevap:** Bir nevi öyle denebilir. Hoca bu yüzden PC'lerdeki kesme (interrupt) örneğini verdi: klavyeden bir tuşa basıldığında işletim sistemi bunu bir kesme olarak alır ve dış cihazdaki bilgiyi içeri aktarır. Birebir aynısı olmasa da broadcast receiver bu mantığı izler.

Dersin son bölümünde hoca bu bileşene tekrar döndü: Broadcast receiver, sistem seviyesinde ya da uygulamalar arasında bilgi paylaşımını yönetmek için ortaya atılmış bir bileşendir. Sistem ya da bir uygulama, intent'ler aracılığıyla bir bilgiyi bir havuza bırakır; o bilgiyi takip etmek için kayıt olan (register) uygulamalar bundan anında haberdar olur. Böylece hem sistemle uygulamalar arasında hem de uygulamaların kendi arasında bir haberleşme mekanizması kurulur ve gelişen olaylardan ya da telefonun durum değişikliklerinden haberdar olunur.

### 8.4 Content Provider

**Soru:** Content Provider nedir? **Cevap (bir öğrenci):** "Content" içerik anlamına geldiği için akla veri ve veri yönetimi geliyor. Hoca bunu doğruladı: Content provider'lar uygulamalar arasındaki verilerin aktarımını ve paylaşımını yöneten yapılardır. Diğer bütün bileşenler arasında veri intent ile aktarılırken, uygulamalar arasındaki veri paylaşımında content provider'lardan yararlanılır. Örneğin rehber bilgilerinin paylaşımı content provider'lar üzerinden olur; blok blok verilerin paylaşılması için kullanılır.

Slayttaki tanıma göre (ekrandan, 02:15:00):

- Bir content provider, uygulamanın dosya sisteminde, SQLite veritabanında, web'de ya da erişebildiği başka bir kalıcı depolama yerinde saklanabilen ortak bir uygulama verisi kümesini yönetir.
- Uygun izinlere sahip her uygulama content provider'ı sorgulayabilir.

Böylece galerideki resimler, telefon rehberi ve mesajlar, gerekli izinler verilmek şartıyla diğer uygulamalarla paylaşılır; tasarlanan uygulama bu verilere content provider aracılığıyla ulaşır.

## 9. Intent

Hoca intent'in Türkçe karşılığının "niyet" olduğunu, ama asıl kullanışlılığının taşıdığı mesajdan kaynaklandığını söyledi. Slayta göre (ekrandan, 02:20:00):

- Dört bileşen türünden üçü (activity, service, broadcast receiver) intent adı verilen asenkron bir mesajla etkinleştirilir.
- Bir intent yapılacak aksiyonu (örneğin bir şeyi görüntülemek ya da göndermek) tanımlar ve üzerinde işlem yapılacak verinin URI'sini, başlatılan bileşenin bilmesi gereken başka bilgilerle birlikte belirtebilir.

Intent başta activity'ler arasında olmak üzere service'ler ve broadcast receiver'lar tarafından da üretilebilir ve bunlar arasında mesaj taşır. Hocanın örnekleri:

- Giriş sayfasından sonra kullanıcının yetkilerine ait modüllerin görüntülenmesi bu sayede sağlanır.
- En yakın eczaneleri listelemek için il ve ilçe seçilir; bir sonraki sayfada o il ve ilçeye uygun eczaneler gelir.
- Bir aşı randevusu uygulamasında aile hekimi seçilir; ardından o hekime ait randevu takvimi gelir.

Bu seçimlerin hepsi bir sonraki sayfada getirilecek bilgiyi belirler ve bu bilgilerin bir sayfadan diğerine aktarılması gerekir; bunu intent yapar.

Intent yalnız bilginin ne olacağını taşımaz; intent'in çeşitleri vardır ve onunla alınacak aksiyona da müdahale edilebilir. Örneğin bir URL görüntülenmek isteniyorsa bunun bir web tarayıcısında açılması gerekir, ama telefondaki yüzlerce uygulamanın çoğu URL açamaz. Benzer şekilde bir JPEG dosyası her uygulamada açılamaz. Bu yüzden intent'e hem hangi biçimdeki bir dosyaya ne yapılmak istendiği hem de bununla ilgili ayrıntı bilgisi yüklenir.

- **Explicit intent:** gidilmesi istenen activity'nin adresi doğrudan verilir.
- **Implicit intent:** bir iş yapılmak istendiği beyan edilir; bu işi kimin yapabileceğine işletim sistemi karar verir. Örneğin bir URL'e tıklandığında Chrome, Safari, Opera gibi seçenekler çıkar; bir e-posta gönderilmek istendiğinde telefonun kendi istemcisi ya da indirilen Gmail, Hotmail gibi istemcilerin listesi çıkar. Intent'in içeriği, istenen işi hangi uygulamaların yapabileceğini de döndürür.

## 10. AndroidManifest.xml, XML ve JSON

### 10.1 Manifest

Hoca manifestin en kritik dosyalardan biri olduğunu söyledi: Manifest yoksa teknik olarak uygulama da yoktur, çünkü bütün ayar bilgileri burada saklanır. Bileşenlere ait bütün tanımlamalar burada ve belli bir hiyerarşide yapılır. Kurulum sırasında alınması gereken statik izinler burada istenir; bazı izinler ise kod içinde dinamik olarak istenmelidir. Uygulamanın çalışacağı en düşük API seviyesinden hedeflediği API seviyesine kadar birçok tanım burada yapılır.

Bir telefonda belli bir donanım parçası ya da sensör yoksa veya kamerası yeterli çözünürlükte değilse, manifestteki bir tanımla uygulamanın o telefonda olumsuz bir deneyim yaşatması önlenir; donanımı yetersiz telefonun sahibi markette uygulamayı görmeyebilir.

Slayttaki örnekler (ekrandan, 02:25:00):

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest ... >
    <application android:icon="@drawable/app_icon.png" ... >
        <activity android:name="com.example.project.ExampleActivity"
                  android:label="@string/example_label" ... >
        </activity>
        ...
    </application>
</manifest>
```

```xml
<manifest ... >
    ...
    <application ... >
        <activity android:name="com.example.project.ComposeEmailActivity">
            <intent-filter>
                <action android:name="android.intent.action.SEND" />
                <data android:type="*/*" />
                <category android:name="android.intent.category.DEFAULT" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

```xml
<manifest ... >
    <uses-feature android:name="android.hardware.camera.any"
                  android:required="true" />
    <uses-sdk android:minSdkVersion="7" android:targetSdkVersion="19" />
    ...
</manifest>
```

Manifest bir XML dosyası olduğu için en dışta `manifest`, içeri doğru `application` ve `activity` etiketleri yer alır. Tek bir application vardır, birden fazla activity olabilir. Kameranın olup olmaması `uses-feature` etiketiyle kontrol edilir. Activity'nin hangi işleri yapabileceği `intent-filter` ile söylenir: Uygulama bir resmi görüntüleyebiliyorsa ya da bir e-posta istemcisi olarak gönderim yapabiliyorsa bu, `intent-filter` içinde `action` altında beyan edilir. Yukarıdaki ikinci örnekte e-posta yazma activity'si `SEND` aksiyonunu üstlenebildiğini bildirir.

### 10.2 XML Nedir?

**Soru (bir öğrenci):** XML biçimini ilk kez burada görüyorum, açıklayabilir misiniz? **Cevap:** XML, extensible markup language demektir. Bir bilgiyi belli kurallar dahilinde iki bilgisayar arasında, iki insanın anlaştığı bir dil gibi aktarabilmek için ortaya çıkarılmış bir biçimdir. A bilgisayarından B bilgisayarına, belirlenen kurallara göre bir sözdizimi kurularak veri gönderilebilir. Örneğin bir API bir noktadan veri paylaşıyorsa, o API'nin biçimine uygun gelen veri (belediyenin trafik ya da hız verileri gibi) alınıp işlenir ve kendi veri kaynağına eklenebilir.

**Soru:** XML'e rakip olarak gelen yeni biçim nedir? **Cevap (bir öğrenci):** JSON. Öğrenci JSON'u kullandığını ama XML'e göre artısının sebebini bilmediğini söyledi. Hoca açıkladı: XML'den sonra ortaya atılan JSON veri paylaşımını oldukça hızlandırdı. Aynı tipteki verinin dizi biçiminde taşınmasını kolaylaştırır, daha az yer kaplar ve daha basit bir sözdizimine sahiptir. Ama bu JSON'un XML'den kesinlikle üstün olduğunu göstermez; ikisi de kendi koyduğunuz kurallarla belirli yapılar oluşturmanızı sağlar. Android'de manifestin ve layout'ların XML ile oluşturulmasının nedeni, yapıyı kurallar çerçevesinde ifade edebilmenin işi kolaylaştırmasıdır.

**Soru:** YAML diye bir biçim de görmüştüm. **Cevap:** Hoca YAML'ı bilmediğini söyledi. Bir öğrenci, YAML'ın yapılandırma (config) dosyalarında kullanıldığını ve sözdiziminin JSON'a çok benzediğini aktardı. Hoca bunun da büyük olasılıkla verinin temsil edilmesi için kullanılan bir biçim olduğunu söyledi.

Layout tarafında da XML'deki grid layout, linear layout gibi tanımlara karşılık gelen tasarımlar vardır; bu bilgiler iç içe yerleştirildiğinde ekranda hangi UI bileşeninin nerede görüneceği ifade edilmiş olur.

## 11. Uygulama Kaynakları

Slayta göre kaynaklar, kodun kullandığı ek dosyalar ve statik içeriktir: bitmap'ler, layout tanımları, arayüz metinleri, animasyon talimatları ve daha fazlası (ekrandan, 02:30:00). Hoca bunları şöyle sıraladı: resimler, ham (raw) biçimdeki müzik dosyaları, arayüz için kullanılan XML dosyaları, etiketlerin adlandırıldığı string tanımları (C'deki `#define` gibi düşünülebilir) ve animasyonlara ait ek dosyalar.

Android Studio açıldığında projenin ağaç hiyerarşisi görülür:

- `src/` altında Java ya da Kotlin ile yazılan kodlar bulunur.
- `res/` altında uygulamaya yerleştirilen resimler, videolar ve activity'lere ait layout dosyaları bulunur.
- Farklı çözünürlükler için eklenen görseller `mipmap` altındadır.
- Biraz CSS'i andıran tasarım tanımları, örneğin `colors.xml`, `values` altında XML olarak yer alır.
- `gen/` olarak adlandırılan, üretilen dosyaların bulunduğu klasör R.java'yı taşır.

`strings.xml`'deki bir tanım, `#define` mantığında olduğu gibi, `hello` adıyla tanımlanmış değişkenin kullanıldığı her yere "Hello" ifadesini koyar. Böylece metni birden fazla yerde değiştirmek yerine strings.xml'de tek yerde değiştirmek bütün uygulamaya otomatik yansır. Renkler için de aynı şey geçerlidir: `red` adıyla tanımlanan rengin istenen bir kırmızı tonu olması sağlanabilir.

Slayttaki widget örneklerinde edit text, button ve image view vardır. Her widget'ın height, width, renk gibi özellikleri (attribute) tanımlanabilir. Metin için `@` işaretiyle strings.xml'deki bir değişkene başvurulur; `android:hint` ile alana ne yazılacağına dair bir ipucu gösterilir. Buton adı da doğrudan yazılmak yerine strings.xml'e başvurularak verilir; image view ise `drawable` altına konan görsellere başvurur. Karede görünen parçalar şöyledir (ekrandan, 02:35:00):

```xml
android:layout_width="fill_parent"
android:layout_height="wrap_content"
android:text="@string/submit" />
```

```xml
android:layout_height="wrap_content"
android:layout_width="wrap_content"
android:src="@drawable/myimage" />
```

<!-- BELİRSİZ: Bu XML örneklerinin üst kısmı (widget etiketleri ve strings.xml içeriği) karelerde tam görünmüyor; yalnız görünen satırlar aktarıldı. -->

Bazı XML kullanımlarında etiket açılıp daha sonra ayrıca kapatılır. Widget'larda ise çoğunlukla etiket açıldığı yerde, sonuna `/>` konularak kapatılır. Bunların hepsi Layout Editor ile de yapılabilir, ama hangi özelliklerin bulunduğunu ve neyin değiştirilebileceğini belli oranda bilmek faydalıdır.

## 12. Device Configuration Changes

Slayta göre bazı cihaz yapılandırmaları çalışma anında değişebilir: ekran yönü, klavyenin kullanılabilirliği ve kullanıcının çoklu pencere modunu açması gibi (ekrandan, 02:35:00). Hoca bunlara işletim sisteminde dilin değiştirilmesini (Türkçe'den İngilizce'ye, İngilizce'den İspanyolca'ya geçmek) de ekledi.

**Soru:** Cihaz yapılandırması değiştiğinde ne olur? **Cevap (öğrenciler):** Bir öğrenci, farklı diller strings.xml'de tanımlanırsa dil değişince metinlerin otomatik değişeceğini söyledi. Başka bir öğrenci, ekran döndürüldüğünde farklı layout'lar tanımlanabileceğini; ekran küçükken bir tabloya yazının sığmayabileceğini, üç satırlık bir halinin de tanımlanması gerektiğini ekledi. Hoca, kullanıma göre farklı layout tanımlamanın daha iyi bir görünüm sağladığını, ama tek bir layout ile de idare edilebildiğini ve bunun kullanıcı deneyimi açısından çok önemli olduğunu söyledi.

> **Hocanın vurgusu:** Asıl vurgulanmak istenen nokta şudur: Cihaz yapılandırmasında bir değişiklik olduğunda activity kaybedilir. Ekran dikeyden yataya ya da yataydan dikeye çevrildiği anda o activity'deki bilgiler (örneğin edit text'e yazılanlar ya da bir oyunun skoru) kaybolur. Bunu önlemek için durum bilgilerini saklayan `onSaveInstanceState()` metodu çağrılır. Böylece yapılandırma değişikliğinden sonra bilgi kaybı yaşanmaz.

## 13. İzinler ve Runtime İstekleri

İzinler manifestte tanımlansa da artık iznin türüne bağlı olarak bazı izinlerin kod çalışırken dinamik olarak alınması gerekir; bu istekler kod içinde yapılır. Temelde iki kategori vardır:

- **Normal izinler:** manifest seviyesinde alınır.
- **Dangerous izinler:** çalışma anında (runtime) alınır.

> **Ders sonrası not:** Hoca normal izinlerin "derleme (compilation) sırasında, yükleme gerçekleşirken" alındığını söyledi; doğrusu bu izinlerin uygulama kurulurken verilmesidir, derleme ile ilgisi yoktur.

Slayta göre (ekrandan, 02:40:00):

- Cihaz Android 6.0 (API level 23) ya da üstünü çalıştırıyorsa ve uygulamanın `targetSdkVersion` değeri 23 ya da üstüyse, kullanıcıya kurulum sırasında hiçbir uygulama izni bildirilmez.
- Uygulama dangerous izinleri çalışma anında kullanıcıdan istemelidir.

Slayttaki telefon görsellerinde bir not uygulamasının rehbere erişmek için izin istediği iletişim kutusu (DENY ve ALLOW düğmeleri) ve ikinci örnekte ek olarak "Never ask again" onay kutusu görülür. Hoca, "bir daha sorma" seçilmediği sürece runtime isteklerinin uygulama her açıldığında "kişi bilgilerinize erişilecek" sorusunu çıkardığını, "never ask again" seçilirse kullanıcının bunu bilerek atlamış olacağını anlattı.

**Soru:** "Bir daha sorma" seçeneğini Android mi sağlıyor, yoksa biz mi seçiyoruz? **Cevap:** Hoca önce bunu genelde geliştiricinin kendisinin uyguladığını ve ekran tasarımının geliştiriciye bağlı olarak değişebildiğini, Android'in varsayılan bir seçenek sunduğunu ama özelleştirmenin geliştiriciye ait olduğunu söyledi.

Bir öğrenci şu bilgiyi ekledi: Aynı izin isteği birkaç kez gönderilip kullanıcı reddederse, isteğin spam olmasını önlemek için "never ask again" çıkmaya başlar; kullanıcı bunu seçip yeniden reddederse uygulama artık izin isteyemez ve kullanıcıyı sistem ayarlarına yönlendirmesi gerekir. Hoca bunun farklı bir durum olduğunu ve doğru olduğunu kabul etti; kaçıncı redden sonra bunun çıktığını kesin bilmediğini, iOS tarafını da bilmediğini belirtti. Sonuçta izinler artık kurulumda bir kez alınmıyor; dangerous izinlerin çoğu kritik olduğu için uygulama her çalıştığında sorulur. Kullanıcı izin vererek bir daha sorulmamasını seçerse, sanki kurulumda bir kez izin vermiş gibi uygulama çalışmaya devam eder.

> **Ek bilgi (derste anlatılmadı):** "Never ask again" seçeneği büyük olasılıkla Android'in kendi izin iletişim kutusunun bir parçasıdır ve geliştirici bu kutunun görünümünü değiştiremez. Android 11 ile birlikte kullanıcı aynı izni iki kez reddederse sistem büyük olasılıkla bunu "bir daha sorma" olarak kabul eder; bu da öğrencinin aktardığı davranışla uyumludur.

### 13.1 Ders Sonu Sorusu

**Soru:** Üreticilerin eklediği özel Android ROM'lar nerede geliştiriliyor; Android Studio'da mı? **Cevap:** Hoca bu konuda kesin bilgisi olmadığını, yanlış bir şey söylemek istemediğini belirtti. Android Studio'nun uygulama geliştirmeye yönelik olduğunu, ROM düzeyindeki geliştirmelerin arayüzden çok performans odaklı olduğunu düşündüğü için bunun tamamen SDK üzerinden yapıldığını sanmadığını ve üreticilerin ek bir platform kullandığını tahmin ettiğini söyledi. Soru bir sonraki derse bırakıldı.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi. Aşağıdaki sorular hocanın derste sözlü sorduğu sorulardır; cevaplar dersteki tartışmadan alınmıştır.

1. (derste sözlü, 00:18:06) JIT ve AOT derleme nedir, artıları ve eksileri nelerdir?

   > **Cevap:** JIT'te uygulama her başlatıldığında derlenir, kullanıcı bekler. AOT'ta kurulumda bir kez derlenir; açılış hızlanır ama platform değişince uyumsuzluk çıkabilir ve derlenmiş kod diskte yer kaplar. Android, ART ile ikisinin birleşimini kullanır.

2. (derste sözlü, 00:20:33) Android Studio ile hangi türde cihazlar için geliştirme yapılabilir?

   > **Cevap:** Telefon ve tablet, akıllı saat, akıllı TV, Android Auto (araçlar) ve Android Things (IoT cihazları).

3. (derste sözlü, 00:22:14) Android için uygulama geliştirirken hangi donanım ve yazılımlara ihtiyaç vardır?

   > **Cevap:** JDK, JRE, Android SDK, isteğe bağlı olarak NDK, Android Studio IDE; test için emülatör ve/veya Android'li cihaz; macOS, Linux ya da Windows çalışan bir PC.

4. (derste sözlü, 00:40:08) Tasarım deseni nedir, neden vardır, mobil uygulamalarda hangileri kullanılır? MVC ve MVVM'in açılımları nedir?

   > **Cevap:** Uygulamanın standartlara uygun, test edilebilir, okunabilir ve bakımı kolay geliştirilmesi için kurallar bütünüdür. Mobilde öne çıkanlar MVC (Model-View-Controller) ve MVVM (Model-View-ViewModel) desenleridir.

5. (derste sözlü, 00:45:56) MVC'de Model, View ve Controller neyi temsil eder?

   > **Cevap:** Model verinin saklandığı ve yönetildiği kısım, View verinin kullanıcıya gösterildiği presentation logic, Controller ise ön yüz ile veri arasındaki işlemlerden sorumlu business logic'tir.

6. (derste sözlü, 01:04:27) MVVM neden giderek daha çok tercih ediliyor; MVC'ye göre nerede fark yaratıyor?

   > **Cevap:** Veri ViewModel üzerinden iki yönde daha hızlı akar; bu yüzden verinin sık değiştiği uygulamalarda ve single page application'larda daha performanslıdır. Birim testleri de MVVM'de daha kolaydır.

7. (derste sözlü, 01:09:42) MVVM'de View'un ViewModel'e referansı olmasının getirdiği dezavantaj nedir?

   > **Cevap:** View ile ViewModel arasındaki ilişki sıkılaşır ve bağlantı sayısı artar. Yapı doğru kurulmazsa ya da uygulama çok karmaşıksa yönetilebilirlik zorlaşır; karmaşık data binding'lerde hata ayıklama güçleşir.

8. (derste sözlü, 01:38:16) Kaynak dosyalarına (resource file) örnek veriniz.

   > **Cevap:** Layout XML'leri, strings.xml, renk tanımları, drawable görseller, ikonlar, ses ve video dosyaları; kısaca programlama dili dışındaki bütün dosyalar.

9. (derste sözlü, 01:39:58) APK'nın yeni biçiminin adı nedir ve APK'ya göre artısı nedir?

   > **Cevap:** Android App Bundle. Geliştirici bütün cihazlar için bir dosya havuzu hazırlar; indirme sırasında cihazın özelliklerine göre yalnız ona uygun dosyalar gönderilir, böylece boyut küçülür.

10. (derste sözlü, 01:44:52) R.java nedir?

    > **Cevap:** Her kaynağa ve kaynak içindeki bileşene bir ID veren, kod ile kaynak dosyaları arasındaki bağlantıyı bu ID'lerle kuran ve Android Studio tarafından otomatik üretilen dosyadır; elle değiştirilmemelidir.

11. (derste sözlü, 01:47:03) Activity nedir? Başka uygulamalardan activity örnekleri veriniz.

    > **Cevap:** Kullanıcıyla etkileşimin giriş noktası olan, tek bir ekran olarak tasarlanan bileşendir. Örnekler: e-posta uygulamasında giriş, liste ve yazma ekranları; bankacılıkta hesap detayı, EFT ve havale ekranları; havalimanı uygulamasında gelen ve giden uçuş ekranları.

12. (derste sözlü, 01:50:13) Broadcast Receiver nedir?

    > **Cevap:** İşletim sisteminin ya da uygulamaların yayınladığı durum değişikliklerini (şarj, Wi-Fi, uçak modu gibi) dinleyip kayıtlı uygulamaların aksiyon almasını sağlayan bileşendir; PC'deki kesme mekanizmasına benzer.

13. (derste sözlü, 01:53:45) Content Provider nedir?

    > **Cevap:** Uygulamalar arasındaki veri aktarımını ve paylaşımını yöneten bileşendir; rehber, galeri, mesajlar gibi veriler izinler dahilinde bu yolla paylaşılır.

14. (derste sözlü, 02:26:12) XML'e rakip olarak gelen biçim nedir ve XML'e göre artıları nelerdir?

    > **Cevap:** JSON. Dizi biçimindeki veriyi taşımayı kolaylaştırır, daha az yer kaplar ve sözdizimi daha basittir; ama XML'den kesin üstün değildir.

15. (derste sözlü, 02:34:57) Cihaz yapılandırması (ekran yönü, dil) değiştiğinde ne olur, nasıl önlem alınır?

    > **Cevap:** Activity kaybedilir ve ekrandaki bilgiler silinir. Bilgiler `onSaveInstanceState()` ile saklanır; farklı yönler için ayrı layout tanımlamak görünümü iyileştirir.

## Dersin Toparlaması

Bu derste önce Android geliştirme ortamı ele alındı: Android'in hangi cihaz türlerinde çalıştığı, native geliştirme için JDK, JRE, Android SDK, NDK ve Android Studio'nun rolü, test için emülatör ya da gerçek cihaz ihtiyacı ve bunların hepsini kapsayan bir fizibilite çalışmasının neden gerektiği. Ardından mobil uygulamalarda öne çıkan iki tasarım deseni, MVC ve MVVM, rolleri, giriş noktaları, referans ilişkileri, test edilebilirlikleri ve hangi uygulama türüne uygun oldukları açısından karşılaştırıldı. Ana mesaj, hangi desen seçilirse seçilsin veriyi işleyen kısım ile sunan kısmın ayrılması gerektiğiydi.

Dersin ikinci yarısında Android uygulamasının yapı taşlarına giriş yapıldı: APK ve App Bundle, R.java, sandbox, dört temel bileşen (Activity, Service, Broadcast Receiver, Content Provider), bileşenleri etkinleştiren Intent, AndroidManifest.xml, uygulama kaynakları, yapılandırma değişikliklerinde `onSaveInstanceState()` ve runtime izinleri. Hoca bir sonraki derste kısa bir anlatımdan sonra kodlamaya geçileceğini ve özellikle Activity ile Intent konularının uygulamalı olarak işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
