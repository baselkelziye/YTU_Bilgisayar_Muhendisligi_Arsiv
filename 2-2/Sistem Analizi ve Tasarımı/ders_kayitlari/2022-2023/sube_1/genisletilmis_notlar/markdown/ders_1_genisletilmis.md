# Ders 1 Genişletilmiş Notu: Giriş, Ders Planı ve Sistem Kavramı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Amacı
- 2. Dersin Konu Akışı ve Bilgi Sistemi Geliştirme Süreci
- 3. Bilgi Sistemi Konusu Örnekleri
- 4. Sistem Nedir?
- 5. Sistem Hiyerarşisi
- 6. Bileşen, İlişki ve Amaç
- 7. Üniversite Bir Sistem Olarak
- 8. Geri Besleme ve Kalite Değerlendirmesi
- 9. Hastane Sistemi Örneği
- 10. Şehir Örneği ve Hiyerarşinin Gösterimi
- Örnek Sorular

## 1. Dersin Amacı

Ders, bilgisayar mühendisliğinin ikinci yılında, artık tek bir programın nasıl yazılacağından daha geniş bir soruya geçer: bir uygulamanın ihtiyaçları nelerdir, bu uygulama nasıl tasarlanır, bir sistemin parçası olarak bilgi sisteminin yeri nedir ve hangi bilgi sistemi uygulamaları vardır?

Hoca önce aynı adı taşıyan derslerin başka bölümlerde neyi kastettiğini karşılaştırdı. Elektrik mühendisliğinde "sistem analizi" dersi vardır ama orada konu elektrik devrelerinin analiz ve tasarımıdır, bu dersten çok farklıdır. Endüstri mühendisliğinde bir endüstriyel sistemin elemanları ayrıntılı ele alınır; hedef bilgi sisteminin yeri değildir. İşletme bölümlerinde de bu adla zaman zaman ders konur, ancak amaç çoğunlukla temel bilgisayar bilgisi vermektir.

Bu dersin hedefi ise şudur: bir sistem içinde bilgi sisteminin yeri nedir, hangi bilgi sistemi tipleri vardır, bir bilgi sistemini geliştirmek için hangi işler gerçekleştirilir; bunları ayrıntılı öğrenmek ve bir ekip içinde bir bilgi sistemini baştan sona tasarlayabilmek.

## 2. Dersin Konu Akışı ve Bilgi Sistemi Geliştirme Süreci

Hoca dönemin konu planını bir tablo olarak paylaştı (ekrandan, 00:05:00). Konular sırasıyla şunlardır:

| Sıra | Konu |
|---|---|
| 1 | Giriş, ders planı, genel bilgiler, sistem tanımı |
| 2 | Sistem tipleri, tarafları, sistem geliştirme süreci (Waterfall) |
| 3 | Ön inceleme, fizibilite çalışmaları, zaman fizibilitesi |
| 4 | Sistem analizi: veri toplama, iş analizi, kullanım senaryoları |
| 5 | Sistem analizi: veri modelleme, fonksiyonel çözümleme |
| 6 | Sistem analizi: nesneye yönelik çözümleme |
| 7 | Sistem tasarımı: mimari tasarım (yapı diyagramı, ardışıl diyagram) |
| 8 | Sistem tasarımı: girdi, çıktı, veri yapısı, arabirim tasarımları |
| 9 | Veri tabanı tasarımı |
| 10 | Kodlama, test süreçleri, yeni sisteme geçiş, bakım, destek süreçleri |
| 11 | Sistem analizi ve tasarımı örnek vaka çalışması |
| 12 | Proje sunumları |

Bu sıra aynı zamanda bir bilgi sistemi geliştirme sürecinin adımlarını izler. Hoca her adımı kısaca açıkladı.

### 2.1 Sistem tipleri, taraflar ve geliştirme süreci

Sistem tipleri derken bilgi sistemi tipleri kastedilir. Sistem tarafları, bir bilgi sistemi geliştirilirken işin içinde kimlerin bulunduğudur; sistemi geliştiren mühendis de bu taraflardan biridir. Bilgi sistemi geliştirme süreci burada hem yazılımı hem donanımı kapsayacak şekilde ele alınır; yazılım mühendisliği dersinde aynı süreç yazılım geliştirme adımları olarak daha teknik biçimde görülür. Parantez içindeki Waterfall, ilk ve en yalın bilgi sistemi geliştirme sürecidir; şelale modeli ya da doğrusal (linear) model olarak da bilinir.

### 2.2 Ön inceleme ve fizibilite

Ön incelemede geliştirme sürecinin başında şu sorular sorulur: bu kurumda daha önce bir bilgi sistemi var mıydı? Varsa yapısı nasıl, donanım envanteri nedir, hangi yazılımlar kullanılıyor? Müşteri neden memnun değil, mevcut sistemin nesi yetersiz ki yeni bir sistem istiyor? Ya da (artık az kalmış olsa da) iş elle yürütülüyorsa nasıl yürütülüyor? Özellikle sıkıntılı durumlar ve mevcut bilgi sisteminin tıkandığı nokta incelenir.

Ön incelemenin sonunda iki karardan biri verilir: ya yeni bir sistem kurulur ya da mevcut sistem onarılarak (bakım yapılarak) sürdürülür. Hoca, hiçbir problemin tek bir çözümü olmadığını vurguladı: birden fazla çözüm yolu vardır ve her birinin olurluluğu, yani fizibilitesi değerlendirilir. Bilgi sistemi geliştirmede fizibilite, probleme çözüm olarak nasıl bir bilgi sistemi kurulacağının donanım ve yazılım açısından alternatiflerini ortaya koymak ve hangisinin uygulanacağına karar vermektir.

Zaman fizibilitesinde sürecin zaman açısından nasıl yürütüleceği belirlenir: ne zaman başlanacak, analiz, tasarım ve teslim ne zaman yapılacak. Bu konuda Gantt diyagramı ve PERT diyagramı çizimine yönelik bir uygulama yapılacağı belirtildi.

### 2.3 Sistem analizi ve analiz-tasarım farkı

Sistem analizinde veri toplama, iş analizi ve kullanım senaryoları; ardından veri modelleme ve fonksiyonel çözümleme, nesneye yönelik çözümleme ve veri akış diyagramları ele alınır.

Hoca analiz ile tasarım arasındaki farkı şöyle açıkladı: analizde problemin ne olduğu anlaşılmaya çalışılır, hem de farklı çevrelerden ve farklı bakış açılarından. Örnek olarak bilgisayar destekli bir fatura hazırlama uygulaması verdi. Bu işte kasada faturayı basan ve müşteriyle muhatap olan kişi, istenen malın stokta olup olmadığını izleyen kişi, sayım işlemini yapan kişi ve ürünü alan müşteri gibi farklı taraflar vardır. Analizin işi, bütün bu muhataplar açısından işin nasıl yürüdüğünü, kimin neye ihtiyacı olduğunu, kimin gereksiniminin ne olduğunu anlamaktır. Bu yüzden veri toplama sırasında olayla ilgili farklı kişilerden bilgi toplanır ve toplanan bilgiler "iş nasıl yürüyor?" sorusuyla analiz edilir. Veri modelleme ve fonksiyonel çözümleme bu analizi sağlar.

### 2.4 Sistem tasarımı

Tasarımda, analizde toplanan bilgilere göre çözümün nasıl olacağına karar verilir: yazılımda hangi adımlar ve hangi modeller olacak? Klasik yaklaşımda yapı diyagramı (structure diagram), nesneye yönelik yaklaşımda ardışıl (sequence) diyagramlar oluşturulur. Ayrıca girdi, çıktı, veri yapısı ve arabirim tasarımları gerçekleştirilir.

### 2.5 Veri tabanı, kodlama, test, geçiş, bakım ve destek

Veri tabanı yönetimi ayrı ve daha sonraki bir dersin konusudur; ancak öğrenciler bu derste bir sistemi bütün olarak tasarlayacakları için veri modellemenin ne olduğu başlangıç düzeyinde verilir, böylece kolay kullanılan bir veri tabanı yönetim sistemiyle çalışılabilir.

Kodlama konusunda programlama dilleri ayrıntısına girilmez; programlama derslerinde öğrenilenlerin nasıl standartlaştırılarak kullanılacağı üzerinde durulur. Ardından hangi testlerin yapılacağı (test süreçleri) ele alınır. Genelde bir eski sistemin var olduğu varsayılır: eski sistemi devreden çıkarıp yeni sisteme nasıl geçileceği, geçiş için nelerin hazırlanacağı ve geçiş aşamasının nasıl yürütüleceği incelenir. Yeni sistem kullanılırken düzeltme gerektiğinde bakım (maintenance) aşamasında yapılanlar ve yazılım geliştirme ile kullanım sürecinin nasıl desteklendiği (destek aşaması) da konular arasındadır.

Son olarak bir örnek vaka çalışmasıyla bütün bir uygulamada önce analiz, sonra tasarım, sonra gerçekleştirme adımlarının kurallara uygun olarak nasıl yapıldığı gösterilecektir.

## 3. Bilgi Sistemi Konusu Örnekleri

Bir bilgi sistemi hem klasik yolla hem de nesneye yönelik yaklaşımla geliştirilebilir. Hoca, bilgi sistemi olarak hangi konuların düşünülebileceğine dair örnekler verdi.

Bilgi sistemi olarak düşünülebilecek konulara örnekler: faturalama sistemi, hastane kabul sistemi, apartman yönetim sistemi, öğrenci bilgi sistemi, kütüphane bilgi sistemi, bir şirketin envanter sistemi, emlak bilgi sistemi. Kütüphane bilgi sistemi gibi bir konu çok büyük bir sistem de olabilir, demo niteliğinde küçük bir sistem de; önemli olan sistemin birkaç alt sisteme ayrılabilecek ve veri modeli yeterli sayıda tablo içerecek kapsamda olmasıdır.

> **Hocanın vurgusu:** Kütüphane, otel ve hastane bilgi sistemi gibi konular çok fazla tekrar edilmiştir. Bir bilgi sistemi geliştirirken gerçek hayatta o sistemle ilgili bilgi toplayabilecek durumda olmak gerekir; bu yüzden çevrede o alanda çalışan insanların ya da küçük kurumların işini kolaylaştıracak, daha özgün konular bulunmalıdır.

## 4. Sistem Nedir?

Sistem kelimesi hem derslerde hem günlük hayatta sürekli kullanılır. Hoca tanımı şöyle verdi (slaytın ilk sayfası, ekrandan, 01:00:00):

> **Tanım:** Sistem, bir hedef veya amacı gerçekleştirmek üzere bir arada çalışan, birbiriyle ilişkili parçalardan oluşan, girdi ve çıktıları olan, sınırları belirlenmiş bir bütündür.

Bu tanım bir şekil üzerinde daha iyi görülür. Slayttaki sistem yapısı şeklinde (ekrandan, 01:00:00) düzensiz bir kapalı eğri sistemin sınırını gösterir; içinde birkaç küçük kapalı şekil bileşenleri temsil eder ve bileşenler arasında oklar vardır. Şekildeki etiketler ve anlamları:

| Etiket | Şekildeki yeri | Anlamı |
|---|---|---|
| GİRDİ | Sol üstte, dışarıdan içeri giren ok | Sisteme dışarıdan gelenler |
| ORTAM | Üstte, sınırın dışında | Sistemle ilişkili diğer sistemlerin bulunduğu dış ortam |
| BİLEŞEN | Sağ üstte, içteki şekillere işaret eden oklar | Sistemi oluşturan parçalar |
| SINIR | Sağda, kapalı eğriyi gösteren ok | Sistemi dış ortamdan ayıran çizgi |
| İLİŞKİ | Altta, bileşenleri birbirine bağlayan okları gösterir | Bileşenler arasındaki akışlar |
| ÇIKTI | Altta, içeriden dışarı çıkan ok | Sistemin dışarıya verdikleri |
| ARABİRİM | Sol altta, sınır üzerindeki noktayı gösteren ok | Sistemin diğer sistemlerle sınırdaki bağlantısı |

<!-- BELİRSİZ: Slayttaki şeklin sol üst köşesinde, GİRDİ etiketinin altında derste anlatılmayan ve konuyla ilgisi görünmeyen birkaç kelime var; nota alınmadı. -->

Hoca şekli şöyle okudu: bileşenlerin her biri sistemin parçasıdır; tanımdan da anlaşılacağı gibi bu bileşenler bir hedefi gerçekleştirmek üzere bir araya gelmiştir ve aralarında ilişki vardır. Sisteme dışarıdan girdiler gelir, sistemden çıktılar çıkar. Dış ortam, bu sistemle ilişkili diğer sistemlerin ortamıdır. Sistem ile dış ortam arasında bir sınır vardır ve sistem bu sınırda bir arabirim aracılığıyla diğer sistemlerle ilişki kurar. Girdi, ortam, bileşen, sınır, arabirim ve çıktı yalnız bilgi sistemlerinin değil bütün sistemlerin yapısını oluşturur.

Günlük örnekler: bir restoran bir sistemdir. Bir şehir de bir sistemdir; cadde yapıları bir alt sistem, ulaşım sistemi başka bir alt sistemdir.

## 5. Sistem Hiyerarşisi

Genel sistem teorisi sistemlerle ilgili kuralları içerir. Bunlardan biri sistemlerin hiyerarşik olmasıdır: bir sistemin bir üst sistemi ve alt sistemleri vardır; sistem alt sistemlerin birleşmesiyle oluşur.

Üniversite örneğinde hiyerarşi şöyledir:

```text
Üst sistem: Yükseköğretim Kurulu, diğer üniversiteler
  Sistem: Üniversite
    Alt sistem: Fakülteler
      Alt sistem: Bölümler
        Alt sistem: Araştırma grupları
```

Üniversitenin dış ortamında onu etkileyen ve onunla ilişki içinde olan diğer sistemler vardır: öğrenciler ve aileleri, mezunların çalıştığı iş yerleri, öğrencilerin staja gittiği iş yerleri, üniversiteye öğrenci gönderen liseler. Yükseköğretim Kurulu ve diğer üniversiteler ise üst sistem olarak tanımlanabilir. Böylece bir sistem, birbiriyle ilişkili sistemlerin yapısı içinde yer alır.

## 6. Bileşen, İlişki ve Amaç

Bir sistemin oluşması için temel öğeler bileşenler, ilişkiler ve amaçtır. Slayttaki tanımlar (ekrandan, 01:05:00):

- **Bileşen:** Sistemin elemanıdır. Bileşen bir arabanın motoru gibi fiziksel olabileceği gibi bir işletmede pazarlama gibi bir faaliyet de olabilir.
- **İlişki:** Sistemin bileşenleri arasındaki her tür ve yöndeki akış ilişki olarak adlandırılır. Bileşenler arasındaki ilişki zamansal, neden-sonuç, enerjinin korunumu, mantıksal veya matematiksel olabilir.
- **Amaç:** İnsan yapısı olan her nesne belli bir gereksinimden doğmuştur. Temelde amaç bu gereksinimleri karşılamaktır. Amaçların gerçekleştirilmesi, insan-makine sistemlerini yaratmak için harcanan ekonomik kaynakların ekonomik bir doğrulamasıdır.

Hoca bileşen kavramını üniversite üzerinden açtı. Üniversitenin temel elemanları öğrenciler ve öğretim üyeleri gibi canlılar ile bina, sınıflar ve kütüphanedeki kitaplar gibi fiziksel varlıklardır. Bir işletmede pazarlama, müşteri ilişkileri ve mali işler gibi faaliyetler nasıl bileşen sayılıyorsa, üniversitede de ders müfredatları, dersler ve bölüm yapıları bileşendir. Bileşenler arasındaki kurallar ve iş akışları ise ilişkileri oluşturur.

> **Hocanın vurgusu:** Sistem tanımı yapılırken tanımın içine mutlaka bileşenler, bileşenler arasındaki ilişki ve amaç yerleştirilmelidir. Bir amacı yerine getirmek üzere bileşenlerin bir ilişki çerçevesinde bir araya gelerek oluşturduğu bütüne sistem denir.

## 7. Üniversite Bir Sistem Olarak

Hoca sistem yapısı şeklini üniversite örneği üzerinden yeniden inceledi ve öğrencilere sorular sordu.

**Girdiler.** Üniversiteye yeni giren öğrenciler girdidir. Hoca burada ince bir ayrım yaptı: şu anda okuyan ikinci sınıf öğrencileri sistemin bileşenleri arasındadır; bu yıl üniversiteye girecek öğrenciler ise girdiklerinde girdi olacaktır. Aynı şekilde yeni katılan öğretim üyeleri girdidir. Bilgiler ve geri bildirimler de girdidir; örneğin öğrencilerin staja gittiği yerlerden gelen değerlendirme formları.

**Bileşenler.** Var olan bölümler üniversitenin birer alt sistemidir; bölümlerin içindeki kaynaklar, laboratuvarlar ve araştırma grupları da alt sistem olarak gösterilebilir. Mekânlar da bileşendir.

**Bileşenler arasındaki ilişkiler.** Öğrencilerin üniversiteye karşı sorumlulukları, üniversitenin öğrencilere karşı sorumlulukları, öğretim üyelerinin üniversiteye ve öğrencilere karşı sorumlulukları birer ilişkidir. Bunlar yönetmeliklerle yürütülür; yani bileşenler arasındaki ilişkilerin tanımını yönetmelikler belirler.

**Sınır.** Üniversite yapısının nerede başlayıp nerede bittiği, yani dış ortamla sınırıdır.

**Çıktılar.** En önemli çıktı mezunlardır. Bir üniversitenin geçerliliği ve kalitesi çıktılara bakılarak sorgulanır: mezunlar ne kadar iş buluyor, ne kadar hızlı iş buluyor, değerleri ne kadar farklı görülüyor? Bu, bölümün ve üniversitenin durumunu gösterir. Başka çıktılar da vardır: öğretim üyelerinin yaptığı çalışmalar ve bilimsel yayınlar, araştırma gruplarının hazırladığı raporlar. Mezunlar gibi bunlar da üniversitenin yapısını belirleyen çıktılardır.

## 8. Geri Besleme ve Kalite Değerlendirmesi

Hoca girdi, işlem ve çıktıdan oluşan bir şekil gösterdi (slaytın dördüncü sayfası, 01:11:41 civarı). Şekilde girdi işleme, işlem çıktıya bağlanır; çıktılar üzerinde ölçüm yapılır ve bu ölçümden girdi ve işleme geri dönen bir geri besleme (feedback) yolu vardır.

<!-- BELİRSİZ: Girdi-işlem-çıktı-geri besleme şekli karelerde yalnız küçük önizleme olarak görünüyor; kutu ve ok düzeni hocanın anlatımından kuruldu. -->

```text
GİRDİ --> İŞLEM --> ÇIKTI
  ^         ^         |
  |         |         v
  +---------+------ ÖLÇÜM / DEĞERLENDİRME (geri besleme)
```

Geri beslemede çıktılar üzerinde değerlendirme yapılır, bir geri bildirim alınır ve bu geri bildirimle sistemin girdileri iyileştirilir. Belli dönemlerde çıktılar tekrar değerlendirilir. Bu değerlendirmelere göre ya girdiler ya da sistemin içindeki bileşenler, işlemler ve ilişkiler iyileştirilir. Yani yapılan ölçümler sistemin nasıl iyileştirileceğini gösterir.

Üniversiteler için bu değerlendirme kalite sistemleriyle yapılır. MÜDEK, Türkiye'deki mühendislik fakültelerinin bölümleri için bir değerlendirme ölçütüdür; ABET ise bölümlerin uluslararası değerlendirme ölçütüdür.

> **Ek bilgi (derste anlatılmadı):** Derste MÜDEK'in açılımı "mühendislik fakülteleri değerlendirme komisyonu gibi" diye geçti. Kuruluşun resmî adı büyük olasılıkla "Mühendislik Eğitim Programları Değerlendirme ve Akreditasyon Derneği"dir; ABET ise ABD merkezli "Accreditation Board for Engineering and Technology" kuruluşudur.

Bu değerlendirmelerde çıktılara şu açılardan bakılır:

- Şu anda çalışan öğretim üyeleri ve okuyan öğrenciler sistemden ne kadar memnun?
- Öğrencilerin staja gittiği iş yerleri öğrencilerden ne kadar memnun; başka üniversitelerin öğrencileriyle karşılaştırıldığında hangi iyi ya da kötü farkları, hangi eksikleri görüyorlar?
- Mezunların çalıştığı kurumların değerlendirmeleri neler?
- Öğretim üyelerinin yayınları nasıl değerlendiriliyor?
- Derslerin yapılış şekli, araştırma görevlilerinin ve öğretim üyelerinin bölümle ilgili memnuniyeti nasıl?

Bunların hepsi değerlendirilerek bir sınıflandırma yapılır. Değerlendirme bir kez yapılıp bırakılmaz; iki, üç ya da beş yılda bir tekrarlanarak süreklilik sağlanır. Sonuca göre sistemin girdilerinde ya da içindeki işleyişte ne kadar iyileştirme yapıldığına bakılır, tavsiyeler verilir ve buna göre sertifika alınır ya da alınamaz.

> **Hocanın vurgusu:** Bütün kalite kavramlarında süreklilik söz konusudur. Değerlendirme ve iyileştirme döngüsünün düzenli aralıklarla tekrarlanması gerekir.

Hoca bir örnek verdi: birkaç yıl önceki bir değerlendirmede fakültede bölümler arası ortak çalışma ve birlikte proje ortaya koyma konusunda eksik görülmüştü. Bunun üzerine son sınıfta fakültenin bütün bölümlerinden öğrencilerin birlikte proje geliştirdiği bir ders konuldu; böylece öğrenciler iş hayatına çıkmadan farklı disiplinlerle birlikte çalışmayı deneyimledi. Bu, çıktı değerlendirmesinden gelen geri beslemeyle sistemin işleyişinin iyileştirilmesine somut bir örnektir.

## 9. Hastane Sistemi Örneği

Hoca ikinci bir sistem yapısı örneği olarak hastaneyi ele aldı.

**Girdiler:**

- Sağlık hizmeti talepleri.
- Sağlık hizmetleri için gerekli kaynaklar: iş gücü, sağlık görevlileri, doktorlar, yatırım, teknoloji.
- Davranış değerleri, yani toplumun değer yargıları.
- Formaliteler, yetkiler, yöneticilik yetenekleri.

**İşlem:** Var olan kaynaklar hastanede gerçekleştirilen işlemlerle dönüştürülür. Mekanik ve insan-makine sistemleri bu dönüştürme işlemlerinin birer bileşeni ve alt sistemi olarak kabul edilebilir.

**Çıktılar:**

- Hastalara sunulan hizmetler ve hastane gelirleri (birinci çıktı).
- Hizmetlerin geliştirilmesi için veri sağlanması, yani istatistikler.
- Tutum, davranış ve ifadelerin olumlu yönde değişmesi.

İkinci ve üçüncü çıktılar geri besleme niteliğindedir: sistemi iyileştirmek için yapılan değerlendirmeler ve bunların sonucundaki değişikliklerdir. Ayrıca çevreden gelen etkiler de vardır. Şekildeki geri besleme yapısı, çıktıların değerlerine göre girdilerin iyileştirilmesini gösterir.

Bir sistem karmaşıksa alt sistemlere ayrılır; burada hiyerarşik yapı kurulması gerekir. Hastaneyi tek başına bir bütün olarak incelemek yerine hasta bakım sistemi, hasta destek sistemi ve halkla ilişkiler sistemi gibi alt sistemlere ayırmak daha uygundur. Aynı yapı bir hastane bilgi sistemi için de düşünülebilir:

```text
Hastane (bilgi) sistemi
  Hasta bakım sistemi
    (hasta bakım sisteminin alt sistemleri)
  Hasta destek sistemi
  Halkla ilişkiler sistemi
```

## 10. Şehir Örneği ve Hiyerarşinin Gösterimi

Hiyerarşik bir sistemi gösterim biçimi iç içe daireler (kutular) şeklinde de, ağaç yapısı şeklinde de olabilir; hangisi kullanım kolaylığı sağlıyorsa o seçilir.

Ders kitabındaki "Sistem Hiyerarşisi" şekli (ekrandan, 01:25:00) iç içe kutularla şehir örneğini gösterir:

```text
ŞEHİR
  CADDE
    BİNA
      Isıtma sistemi
      Enerji sistemi
      Su sistemi
      Güvenlik sistemi
      Aydınlatma sistemi
```

Şehrin içinde caddeler, caddelerin içinde binalar, her binanın içinde ısıtma, enerji, aydınlatma, su ve güvenlik sistemleri yer alır. Bu şekil sistem ve alt sistem yapısını iyi gösterir. Aynı şekilde bir şirketin içindeki departmanlar da hiyerarşik bir yapı içinde gösterilebilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:05:39): "Sistem analizi" adını taşıyan dersler başka hangi bölümlerde vardır ve bu dersten farkları nedir?

> **Cevap (derste verildi):** Elektrik mühendisliğinde elektrik devrelerinin sistem analizi ve tasarımı; endüstri mühendisliğinde endüstriyel bir sistemin elemanlarının ayrıntılı incelenmesi; işletme bölümlerinde temel bilgisayar bilgisi verilmesi. Bu derste ise odak, bir sistem içinde bilgi sisteminin yeri ve bilgi sisteminin baştan sona geliştirilmesidir.

**Soru 2** (derste sözlü, 01:05:57): Üniversite sisteminin girdileri nelerdir?

> **Cevap (derste verildi):** Yeni giren öğrenciler, yeni katılan öğretim üyeleri ve geri bildirimler (örneğin staj yerlerinden gelen değerlendirme formları). Halen okuyan öğrenciler girdi değil, bileşendir.

**Soru 3** (derste sözlü, 01:09:40): Üniversite sisteminin çıktıları nelerdir?

> **Cevap (derste verildi):** En önemli çıktı mezunlardır; ayrıca öğretim üyelerinin bilimsel yayınları ve araştırma gruplarının raporları. Üniversitenin kalitesi bu çıktılara bakılarak (mezunların ne kadar ve ne kadar hızlı iş bulduğu gibi) değerlendirilir.

**Soru 4** (derste verilen alıştırma, 01:25:17): Çevrenizde gözlemlediğiniz herhangi bir sistemi ya girdileri, çıktıları, bileşenleri, ortamı ve bileşenler arasındaki ilişkileriyle (sistem yapısı şekli biçiminde), ya da alt sistemleriyle hiyerarşik olarak (iç içe kutular ya da ağaç yapısı) tanımlayın.

> **Çözüm (derste verilmedi):** Örnek olarak bir restoran sistemi (derste sistem örneği olarak adı geçti) ele alınabilir. Amaç: müşterilere yemek hizmeti sunmak. Girdiler: müşteriler ve siparişleri, tedarikçiden gelen gıda malzemeleri, yeni çalışanlar. Bileşenler: mutfak, salon, kasa, depo, çalışanlar (aşçı, garson, kasiyer). İlişkiler: siparişin salondan mutfağa iletilmesi, mutfağın depodan malzeme çekmesi, kasanın siparişe göre hesap çıkarması. Çıktılar: servis edilen yemekler, faturalar, gelir, müşteri memnuniyeti geri bildirimi. Ortam: tedarikçiler, rakip restoranlar, belediye ve denetim kurumları. Sınır: restoranın işletme alanı; arabirim: sipariş alma noktası ve tedarikçiyle teslim noktası. Hiyerarşik görünümde restoran sistemi salon hizmetleri, mutfak, satın alma ve depo, muhasebe alt sistemlerine ayrılabilir.

## Dersin Toparlaması

Bu derste önce dersin amacı ve kapsamı çizildi: bir sistem içinde bilgi sisteminin yeri, bilgi sistemi tipleri ve bir bilgi sisteminin ön inceleme ve fizibiliteden analiz, tasarım, veri tabanı, kodlama, test, geçiş, bakım ve desteğe kadar bütün geliştirme süreci. Analizin "problem nedir?", tasarımın "çözüm nasıl kurulur?" sorusuna cevap verdiği fatura örneğiyle açıklandı.

Dersin ikinci yarısında genel sistem kavramı işlendi. Sistem; amacı, bileşenleri, bileşenler arasındaki ilişkileri, girdileri, çıktıları, sınırı, arabirimi ve içinde bulunduğu ortamla tanımlandı. Sistemlerin hiyerarşik olduğu, her sistemin bir üst sistemi ve alt sistemleri bulunduğu üniversite, hastane ve şehir örnekleriyle gösterildi. Geri besleme, çıktıların ölçülüp değerlendirilmesi ve buna göre girdilerin ya da işlemlerin iyileştirilmesi olarak açıklandı; MÜDEK ve ABET gibi kalite değerlendirmeleri buna örnek verildi. Sonraki derste bilgi sistemi tipleri, sistem tarafları ve sistem geliştirme süreci ile devam edilecek; genel sistem teorisine de orada değinilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
