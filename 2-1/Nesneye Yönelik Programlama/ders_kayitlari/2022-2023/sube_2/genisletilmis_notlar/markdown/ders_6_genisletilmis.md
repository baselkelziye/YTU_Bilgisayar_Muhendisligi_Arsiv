# Ders 6 Genişletilmiş Notu: Kalıtım, Çok Biçimlilik, super ve Object Sınıfı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kalıtım İlişkisine Giriş
- 2. Kalıtımın İşleyişi ve Görünürlük Kuralları
- 3. Kalıtımın Kuralları ve Kalıtım Hiyerarşisi
- 4. Kalıtımın Etkileri: Genelleme-Özelleştirme ve IS-A
- 5. Kalıtımın Yanlış Kullanımı
- 6. Kalıtım İlişkisinin Değerlendirilmesi
- 7. Çok Biçimlilik ve Overriding
- 8. Örnek: Person – Employee – Manager ve Company
- 9. super Anahtar Sözcüğünün Kuralları ve Soru-Cevap
- 10. Overloading ile Overriding ve Güçlü Tür Denetimi
- 11. Object Sınıfı ve toString Metodu
- 12. main Metodunun Sıralı Diyagramı
- Örnek Sorular

## 1. Kalıtım İlişkisine Giriş

Bu derste daha önce görülen sınıf, nesne ve nesneler arası ilişkilerin ardından **kalıtım (inheritance)** ilişkisine geçildi. Ders büyük ölçüde İngilizce anlatıldı; Türkçe karşılıklar ve öğrenci soruları Türkçe konuşuldu.

Nesneye yönelik programlamada kalıtım, var olan bir sınıfı temel alarak yeni bir sınıf oluşturma yoludur. Gerçek dünyada kalıtım, bir çocuğun anne ve babasından bazı genetik özellikleri almasıdır. Nesneye yönelik programlamada da kodun gerçek dünyaya benzemesi istenir: amaç gerçek dünyadaki nesneleri ve aralarındaki ilişkileri modellemektir. Var olan sınıf ile yeni sınıf arasında böyle bir bağımlılık kurulduğunda yeni sınıf eski sınıfın her "genetik özelliğini", yani her üyesini devralır.

UML sınıf diyagramlarında kalıtım, **düz bir çizgi ve ucu kapalı, içi boş (beyaz) bir üçgen ok** ile gösterilir. Kalıtım her zaman tek yönlü bir ilişkidir ve diğer ilişkilerden farklı olarak tamamen **sınıf düzeyinde** bir ilişkidir.

Var olan `A` sınıfından kalıtımla yeni bir `B` sınıfı oluşturulduğunda ok yeni sınıftan (`B`) başlar ve eski sınıfta (`A`) biter. Kullanılan terimler şunlardır:

| Var olan sınıf | Yeni sınıf | Türkçe |
|---|---|---|
| parent class | child class | ebeveyn sınıf / çocuk sınıf |
| superclass | subclass | üst sınıf / alt sınıf |
| base class | derived class | temel sınıf / türetilmiş sınıf |

Geleneksel olarak kalıtım çizilirken ebeveyn sınıf yukarıya, yeni türetilen sınıf aşağıya konur; "üst sınıf" ve "alt sınıf" adları buradan gelir. Türkçede çoğunlukla "üst sınıf" ve "alt sınıf" kullanılır.

## 2. Kalıtımın İşleyişi ve Görünürlük Kuralları

Ebeveyn sınıfın her üye alanı ve her üye metodu, kısacası her üyesi, çocuk sınıfa aktarılır. Ancak çocuk sınıf devraldığı `private` üyelere doğrudan erişemez. Erişmesi isteniyorsa ebeveynde `public` getter ve setter metotları bulunmalıdır.

Görünürlük kurallarında kalıtıma özgü bir durum vardır: **`protected`**. Bir üye alan ya da üye metot `protected` tanımlanırsa bu üye, alt sınıflar için `public`, diğer sınıflar için `private` gibi davranır.

> **Ek bilgi (derste anlatılmadı):** Java'da `protected` üyelere aynı paketteki sınıflar da erişebilir; yani Java'da `protected`, "alt sınıflar ve aynı paket" anlamına gelir. Derste verilen "alt sınıflara açık, diğerlerine kapalı" tanımı genel nesneye yönelik anlamdır.

## 3. Kalıtımın Kuralları ve Kalıtım Hiyerarşisi

Slayttaki kurallar şunlardır (ekrandan, 00:10:00):

- Alt sınıflar üst sınıftan gelen bir üyeyi reddedemez.
- Ancak devralınan metotların gövdesi değiştirilebilir.
  - Buna **overriding** (yeniden tanımlama) denir.
  - Dikkat: `final` metotlar yeniden tanımlanamaz.
- Alt sınıflara yeni üyeler eklenebilir.
- Bir alt sınıf başka sınıfların ebeveyni olabilir. Bu şekilde oluşan ağaç yapısına kalıtım hiyerarşisi ya da kalıtım ağacı denir.

### 3.1 Neden "miras" değil "kalıtım"?

Bu ilişki Türkçeye biyolojik anlamıyla "kalıtım" olarak çevrilir. Hukuki anlamda mirası reddedebilirsiniz; örneğin geride borç bırakılmışsa bunu kabul etmeyebilirsiniz. Genetik özellikler ise reddedilemez. Alt sınıf da üst sınıftan gelen hiçbir üyeyi reddedemez.

Hoca overriding'i şu benzetmeyle anlattı: Bir insan göz rengini genetik olarak alır ve başka bir göz rengi istese de bunu reddedemez. Ama isterse yeşil ya da mavi renkli lens takıp göz rengini dışarıdan değiştirebilir. Renkli lens, devralınan metodun gövdesinin değiştirilmesine, yani overriding'e karşılık gelir.

Özetle iki istisna kavramı öğrenilmiş oldu: `protected` üyeler alt sınıflara `public`, diğerlerine `private` gibi davranır; `final` metodun gövdesi alt sınıfta değiştirilemez.

### 3.2 Kalıtım hiyerarşisi

Slayttaki örnekte `Person` sınıfından kalıtımla `Student`, `Employee` ve `Retired` sınıfları, `Employee` sınıfından da `Director` ve `PartTime` sınıfları türetilmiştir (ekrandan, 00:10:00):

```text
Person
├── Student
├── Employee
│   ├── Director
│   └── PartTime
└── Retired
```

Bu durumda `Employee`, `Person`'ın alt sınıfı, `Director` ve `PartTime`'ın ise üst sınıfıdır. Böyle bir yapıya veri yapıları dersinden bilinen ağaç (hiyerarşi) denir. Veri yapılarında en üstteki düğüme **kök (root)** denir; biyolojik ağaçların kökü toprakta olsa da veri yapısı ağaçlarında kök en üstteki elemandır. Bu örnekte kök `Person` sınıfıdır.

### 3.3 Kırılgan üst sınıf sorunu

Slaytta şu uyarı yer alır (ekrandan, 00:15:00):

- Ağacı çok derin yapmayın.
  - Bu, kırılgan üst sınıf (fragile superclass) sorununa yol açar.
  - En üstteki üst sınıf değiştirildiğinde bu değişiklik bütün alt sınıfları etkiler.
  - Bu durum kökü çürümüş bir ağaca benzer; rüzgârla kolayca devrilebilir.

Her sınıf ebeveyninin bütün özelliklerini devraldığı için hiyerarşi çok katmanlı olunca kökte ya da üst sınıflarda yapılan bir değişiklik bütün hiyerarşiye yayılır. Alt sınıfların ek metotları vardır ve bunların bir kısmı devralınan metotları kullanır. Kökteki değişiklik, aradaki bir yerde önceden doğru çalışan metotların istenmeyen biçimde davranmasına yol açabilir.

## 4. Kalıtımın Etkileri: Genelleme-Özelleştirme ve IS-A

Slayttaki "Effects of inheritance" maddeleri (ekrandan, 00:20:00):

- Kalıtıma genelleme-özelleştirme (generalization – specialization) ilişkisi de denir.
  - Çocuk, ebeveyninin özelleşmiş ve daha yetenekli bir hâlidir.
  - Ebeveyn de çocuklarının daha az yetenekli, genelleşmiş bir hâlidir.
- Yerine geçebilirlik (substitutability):
  - Ebeveynin beklendiği her yerde çocuk kullanılabilir.
  - Bu yüzden kalıtıma IS-A ilişkisi de denir.

Çocuk sınıf ebeveynin her üyesine sahiptir ve ayrıca ek üye alanları ve metotları olabilir; bu yüzden daha özelleşmiş ve daha yeteneklidir. Ebeveynin yapabildiği her şeyi yapabildiği için ebeveyn türünden bir nesnenin beklendiği her bağlamda kullanılabilir.

Slayttaki iki ağaç: `Car` altında `StationWagon`, `Racing`, `Jeep`; `Printer` altında `DotMatrix`, `Laser`, `InkJet`.

- Yarış arabası, sıradan bir arabanın özelleşmiş hâlidir: daha hızlıdır, belki daha çok vitesi vardır, tek kişiliktir, bagajı yoktur, yakıt deposu daha küçük olabilir, yarış türüne göre farklı genişlikte tekerlekleri olabilir. "Her yarış arabası bir arabadır."
- Cip engebeli arazide gitmeye en uygun arabadır, ama yine bir arabadır; dört beş yolcu ve bagaj alır.
- Station wagon daha geniş iç hacmi, bagajı ve bazen daha çok koltuğu olan bir arabadır. Çok yük taşınacaksa station wagon, en kısa sürede varılmak isteniyorsa yarış arabası, dağ ya da kum gibi engebeli arazide cip kullanılır. Ama bu alt sınıfların her örneği bir araba olarak da kullanılabilir.
- Her lazer yazıcı, her mürekkep püskürtmeli yazıcı ve her nokta vuruşlu yazıcı bir yazıcıdır. Hızlı ve çok çıktı isteyip gri tonlamaya razı olan lazer, renkli çıktı isteyip bütçesi kısıtlı olan mürekkep püskürtmeli, birden çok kopyalı fatura basacak olan nokta vuruşlu yazıcı seçer.

## 5. Kalıtımın Yanlış Kullanımı

Kalıtım çok akıllıca, az ve dikkatli kullanılmalıdır, çünkü kötüye kullanılabilir. Hocanın aktardığı söz: "Elinizde çekiç varsa her şeyi çivi olarak görürsünüz." Başka bir iş için daha uygun bir araç olabilir.

### 5.1 Renkli düğmeler

Uğraşıp çalışan güzel bir GUI düğme sınıfı yazdınız: üzerinde etiket olan dikdörtgen bir düğme; üzerine gelip farenin sol tuşuna basınca düğme grafiği içeri çöküyor, tuş bırakılınca yeniden kalkıyor ve tıklama bitince faydalı bir iş yapan metotlar çalışıyor. Kodu müşteriye gösterdiniz, müşteri "bizim kurumsal renklerimiz var, düğmeler bu renklerde olsun" dedi.

İlk akla gelen, gri ve sıkıcı `GUI Button` sınıfından kalıtımla her renk için yeni bir sınıf türetmektir (ekrandan, 00:25:00):

```text
Yanlış (incorrect use of inheritance):
GUI Button
├── Red
├── Yellow
└── Purple
```

Bu yanlıştır, çünkü bu müşteri üç renk istiyor ama başka müşteriler çok farklı renkler isteyecek. Her istenen renk için yeni sınıf yazılırsa kısa sürede yüzlerce sınıf olur ve bunların bakımı çok zorlaşır. `GUI Button` sınıfında bir hata bulunursa her alt sınıfta düzeltmek gerekir; bu bir bakım kâbusudur.

Daha iyisi, gerçekte neyin değiştiğine bakmaktır: değişen şey düğmenin rengidir. Her düğmenin bir rengi olacaksa bu bir ilişkilendirme, sahiplik ilişkisidir. Renk değişiyorsa bir renk sınıfı oluşturulur. Renk üretmek için üç ana renk vardır: kırmızı, yeşil ve mavi. Her birine 0 ile 255 arasında yoğunluk verilerek yaklaşık 16 milyon renk elde edilir ($256^3 = 16\,777\,216$, ara adım eklendi).

```text
Doğru (correct modeling):
GUI Button                 RGB
- color : RGB   1 ----> 1  - red, green, blue : int
```

Düğme ekrana çizilirken çizim metodunun gövdesinde önce sistemden bir fırça alınır; her işletim sistemi ve çerçevede bunun için ifadeler vardır. Kırmızı, yeşil ve mavi değerleri verilir, sistem uygun rengi verir ve çizilen her şey bu renkle çizilir. Doğru model, `RGB` sınıfını oluşturup `GUI Button` ile bu sınıf arasında bire bir sahiplik ilişkisi kurmaktır.

### 5.2 Hasta ve doktor

Daha somut bir örnek olarak bir gereksinim belgesinden alıntı verildi; hoca bunun bir sınav sorusu olarak da düşünülebileceğini söyledi (ekrandan, 00:30:00). Soru metni ve modeller "Örnek Sorular" bölümündedir.

Yalnız ilk iki cümle okunursa şöyle bir model kurulabilir: `Patient` sınıfı ad, kimlik numarası, doğum tarihi ve cep telefonu alanlarıyla yazılır; aynı bilgiler doktorlar için de saklanacağı için `Doctor` sınıfı `Patient`'tan türetilir ve yasa gereği diploma numarası `Doctor`'a eklenir. Ama sonraki cümle "hastaya uygulanan tedavilerin kaydı da tutulmalı" der. O zaman `Treatment` sınıfı oluşturulur ve `Patient` ile bire çok ilişki kurulur; bu, `Patient` sınıfına tedavi nesnelerini tutacak bir dizi eklemek demektir. Kalıtım olduğu için doktor da bu diziyi ve tedavi ekleme, çıkarma gibi ilgili metotları devralır. Bunlar doktor için tamamen gereksizdir; bu yüzden bu model kalıtımın yanlış kullanımıdır.

Doğru model: hem hastada hem doktorda bulunacak üyeleri içeren yeni bir sınıf oluşturulur ve bu sınıfa alt sınıflara özgü hiçbir alan eklenmez; onların yeri ilgili alt sınıflardır. Yani `Person` sınıfına ortak bilgiler (ad, kimlik numarası, cep telefonu, doğum tarihi) konur, `Doctor` ve `Patient` kalıtımla türetilir, `Doctor`'a diploma numarası, `Patient`'a tedavi dizisi eklenir. Gereksinim belgesinde "kişi" diye bir şey geçmez, ama kalıtımın işleyişi yüzünden bu `Person` sınıfına ihtiyaç vardır.

Deneyimli nesneye yönelik modelleyiciler kalıtım yerine başka ilişki türlerini seçmeye eğilimlidir. Bu, kalıtımın hiç kullanılmaması gerektiği anlamına gelmez; doğru biçimde kullanılması gerekir.

> **Hocanın vurgusu:** Seçimlerinizi IS-A testiyle doğrulayın. Yanlış modelde "her doktor bir hastadır" denemez. Doğru modelde "her doktor bir kişidir" ve "her hasta bir kişidir" doğrudur; bu yüzden doğru model budur.

## 6. Kalıtım İlişkisinin Değerlendirilmesi

Slayttaki "Evaluation of inheritance relationship" maddeleri (ekrandan, 00:35:00):

- Kalıtım, çalışma zamanında değiştirilemeyen sınıf düzeyi bir ilişkidir.
- Deneyimli nesneye yönelik modelleyiciler kalıtımı yalnız açık bir genelleme-özelleştirme ilişkisi varsa seçer. Aksi hâlde ilişkilendirme (association), bileşim (composition) ya da birleştirme (aggregation), yani nesne düzeyi ilişkiler kullanılır.
- Alternatif olarak arayüz (interface) gerçekleştirme de kullanılabilir (ileride işlenecek).
- Kalıtımın doğru kullanımı her tasarım kalıbının önemli bir parçasıdır; yazılım profesyoneli olmak isteyenlerin nesneye yönelikliği tamamen öğrendikten sonra çalışması gereken bir konudur.

"Her doktor bir kişidir" ilişkisinin aksi düşünülemez; kişi olmayan bir doktor düşünülemez. `Doctor` sınıfı `Person`'dan kalıtımla türetildiği anda program başladığı andan itibaren her doktor bir kişidir ve bu ilişkiyi değiştirmenin tek yolu kaynak kodu değiştirmektir. Oysa daha önce görülen galeri ve arabalar örneğinde galeriye istenen araba eklenip çıkarılabiliyor, yani nesneler ilişkilendirilip ilişkisi kaldırılabiliyordu. Bir doktorun kişi olmasını ise ortadan kaldıramazsınız. Bu yüzden kalıtım daha katı bir ilişkidir ve nesneler değil sınıflar açısından düşünülmelidir; diğer ilişki türleri ise nesneler arası ilişkiler olarak düşünülür.

> **Hocanın vurgusu:** Nesneye yönelik programlama dersinden sonra yazılım geliştirici olmak isteyenler tasarım kalıplarını mutlaka çalışmalıdır; bu mühendisler için gerekli bir beceridir.

## 7. Çok Biçimlilik ve Overriding

Kalıtımın önemli bir kullanım alanı çok biçimlilik (polymorphism) ve overriding'dir. Şimdiye kadar iki şey öğrenildi: devralınan bir metodun gövdesi değiştirilebilir (overriding; `final` metotlar hariç) ve bir alt sınıfın örneği, üst sınıfının örneğinin beklendiği her yerde kullanılabilir.

Slayttaki örnek (ekrandan, 00:40:00):

```text
Person                      + introduceSelf() : String
├── Student                 + introduceSelf() : String
├── Employee                + introduceSelf() : String
└── Retired                 + introduceSelf() : String
```

`Person` sınıfının `introduceSelf()` metodu bir tanıtım metni döndürür. Bir kişi kendini adını söyleyerek tanıtır: "Merhaba, benim adım ...". Öğrenci de adını söyler ama ayrıca üniversitesini ve bölümünü anlatır. Çalışan adının yanında hangi kurumda hangi görevde çalıştığını, emekli de adını ve en son çalıştığı şirketi söyler. Yani alt sınıflar kendilerini biraz farklı tanıtır; `introduceSelf()` alt sınıflarda yeniden tanımlanmıştır.

Şimdi `Person` türünden bir dizi düşünün; içinde `Person`, `Student`, `Employee` ve `Retired` nesneleri rastgele dağılmış olsun. Bu mümkündür, çünkü üst sınıf yerine herhangi bir alt sınıf kullanılabilir. Bir `for` döngüsünde dizinin her elemanından kendini tanıtması istenirse ne olur? Örneğin bir öğrenci nesnesi, gerçekte öğrenci olduğu için öğrenci olarak mı, yoksa her öğrenci bir kişi olduğu ve nesne `Person` türünden bir dizide durduğu için kişi olarak mı tanıtır?

Cevap: her nesne için `introduceSelf()` metodunun **en özelleşmiş sürümü** çalışma zamanında çalışır. Bu mekanizmaya **çok biçimlilik** denir (poly: çok, morph: biçim). Java dahil birçok dilde çok biçimlilik varsayılan olarak açıktır; hoca, çok güçlü bir araç olduğu için varsayılan olarak açık olması gerektiğini, ama kötüye kullanılmaması gerektiğini söyledi.

> **Ders sonrası not:** Hoca C#'ta çok biçimliliğin varsayılan olarak kapalı olduğunu ve çok biçimli çalışması istenen her metodun başına bir "override" etiketi eklemek gerektiğini söyledi; bunun bazı metotlarda çok biçimliliği kapatabilmek açısından esnek ama zahmetli olduğunu ekledi. Doğrusu: C#'ta metotlar varsayılan olarak sanal değildir; çok biçimlilik için üst sınıftaki metot `virtual`, alt sınıftaki metot `override` anahtar sözcüğüyle yazılır. Bunlar etiket değil anahtar sözcüktür.

Peki, yeniden tanımlanan metodun hem yeni hem de üst sınıftaki eski sürümüne aynı anda ihtiyaç duyulursa ne yapılır? Slayttaki cevap: o metoda **`super`** işaretçisiyle erişilir.

## 8. Örnek: Person – Employee – Manager ve Company

Aradan sonra kalıtım örneğine geçildi. Bir şirket modellenecek: `Person` sınıfından `Employee`, `Employee` sınıfından `Manager` alt sınıfı türetilecek. Sınıfları test etmek için `main` metodu olan bir `Company` sınıfı yazılacak; `Employee` türünden bir dizi oluşturulup içine iki çalışan ve bir müdür konacak, hepsinin adları ve maaşları yazdırılacak.

### 8.1 Tasarım

Slayttaki UML sınıf şeması (ekrandan, 00:45:00):

| Sınıf | Üye alanlar | Metotlar |
|---|---|---|
| `Person` | `- name : String` | `+ Person( String )`, `+ getName() : String` |
| `Employee` (`Person`'dan türer) | `- salary : int` | `+ Employee( name: String, salary: int )`, `+ getSalary() : int`, `+ setSalary( int )` |
| `Manager` (`Employee`'den türer) | `- bonus : int` | `+ Manager( name: String, salary: int )`, `+ setBonus( int )`, `+ getSalary() : int` |
| `Company` | — | `+ main( String[] )` |

`Company`'den `Employee` ve `Manager`'a kesikli bağımlılık okları vardır.

- `Person` basittir: ad alanı, bu alanı atayan kurucu ve ad için getter.
- `Employee` kurucusu ad ve maaş alır. Her çalışan bir kişi olduğu için `name` üyesini devralır, ama alan `private` olduğundan doğrudan erişemez; `name` için setter da olmadığından adı doğrudan değiştiremez. Yine de her çalışanın bir adı olmalıdır. Bu, üst sınıfın kurucusu kullanılarak yapılır. Maaş için hem getter hem setter vardır.
- Müdür özel bir çalışan türüdür: maaşı vardır, ayrıca aylık bir primi (bonus) olabilir. Kurucusu ad (her müdür bir çalışan, her çalışan bir kişidir) ve maaş (her müdür bir çalışandır) alır. Her müdürün primi olmak zorunda değildir ve değişebilir, bu yüzden prim için setter vardır. Müdürün toplam maaşı maaş artı primdir; bu hesabı yapan özel bir `getSalary()` olacağı için `getBonus()` metoduna gerek yoktur.

### 8.2 Kodlama: Person ve Employee

Kodlama Eclipse'te `hafta07` paketinde yapıldı. `Person` sınıfı için `private String name;` yazıldı, kurucu ve getter Eclipse'in "Source > Generate Constructor using Fields" ve "Generate Getters and Setters" menüleriyle üretildi.

`Employee`'nin `Person`'ın alt sınıfı olması için Java'da **`extends`** anahtar sözcüğü ve üst sınıfın adı yazılır: `public class Employee extends Person`. Bunu yazar yazmaz bir derleme hatası çıktı; hoca önce fark etmemiş gibi devam etti (ekrandan, 01:05:00).

Kurucuda `this.name = ...` yazılamaz; yalnız `Person`'dan devralınan `getName()` metoduna erişilebilir. Üst sınıfta `name` alanını `protected` yapmak mümkündür ama gerekmez. Adı atamanın tek yolu üst sınıfın kurucusudur ve buna **`super`** anahtar sözcüğüyle erişilir. Yalnız `super` ve metot parantezleri yazılınca üst sınıfın kurucusu çağrılır. `Person`'ın kurucusu kişinin adını bekler, ad da parametre olarak elimizdedir: `super(name);`.

> **Hocanın vurgusu:** Bu çağrı bir seçenek değil, zorunluluktur. `super(name);` yazılınca hata kayboldu, yalnız "salary henüz kullanılmadı" uyarısı kaldı.

Üst sınıfın kurucusu çağrıldıktan sonra maaş atanabilir: `this.salary = salary;`. Hoca iki satırın yerini değiştirince Eclipse iki hata gösterdi: önce bir kurucu çağrılması gerektiği, sonra "Constructor call must be the first statement in a constructor". Yani bu ifade her zaman kurucunun **ilk** ifadesi olmalıdır.

> **Ek bilgi (derste anlatılmadı):** Derste kullanılan Java sürümü (Eclipse'te JavaSE-15) için bu kural geçerlidir. Java 25 ile gelen "esnek kurucu gövdeleri" özelliği, `super(...)` çağrısından önce nesneye (`this`) okuma amacıyla dokunmayan ifadelere ve sınıfın kendi alanlarına atamaya izin verir; ajanın Java 25 ile denediği, `this.salary = salary;` satırının `super(name);`'den önce yazıldığı kod derlendi. `super(...)` yine en fazla bir kez çağrılabilir.

Son olarak maaş için getter ve setter üretildi ve kullanılmama uyarısı da kayboldu.

### 8.3 Kodlama: Manager

`Manager` `Employee`'den türer: `public class Manager extends Employee`. `Employee`'deki hataya benzer biçimde doğrudan üst sınıfın, yani `Employee`'nin kurucusu çağrılmalıdır. Önce `private int bonus;` eklendi, ardından kurucu yazıldı. `super` ile ad ve maaş alan üst sınıf kurucusu çağrılır; müdür kurucusuna gelen parametreler olduğu gibi üst sınıf kurucusuna aktarılır (ekrandan, 01:10:00):

```java
public class Manager extends Employee {
    private int bonus;
    public Manager( String name, int salary ) {
        super(name, salary);
    }
}
```

Prim kurucuda atanmadı; bu, daha sonra ikinci bir kurucu eklenerek (kurucu aşırı yüklenerek) yapılacak. Prim için setter üretildi, ardından `getSalary()` yeniden tanımlandı, çünkü müdürün maaşı farklı hesaplanır: müdürün maaşı artı prim.

- `return salary + bonus;` yazılamaz: `salary` `Employee`'den devralınmıştır ama `private`'tır.
- `return getSalary() + bonus;` da çalışmaz. Derleyici hata vermez, ama bu sonsuz bir döngüdür: `getSalary` üzerine gelince 12. satırdaki aynı `getSalary` vurgulanır, yani metot kendi kendini durmadan çağırır ve sonunda bir istisna oluşur.
- Üst sınıftaki, yeniden tanımlanmamış sürüme erişmek gerekir. Bunun için yine `super` kullanılır, ama bu kez nokta ile: `super.getSalary()`, metodun `Employee` sınıfındaki asıl sürümünü çalıştırır. Prim eklenip döndürülür.

> **Ek bilgi (derste anlatılmadı):** Kendini koşulsuz çağıran metot teknik olarak sonsuz özyinelemedir; her çağrı yığına yeni bir çerçeve eklediği için Java'da program `StackOverflowError` ile sonlanır.

Slayttaki kaynak kod (ders notundaki sürüm, `nyp05` paketi; ekrandan, 01:20:00):

```java
package nyp05;

public class Manager extends Employee {
    private int bonus;

    public Manager( String name, int salary ) {
        super( name, salary );
        bonus = 0;
    }
    public void setBonus( int bonus ) {
        this.bonus = bonus;
    }
    public int getSalary( ) {
        return super.getSalary( ) + bonus;
    }
}
```

Slayttaki notlar: `super(name)` ve `super(salary)` yazarak hata yapmayın; görünürlük kurallarını hatırlayın, yalnızca `salary + bonus` yazılamaz.

### 8.4 Company sınıfı ve çalıştırma

Test kodu önceki bir paketten kopyalandı (ekrandan, 01:15:00). Notta kodda geçen kişi adları genel adlarla değiştirilmiştir:

```java
public class Company {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        Manager boss = new Manager( "Ayşe Yılmaz", 8000 );
        boss.setBonus( 2500 );
        staff[0] = boss;
        staff[1] = new Employee( "Ali Kaya", 7500 );
        staff[2] = new Employee( "Mehmet Demir", 7000 );
        for( Employee author : staff )
            System.out.println( author.getName() + " " + author.getSalary() );
    }
}
```

`Employee` türünden `staff` dizisi üç nesne alacağı için 3 kapasiteyle oluşturulur. Önce bir müdür nesnesi (`boss`) oluşturulur, ad ve maaş verilir, prim verilir ve diziye eklenir. Sonra iki çalışan oluşturulur; müdürden farklı olarak geçici bir nesne tanımlanmadan doğrudan diziye atanırlar. `for` döngüsünde her elemanın adı ve maaşı yazdırılır.

Beklenen sonuç: müdürün maaşı $8000 + 2500 = 10500$, diğerleri kendi maaşları (ekrandan, 01:25:00):

```text
Ayşe Yılmaz 10500
Ali Kaya 7500
Mehmet Demir 7000
```

Burada çok biçimlilik görülür: dizinin 0. elemanı gerçekte bir `Manager` nesnesidir; dizi `Employee` türünde olsa da `getSalary()` çağrısı en özelleşmiş sürümüyle, yani müdür olarak çalışır. Diğer iki nesne sıradan çalışan olarak davranır. Kod, adlar değiştirilerek ajan tarafından Java 25 ile çalıştırıldı ve aynı sayıları verdi.

## 9. super Anahtar Sözcüğünün Kuralları ve Soru-Cevap

`Manager` kurucusunda üst sınıf kurucusu ad ve maaş verilerek tek bir ifadeyle çağrılır. Bu ifade bölünmez: `super(name)` ve `super(salary)` diye iki satır yazılamaz, çünkü üst sınıfta iki parametreli tek bir kurucu vardır. `Employee`'ye ayrı ayrı iki kurucu eklense bile işe yaramaz: hocanın açıklamasıyla, nesne önce adla, sonra maaşla ilklendirilmeye çalışılırsa ikinci kurucu çağrısı ilkinden tamamen farklı bir nesne oluşturur, önceki nesne silinmek üzere işaretlenir ve ona erişilemez.

> **Hocanın vurgusu:** `super` kurucuda yalnız bir kez ve ilk ifade olarak kullanılabilir; istisnası yoktur. Ayrıca `super` yalnız bir düzey yukarı gider: `super.super` yazılamaz.

Bu noktada Türkçe soru-cevap yapıldı.

**Soru:** `super` dediğimizde yalnız bir üst katmana mı çıkabiliyoruz? **Cevap:** Evet. `Manager`'dan `super` ile yalnız `Employee`'ye erişilir; `Manager`'dan doğrudan `Person`'a erişmek söz konusu değildir. Adım adım gitmek zorundayız.

**Soru:** Üst sınıfın bir özelliğini çağırırken `super` yerine sınıfın adını yazabilir miyiz? **Cevap:** Hayır. Sınıf adı üzerinden yalnız statik metotlar çağrılır; "Employee'nin şu metodu" diye bir belirtim yapılamaz. Zaten Java ve diğer birçok modern nesneye yönelik dilde bir sınıfın yalnız bir ebeveyni olabilir; çoklu kalıtım desteklenmez. Başka bir atası olamayacağı için hangi atanın metodu olduğunu belirtmeye gerek yoktur.

**Soru:** `Manager`'ın içinde yeniden tanımlanmış metodu değil de `Employee`'deki `getSalary()`'yi başka bir yerden kullanabilir miyiz? **Cevap:** Evet. Bir metodun içinden yalnız `getSalary()` yazılırsa (örneğin `setBonus`'un içinden) yeniden tanımlanmış sürüme ulaşılır; Eclipse'te üzerine tıklayınca yeniden tanımlanmış sürüm vurgulanır. `super.getSalary()` yazılırsa üst sınıftaki sürüme ulaşılır.

Hoca bunu göstermek için `Manager`'a bir `bilgiYaz()` metodu ekledi ve `main` içinde `boss` oluşturulup primi verildikten sonra çağırdı (ekrandan, 01:25:00 ve 01:35:00):

```java
public void bilgiYaz() {
    System.out.println("Çalışan olarak maaşım: "+super.getSalary());
    System.out.println("Müdür olarak maaşım: "+getSalary());
    System.out.println("İnsan olarak ismim: "+super.getName());
}
```

Çıktının ilk iki satırı (ekrandan, 01:30:00):

```text
Çalışan olarak maaşım: 8000
Müdür olarak maaşım: 10500
```

Yani üst sınıfın `getSalary()` metoduna illa onun alt sınıfta yeniden tanımlanmış hâlinin içinden erişmek gerekmez; alt sınıfın herhangi bir yerinden erişilebilir. Üçüncü satır için hoca önce `super.super.getName()` yazdı; Eclipse ikinci `super` üzerinde hata verdi, yani `super` bir kez kullanılabilir. Hiyerarşide her zaman bir üst sınıfın üyelerine erişilir; o sınıfın adı da zaten `extends` yazılırken belirtilmiştir. `getName()` yeniden tanımlanmadığı için burada `super` kullanmanın pek anlamı yoktur, ama neyin yapılıp neyin yapılamayacağını gösterir. Düzeltilmiş satırın çıktısı `İnsan olarak ismim: Ayşe Yılmaz` biçimindedir (ekrandan, 01:50:00).

**Soru:** `super.super` yerine doğrudan en üstteki sınıfın adıyla, örneğin `Person.getName()` diye yazabilir miydik? **Cevap:** Hayır, çünkü bu statik metot kullanımı gibi olur; o sınıftan bir nesne oluşturulmadı.

## 10. Overloading ile Overriding ve Güçlü Tür Denetimi

> **Hocanın vurgusu:** Overloading ile overriding'i karıştırmayın.

- **Overriding** kalıtımla ilgilidir: devralınan bir metodun gövdesi değiştirilir. Bu örnekte `Employee`'nin `getSalary()` metodu `Manager`'da yeniden tanımlandı.
- **Overloading** kalıtım olmadan da yapılabilir: aynı adlı ama farklı parametre listeli birden çok metot yazılır.

Bir overloading örneği olarak `Manager`'a ikinci bir kurucu eklendi: müdür ad, maaş ve primle oluşturulmak istenirse önce üst sınıf kurucusu çağrılır, sonra prim atanır. Eclipse'te "Source > Generate Constructor using Fields" ile üretildi; üst sınıf kurucusunu çağırmama seçeneği devre dışıydı, IDE çağrıyı kendisi ekledi (ekrandan, 01:35:00):

```java
public Manager(String name, int salary, int bonus) {
    super(name, salary);
    this.bonus = bonus;
}
```

### 10.1 Neden geçici bir boss nesnesi oluşturuldu?

Çalışanlar diziye doğrudan eklendi, ama müdür önce geçici bir `boss` nesnesinde oluşturulup primi verildi, sonra diziye eklendi. Neden? Çünkü Java **güçlü tür denetimli (strongly typed)** bir dildir. Dizi `Employee` türündedir; ona bir müdür atansa ve çok biçimlilik geçerli olsa da bu referans üzerinden `Manager` sınıfına özgü bir metot çağrılamaz. Eclipse'te `staff[0].setBonus` yazılmak istendiğinde `setBonus` öneri listesinde çıkmaz, çünkü `Employee` sınıfında `setBonus` yoktur. Bu yüzden önce `Manager` nesnesi oluşturulup primi verilmeli, sonra diziye eklenmelidir; bu zorunludur.

İkinci kurucu eklenince ise müdür doğrudan diziye konabilir:

```java
staff[0] = new Manager( "Ayşe Yılmaz", 8000, 3000 );
```

Prim 3000 seçildi ki öncekiyle karışmasın. Bu durumda müdürün maaşı $8000 + 3000 = 11000$ olur.

> **Ders sonrası not:** Hoca sonucu açıklarken "8000 artı 8000" dedi; doğrusu $8000 + 3000 = 11000$'dir.

Üç parametreli kurucu yoksa ve iki parametreli kurucuyla müdür doğrudan diziye konursa primi vermenin yolu kalmaz, çünkü `Employee` türündeki referans üzerinden `setBonus` erişilebilir değildir.

## 11. Object Sınıfı ve toString Metodu

Java'da evrensel bir üst sınıf vardır: `java.lang` paketindeki **`Object`** sınıfı. Bu sınıf bütün sınıfların örtük üst sınıfıdır. Örneğin `Person` sınıfı hiçbir şeyi `extends` etmiyor gibi görünür, ama programcıya görünmeden `Object`'ten türer; `extends Object` yazılsa da yazılmasa da durum budur. Bu, Java sanal makinesinin yazılabilecek her türden sınıfı ve onlardan oluşturulan nesneleri yönetebilmesi (bellek yönetimi vb.) için kendiliğinden yapılır. Her türden nesnenin yönetimiyle ilgili temel işlemler `Object` sınıfında kodlanmıştır; yazdığınız her sınıf onun alt sınıfı olduğu için Java bunları düzgünce yönetebilir.

### 11.1 Yeniden tanımlanmamış toString

`Object` sınıfında tanımlı `toString()` metodu bir `String` döndürür. Yeniden tanımlanmamışsa nesneye ait bir özet (hash) fonksiyonunun sonucunu içerir. Hoca bunu göstermek için döngüdeki yazdırmanın başına `author.toString()` ekledi ve en sona `System.out.println(boss);` yazdı; döngünün ilk elemanı ile son satır aynı nesneye aittir (ekrandan, 01:40:00):

```text
hafta07.Manager@71dac704 ... 10500
hafta07.Employee@123772c4 ... 7500
hafta07.Employee@2d363fb3 ... 7000
hafta07.Manager@71dac704
```

`toString()` doğrudan çağrıldığında nesnenin türünün paket adını ve sınıf adını, bir `@` işaretini ve onaltılık bir sayıyı döndürür. İlk ve son satır aynı nesne referansına ait olduğu için sayıları aynıdır; iki farklı çalışanın sayıları ise farklıdır. Bu tür bir çıktı özellikle karmaşık veri yapılarında hangi nesnenin hangisi olduğunu ayırt etmek gibi hata ayıklama işleri için kullanılabilir, ama olağan kullanımda pek anlamlı değildir.

> **Ders sonrası not:** Hoca bu sayının bire bir bir özet fonksiyonunun sonucu olduğunu, iki nesnenin değeri aynıysa aynı nesne olduklarını ve değerlerin ardışık çalıştırmalarda değişmediğini söyledi. Doğrusu: bu sayı nesnenin `hashCode()` değerinin onaltılık yazımıdır; farklı nesnelerin değerlerinin farklı olması garanti edilmez (büyük olasılıkla nadiren çakışır), bu yüzden aynı değer aynı nesne olmanın kesin kanıtı değildir. Değerin çalıştırmadan çalıştırmaya aynı kalması da garanti değildir; ajanın aynı kodu çalıştırmasında farklı bir değer çıktı.

Son satırda `toString()` yazılmadığına dikkat edin: bir nesnenin metin karşılığı beklendiğinde `toString()` kendiliğinden çağrılır. `println` bir metin beklediği için sanal makine nesnenin `toString()` metodunu çalıştırır. `println(boss)` ile `println(boss.toString())` aynı sonucu verir.

### 11.2 toString'i yeniden tanımlamak

Şimdiye kadar tanıtım için `introduceSelf()` metodu kullanılıyordu; bundan sonra `toString()` yeniden tanımlanacak. `Employee` sınıfına şu metot eklendi; `name` doğrudan erişilebilir olmadığı için `getName()` kullanıldı:

```java
public String toString() {
    return getName() + " " + getSalary();
}
```

`toString()` `Employee`'de yeniden tanımlandı ama `Manager`'da tanımlanmadı. Döngüde yalnız nesne yazdırılınca çıktı şöyle oldu (ekrandan, 01:55:00):

```text
Ayşe Yılmaz 10500
Ali Kaya 7500
Mehmet Demir 7000
Ayşe Yılmaz 10500
```

`getName()` ve `getSalary()` çağıran bu `toString()` metodu `Manager` sınıfına değiştirilmeden kalıtımla geçti. Metot yukarıdan gelmesine rağmen içindeki `getSalary()` çağrısı yukarıdaki sürüme değil, müdürde yeniden tanımlanmış sürüme gider. Bu, çok biçimliliğin gücüdür. Kod ajan tarafından Java 25 ile çalıştırıldı ve aynı sonucu verdi.

Hoca C#'ta bu davranış için metodun başına bir işaret konması gerektiğini göstermek üzere Eclipse'te `getSalary()`'nin üstüne `@override` yazdı; Eclipse bu satırı hatalı olarak işaretledi (ekrandan, 01:55:00).

> **Ek bilgi (derste anlatılmadı):** Java'daki karşılık büyük `O` ile yazılan, isteğe bağlı `@Override` ek açıklamasıdır. Çok biçimlilik için gerekli değildir, ama yazılırsa derleyici metodun gerçekten bir üst sınıf metodunu yeniden tanımladığını denetler; örneğin metot adı yanlış yazılmışsa hata verir.

## 12. main Metodunun Sıralı Diyagramı

Ders, `Company.main` metodunun sıralı diyagramının (sequence diagram) Violet UML Editor ile birlikte çizilmesiyle bitti (ekrandan, 02:00:00). Diyagram şu adımlarla kuruldu:

- Bir kukla (dummy) nesne ve `:Company` yaşam çizgisi konur; kukla nesneden `main(...)` çağrısı yapılır.
- İlk iş `Employee` türünden `staff` dizisinin oluşturulmasıdır. Bunun için `staff:Employee[3]` adlı bir nesne yaşam çizgisi eklenir ve ona `new()` çağrısı çizilir; bu, dizinin ilklendirilmesi olarak anlaşılmalıdır.
- `Manager` türünden `boss` nesnesi için `boss:Manager` yaşam çizgisi eklenir ve kurucu çağrısı (`new("...", 8000)`) çizilir. Kurucuların içinde yalnız basit atamalar yapıldığı ve başka metot çağrılmadığı için kurucu hemen döner; dönüş oku çizilir.
- 8. satırdaki `setBonus(2500)` çağrısı `boss`'a çizilir ve dönüşü gösterilir.
- `boss` nesnesinin dizinin 0. gözüne eklenmesi için hocanın önerdiği kısa yol: ok `staff` dizisine gider ve üzerine `«add boss»` yazılır.
- İki çalışan nesnesi için `Employee` türünden iki yaşam çizgisi eklenir, kurucu çağrıları (ad ve maaşla) ve dönüş okları çizilir.
- `for` döngüsündeki `getName()` ve `getSalary()` mesajları diziye yönlendirildiği için `:Company`'den `staff`'a çizilir. Bu çağrılar bir kez değil, dizinin her elemanı için yapıldığından başlarına yıldız konur: `*getName()`, `*getSalary()`.
- Sonunda `main` metodu biter.

### 12.1 Stereotip

`«add boss»` yazmak için iki küçüktür ve iki büyüktür işaretine benzeyen `«` ve `»` karakterleri kullanılır; her biri tek bir karakterdir. Bu ikisi bir araya geldiğinde **stereotip** denir. Herhangi bir UML bileşeni varsayılan anlamının dışında kullanıldığında bu şekilde gösterilir. Burada normalde sıradan bir metot çağrısı oku olan öğeye yeni bir anlam verilmiştir: `boss` nesnesini diziye eklemek.

### 12.2 Ders notundaki çözümle karşılaştırma

Hocanın ders notundaki çözüm hemen hemen aynıdır. Farkı şudur: kodda çalışanlar için geçici nesne kullanılmasa da, doğrudan diziye atama yapılırken de bir tür geçici nesne oluşuyor gibi düşünülmüş; önce geçici nesne oluşturuluyor, sonra diziye ekleniyor, sonra diğer geçici nesne oluşturulup ekleniyor. Geri kalanı (yıldızlı `getName` ve `getSalary`) tamamen aynıdır. İki gösterim de kabul edilir. Derste çizilen gösterimde ayrı yaşam çizgisiyle gösterilen eleman zaten ilklendirilip eklenmiş sayılır, bu yüzden eklemeyi ayrıca göstermeye gerek yoktur.

> **Hocanın vurgusu:** Sıralı diyagram çizerken: (1) yaşam çizgileri arasında boşluk bırakın, (2) metot çağrıları arasında da biraz boşluk bırakın, (3) çizime çok yukarılardan başlamayın, (4) `for` döngüsünü simgeleyen yıldızları unutmayın.

## Örnek Sorular

### Soru 1: Gereksinim belgesinden sınıf modeli (ekrandan, 00:30:00)

Bir gereksinim belgesinden alıntı: "Hastaların adlarını, TC kimlik numaralarını, doğum tarihlerini ve cep telefonu numaralarını tutmalıyız. Bu bilgiler doktorlar için de saklanmalı. Ayrıca yasa gereği doktorların diploma numaralarının tutulması gerekir. Bir hastaya uygulanan tedavilerin kaydı da tutulmalıdır." Bu gereksinimler için UML sınıf modeli kurun.

**Çözüm (derste verildi):** Yanlış model, `Doctor`'u `Patient`'tan türetmektir; doktor hastanın tedavi dizisini gereksiz yere devralır ve "her doktor bir hastadır" denemez:

| Sınıf | Üye alanlar | İlişki |
|---|---|---|
| `Patient` | `- name, TCID, cellNr : String`, `- birth : Date`, `- treatments : Treatment[]` | `Treatment` ile 1 – * |
| `Doctor` (`Patient`'tan türer) | `- diplomaNr : String` | — |

Doğru model:

| Sınıf | Üye alanlar | İlişki |
|---|---|---|
| `Person` | `- name, TCID, cellNr : String`, `- birth : Date` | — |
| `Doctor` (`Person`'dan türer) | `- diplomaNr : String` | — |
| `Patient` (`Person`'dan türer) | `- treatments : Treatment[]` | `Treatment` ile 1 – * |
| `Treatment` | — | — |

IS-A testi: "her doktor bir kişidir", "her hasta bir kişidir" doğrudur.

### Soru 2: Renkli düğmeler (ekrandan, 00:25:00)

Müşteri, var olan gri `GUI Button` sınıfının kırmızı, sarı ve mor sürümlerini istiyor. Her renk için `GUI Button`'dan alt sınıf türetmek doğru mudur? Doğru model nedir?

**Çözüm (derste verildi):** Doğru değildir; her yeni renk yeni bir sınıf gerektirir ve üst sınıftaki bir hata her alt sınıfı etkiler. Değişen şey renk olduğundan `RGB` sınıfı (`- red, green, blue : int`) oluşturulur ve `GUI Button` bu sınıfla 1 – 1 sahiplik ilişkisi kurar (`- color : RGB`).

### Soru 3: Karışık dizide çok biçimlilik (ekrandan, 00:40:00)

`Person`, `Student`, `Employee` ve `Retired` sınıflarının hepsinde `introduceSelf()` metodu var (alt sınıflarda yeniden tanımlanmış). `Person` türünden bir dizide bu sınıfların hepsinden karışık nesneler varken dizinin her elemanı için `introduceSelf()` çalıştırılırsa ne olur? Bu durumda yeniden tanımlanan metodun üst sınıftaki sürümüne nasıl erişilir?

**Çözüm (derste verildi):** Çalışma zamanında her nesnenin gerçek türüne ait (en özelleşmiş) `introduceSelf()` sürümü çalışır; bu mekanizmaya çok biçimlilik denir. Üst sınıftaki sürüme alt sınıfın içinden `super.introduceSelf()` ile erişilir.

### Soru 4: Neden geçici nesne? (derste sözlü, 01:29:52)

`Company` sınıfında çalışanlar diziye doğrudan eklendi, ama müdür önce `boss` adlı geçici bir değişkende oluşturulup sonra eklendi. Neden?

**Çözüm (derste verildi):** Java güçlü tür denetimli bir dildir. Dizi `Employee` türünde olduğu için `staff[0].setBonus(...)` çağrılamaz; `Employee` sınıfında `setBonus` yoktur. Prim, `Manager` türündeki `boss` referansı üzerinden verilip nesne sonra diziye eklenmelidir. Ad, maaş ve prim alan ikinci bir kurucu varsa müdür doğrudan diziye konabilir.

### Soru 5: super ile ilgili sorular (derste sözlü, 01:20:12 – 01:26:07)

a) `super` ile kaç düzey yukarı çıkılabilir? b) `super` yerine üst sınıfın adı yazılabilir mi (örneğin `Employee.getSalary()` ya da `Person.getName()`)? c) `super.getSalary()` yalnız yeniden tanımlanan `getSalary()` metodunun içinden mi çağrılabilir?

**Çözüm (derste verildi):** a) Yalnız bir düzey; `super.super` yazılamaz. b) Hayır; sınıf adıyla çağırmak statik metot çağrısı anlamına gelir ve nesne üzerinden çalışmaz. Java'da tek kalıtım olduğu için hangi atanın kastedildiğini belirtmeye de gerek yoktur. c) Hayır; alt sınıfın herhangi bir metodundan (örneğin `bilgiYaz()`) çağrılabilir.

### Soru 6: Sıralı diyagram (ekrandan, 02:00:00)

`Company.main` metodu (müdürün oluşturulup prim verilmesi, diziye eklenmesi, iki çalışanın oluşturulup diziye eklenmesi, döngüde ad ve maaşların alınması) için sıralı diyagram çizin.

**Çözüm (derste verildi):** Yaşam çizgileri: kukla nesne, `:Company`, `staff:Employee[3]`, `boss:Manager` ve iki `Employee` nesnesi. Mesajlar sırasıyla: `main(...)`; `staff`'a `new()`; `boss`'a `new(ad, 8000)`; `boss`'a `setBonus(2500)`; `staff`'a `«add boss»`; iki çalışana kurucu çağrıları; `staff`'a `*getName()` ve `*getSalary()`. Her çağrının dönüş oku çizilir; `*` döngüyü gösterir.

## Dersin Toparlaması

Bu derste kalıtım ilişkisi ayrıntılı olarak işlendi: yeni sınıfın var olan sınıfın bütün üyelerini devralması, `private` ve `protected` üyelerin durumu, üyelerin reddedilememesi, `final` dışındaki metotların yeniden tanımlanabilmesi ve derin hiyerarşilerin yol açtığı kırılgan üst sınıf sorunu. Kalıtımın genelleme-özelleştirme ve IS-A ilişkisi olduğu, çocuğun ebeveynin yerine geçebildiği gösterildi; renkli düğme ve hasta-doktor örnekleriyle kalıtımın yanlış kullanımı ve IS-A testiyle doğrulama anlatıldı. Kalıtımın çalışma zamanında değiştirilemeyen sınıf düzeyi bir ilişki olduğu, açık bir genelleme-özelleştirme yoksa nesne düzeyi ilişkilerin tercih edilmesi gerektiği vurgulandı.

Uygulamada `Person` – `Employee` – `Manager` hiyerarşisi Eclipse'te kodlandı: `extends`, kurucunun ilk satırında zorunlu `super(...)` çağrısı, `super.getSalary()` ile üst sınıf sürümüne erişim, `super.super`'in olmaması, overloading ile overriding farkı ve güçlü tür denetiminin sonucu görüldü. Her sınıfın örtük üst sınıfı olan `Object` ve onun `toString()` metodu tanıtıldı; `toString()` yeniden tanımlanarak devralınan bir metodun içinde bile çok biçimliliğin çalıştığı gösterildi. Son olarak `main` metodunun sıralı diyagramı stereotip ve döngü yıldızlarıyla çizildi. Arayüzler (interface) ve soyut sınıflar sonraki konular olarak anıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
