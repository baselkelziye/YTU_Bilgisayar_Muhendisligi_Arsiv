# Ders 6 Çalışma Özeti

## Genel Konular

- Kalıtım (inheritance) ilişkisinin tanımı
  - Kalıtım, var olan bir sınıfı temel alarak yeni bir sınıf oluşturma yoludur. Gerçek dünyadaki genetik aktarıma benzer: yeni sınıf, eski sınıfın bütün üyelerini (üye alanlar ve üye metotlar) devralır.
  - UML sınıf diyagramında düz bir çizgi ve ucu kapalı, içi boş (beyaz) üçgen ok ile gösterilir. Ok yeni sınıftan başlar, var olan sınıfta biter. İlişki her zaman tek yönlüdür ve tamamen sınıf düzeyindedir.
  - Terimler: ebeveyn sınıf / çocuk sınıf (parent / child), üst sınıf / alt sınıf (superclass / subclass), temel sınıf / türetilmiş sınıf (base / derived). Geleneksel olarak üst sınıf yukarıya, alt sınıf aşağıya çizilir.
- Kalıtımın işleyişi ve görünürlük
  - Üst sınıfın her üyesi alt sınıfa aktarılır, ama alt sınıf devraldığı `private` üyelere doğrudan erişemez; bunun için `public` getter ve setter metotları gerekir.
  - `protected` üyeler alt sınıflar için `public`, diğer sınıflar için `private` gibi davranır.
- Kalıtım kuralları (ekrandan, 00:10:00 ve 00:15:00)
  - Alt sınıf, üst sınıftan gelen bir üyeyi reddedemez. Türkçede "miras" değil "kalıtım" denmesinin nedeni budur: hukuki mirası reddedebilirsiniz, genetik özellikleri reddedemezsiniz.
  - Devralınan metodun gövdesi değiştirilebilir; buna **overriding** (yeniden tanımlama, geçersiz kılma) denir. İstisna: `final` metotlar alt sınıfta yeniden tanımlanamaz.
  - Alt sınıfa yeni üyeler eklenebilir.
  - Bir alt sınıf başka sınıfların ebeveyni olabilir; böylece kalıtım hiyerarşisi (kalıtım ağacı) oluşur. Slayttaki örnek: `Person` altında `Student`, `Employee`, `Retired`; `Employee` altında `Director` ve `PartTime`.
  - Ağaç çok derin yapılmamalıdır; aksi hâlde **kırılgan üst sınıf (fragile superclass)** sorunu çıkar: en üstteki sınıfta yapılan bir değişiklik bütün alt sınıflara yayılır ve önceden doğru çalışan metotları bozabilir. Slayttaki benzetme: kökü çürük ağaç rüzgârda kolayca devrilir.
- Kalıtımın etkileri (ekrandan, 00:20:00)
  - Genelleme-özelleştirme (generalization-specialization) ilişkisi: çocuk, ebeveyninin özelleşmiş ve daha yetenekli hâlidir; ebeveyn, çocuklarının daha az üyeli genel hâlidir.
  - Yerine geçebilirlik (substitutability): ebeveyn beklenen her yerde çocuk kullanılabilir. Bu yüzden kalıtıma **IS-A** ilişkisi de denir.
  - Örnekler: `Car` altında `StationWagon`, `Racing`, `Jeep`; `Printer` altında `DotMatrix`, `Laser`, `InkJet`. "Her yarış arabası bir arabadır", "her lazer yazıcı bir yazıcıdır".
- Kalıtımın yanlış kullanımı
  - Renkli düğme örneği (ekrandan, 00:25:00): `GUI Button` sınıfından `Red`, `Yellow`, `Purple` alt sınıfları türetmek yanlıştır; her renk için yeni sınıf yüzlerce sınıfa ve bakım kâbusuna yol açar. Doğru model: değişen şey renk olduğu için bir `RGB` sınıfı (`red, green, blue : int`) oluşturup `GUI Button` ile 1-1 sahiplik ilişkisi (`color : RGB`) kurmaktır.
  - Hasta-doktor örneği (ekrandan, 00:30:00): `Doctor` sınıfını `Patient`'tan türetmek yanlıştır, çünkü doktor hastanın tedavi dizisini (`treatments : Treatment[]`) ve ilgili metotları gereksiz yere devralır. Doğru model: ortak alanları (`name, TCID, cellNr : String`, `birth : Date`) taşıyan bir `Person` sınıfı oluşturmak, `Doctor`'a `diplomaNr`, `Patient`'a `treatments` eklemektir.
  - Doğrulama yöntemi: IS-A testi. "Her doktor bir hastadır" yanlıştır; "her doktor bir kişidir" ve "her hasta bir kişidir" doğrudur.
- Kalıtım ilişkisinin değerlendirilmesi (ekrandan, 00:35:00)
  - Kalıtım çalışma zamanında değiştirilemeyen sınıf düzeyi bir ilişkidir; değiştirmenin tek yolu kaynak kodu değiştirmektir. Oysa bir galeriye araba eklenip çıkarılabilir (nesne düzeyi ilişki).
  - Deneyimli modelleyiciler kalıtımı yalnız açık bir genelleme-özelleştirme ilişkisi varsa seçer; aksi hâlde ilişkilendirme (association), bileşim (composition) ya da birleştirme (aggregation) kullanılır. Arayüz (interface) gerçekleştirme de bir seçenektir (ileride işlenecek).
  - Kalıtımın doğru kullanımı her tasarım kalıbının (design pattern) önemli bir parçasıdır.
- Çok biçimlilik (polymorphism) ve overriding (ekrandan, 00:40:00)
  - `Person` sınıfında `introduceSelf(): String` metodu, `Student`, `Employee` ve `Retired` alt sınıflarında yeniden tanımlanır (öğrenci okulunu ve bölümünü, çalışan iş yerini ve görevini de söyler).
  - `Person` türünden bir dizide karışık nesneler varken her eleman için `introduceSelf()` çağrılırsa çalışma zamanında her nesnenin kendi (en özelleşmiş) sürümü çalışır. Bu mekanizmaya çok biçimlilik denir (poly: çok, morph: biçim).
  - Java'da çok biçimlilik varsayılan olarak açıktır.
  - Yeniden tanımlanan metodun üst sınıftaki eski sürümüne `super` ile erişilir.
- Örnek: `Person` – `Employee` – `Manager` ve `Company` (ekrandan, 00:45:00)
  - `Person`: `- name : String`, `+ Person(String)`, `+ getName(): String`.
  - `Employee`: `- salary : int`, `+ Employee(name: String, salary: int)`, `+ getSalary(): int`, `+ setSalary(int)`.
  - `Manager`: `- bonus : int`, `+ Manager(name: String, salary: int)`, `+ setBonus(int)`, `+ getSalary(): int`. Müdürün maaşı maaş artı primdir, bu yüzden `getBonus` gerekmez.
  - `Company`: `+ main(String[])`; `Employee` türünden 3 elemanlı bir diziye bir müdür ve iki çalışan koyar, adlarını ve maaşlarını yazdırır.
- `super` anahtar sözcüğü
  - Java'da kalıtım `extends` ile yazılır: `public class Employee extends Person`.
  - `super(...)` üst sınıfın kurucusunu çağırır. Üst sınıfta yalnız parametreli kurucu varsa bu çağrı zorunludur ve kurucunun **ilk** satırı olmalıdır; Eclipse aksi hâlde "Constructor call must be the first statement in a constructor" hatası verir.
  - `super.getSalary()` metodun yeniden tanımlanmamış, üst sınıftaki sürümünü çalıştırır. `return getSalary() + bonus;` yazmak metodu kendi kendini sonsuza dek çağırtır.
  - `super` yalnız bir kez ve yalnız bir üst düzey için kullanılır: `super.super` yazılamaz. `super(name)` ve `super(salary)` diye iki ayrı çağrı yazılamaz; tek çağrı `super(name, salary)` olmalıdır (ekrandan, 01:20:00).
  - `super.getSalary()` yalnız yeniden tanımlanan metodun içinden değil, alt sınıfın herhangi bir metodundan çağrılabilir (`bilgiYaz` örneği, ekrandan, 01:25:00).
- Polimorfizmin gözlenmesi
  - `staff[0]` aslında bir `Manager` nesnesidir; dizi `Employee` türünde olduğu hâlde `getSalary()` çağrısı müdür sürümünü çalıştırır ve 8000 + 2500 = 10500 yazdırır (ekrandan, 01:30:00).
- Overloading ile overriding farkı
  - Overriding kalıtımla ilgilidir: devralınan metodun gövdesi değiştirilir.
  - Overloading kalıtım gerektirmez: aynı adlı, farklı parametre listeli birden çok metot (ya da kurucu) yazılır. Örnek: `Manager(String name, int salary, int bonus)` ikinci kurucusu (ekrandan, 01:35:00).
- Güçlü tür denetimi ve geçici nesne
  - `Employee` türündeki dizi referansı üzerinden `staff[0].setBonus(...)` çağrılamaz, çünkü `Employee` sınıfında `setBonus` yoktur. Bu yüzden müdür önce `Manager` türünde geçici bir değişkende (`boss`) oluşturulup primi verilir, sonra diziye eklenir. Üç parametreli kurucu varsa doğrudan `staff[0] = new Manager(..., ..., 3000);` yazılabilir.
- `Object` sınıfı ve `toString`
  - `java.lang.Object` bütün sınıfların örtük üst sınıfıdır; `extends` yazılmasa da her sınıf `Object`'ten türer. Nesne yönetimiyle ilgili temel işlemler bu sınıftadır.
  - `toString()` yeniden tanımlanmamışsa `paket.SınıfAdı@onaltılıSayı` biçiminde bir metin döndürür (örnek çıktı: `hafta07.Manager@71dac704`, ekrandan, 01:40:00). Aynı nesneye ait referanslar aynı değeri verir; bu çıktı hata ayıklamada işe yarar.
  - Bir nesnenin metin karşılığı beklendiğinde (örneğin `println` içinde) `toString()` kendiliğinden çağrılır.
  - `Employee` içinde `toString()` yeniden tanımlanıp `getName() + " " + getSalary()` döndürülünce `Manager` bu metodu değiştirmeden devralır; yine de çağrıda `getSalary()`'nin müdür sürümü çalışır (çok biçimliliğin gücü).
- `main` metodunun sıralı diyagramı (Violet UML Editor ile, ekrandan, 02:00:00)
  - Yaşam çizgileri: bir kukla (dummy) nesne, `:Company`, `staff:Employee[3]`, `boss:Manager` ve iki çalışan nesnesi.
  - Dizinin ilklendirilmesi `new()` çağrısıyla, nesnelerin oluşturulması kurucu çağrılarıyla gösterilir; her çağrının dönüş oku çizilir.
  - Nesnenin diziye eklenmesi `«add boss»` gibi bir **stereotip** ile gösterilir. `«` ve `»` işaretleri, bir UML öğesinin varsayılan anlamının dışında kullanıldığını belirtir.
  - Döngü içindeki `getName()` ve `getSalary()` çağrıları diziye yönlendirilir ve döngüyü göstermek için başlarına `*` konur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Alt sınıf üst sınıftan gelen üyeyi reddedemez; yalnız metot gövdesini değiştirebilir (overriding), `final` metotlar hariç.
  - Hocanın benzetmesi: insan genetik olarak aldığı göz rengini reddedemez, ama renkli lens takarak dışarıdan değiştirebilir; renkli lens overriding'e karşılık gelir.
- Kalıtım ağacını derin yapmayın.
  - Kırılgan üst sınıf sorunu: kökteki değişiklik bütün hiyerarşiye yayılır.
- Kalıtımı akıllıca, az ve dikkatli kullanın.
  - "Elinde çekiç olan her şeyi çivi olarak görür." Değişen şey bir özellikse (renk gibi) kalıtım yerine sahiplik ilişkisi kurun.
  - Kararı IS-A testiyle doğrulayın; gereksinim belgesinde geçmeyen bir `Person` sınıfı, kalıtımın işleyişi yüzünden doğru model için gerekebilir.
  - Hasta-doktor örneği sınav sorusu gibi de düşünülebilir.
- `super(...)` çağrısı kurucunun ilk satırıdır ve zorunludur; tek bir çağrıdır, bölünemez; `super.super` yoktur.
- Overloading ile overriding karıştırılmamalıdır.
- Sıralı diyagramda dikkat edilecekler
  - Yaşam çizgileri arasında ve metot çağrıları arasında boşluk bırakın.
  - Çizime çok yukarıdan başlamayın.
  - Döngüyü gösteren yıldızları (`*`) unutmayın.
- Yazılım geliştirici olmak isteyenler nesneye yönelik programlamadan sonra tasarım kalıplarını mutlaka çalışmalıdır.

## Kısa Tekrar Notları

- Kalıtım: yeni sınıf var olan sınıfın bütün üyelerini devralır; UML'de içi boş üçgen ok, ok yeni sınıftan eskiye.
- `private` üyeler devralınır ama doğrudan erişilemez; `protected` alt sınıflara açık, diğerlerine kapalıdır.
- Overriding: devralınan metodun gövdesini değiştirmek; `final` metot değiştirilemez.
- Kalıtım = genelleme-özelleştirme = IS-A; çocuk, ebeveynin beklendiği her yerde kullanılabilir.
- Kalıtım sınıf düzeyidir, çalışma zamanında değişmez; şüphede kalınca ilişkilendirme, bileşim, birleştirme tercih edilir.
- Çok biçimlilik: üst sınıf türündeki referans üzerinden çağrılan metot, nesnenin gerçek türündeki sürümüyle çalışır; Java'da varsayılan olarak açıktır.
- `super(...)`: üst sınıf kurucusu, ilk satır, tek çağrı. `super.metot()`: üst sınıftaki sürüm. `super.super` yok.
- Overloading: aynı ad, farklı parametre listesi; kalıtım gerektirmez.
- Üst sınıf türündeki referansla yalnız üst sınıfta tanımlı metotlar çağrılabilir (güçlü tür denetimi).
- `Object` her sınıfın örtük üst sınıfıdır; `toString()` yeniden tanımlanmazsa `paket.Sınıf@hex` döndürür ve metin beklenen yerde kendiliğinden çağrılır.
- Sıralı diyagramda stereotip `«...»` öğenin farklı anlamda kullanıldığını, `*` ise döngüyü gösterir.

## Detaylı Açıklamalar

- Kalıtım, nesneye yönelik modellemede gerçek dünyadaki nesneler arasındaki "özelleşme" ilişkisini koda taşır. Yeni sınıf, eski sınıfın her üyesini alır ve üstüne yenilerini ekleyebilir; bu yüzden çocuk sınıf ebeveyninden daha yeteneklidir ve ebeveynin beklendiği her yerde kullanılabilir. Bu yerine geçebilirlik, çok biçimliliğin temelidir: `Employee[] staff` dizisine bir `Manager` nesnesi konabilir ve `staff[0].getSalary()` çağrısı müdürün yeniden tanımladığı sürümü çalıştırır.
- Kalıtımın yanlış kullanımına derste iki örnek verildi. İlkinde müşteri kurumsal renklerde düğmeler istiyor; her renk için `GUI Button`'dan alt sınıf türetmek, başka müşterilerin başka renkleri yüzünden yüzlerce sınıfa ve üst sınıftaki her hatanın her yerde düzeltilmesine yol açar. Değişen şey yalnız renk olduğundan, kırmızı, yeşil ve mavi bileşenleri 0–255 arasında tutan bir `RGB` sınıfı (yaklaşık 16 milyon renk) yazılır ve düğme bu nesneye sahip olur; çizim sırasında sistemden bu renkte bir fırça istenir. İkincisinde gereksinim belgesinin ilk iki cümlesine bakıp `Doctor`'u `Patient`'tan türetmek, üçüncü cümleyle gelen tedavi kayıtlarını doktora da taşır. Doğrusu, ortak alanları bir `Person` sınıfına koymak ve her alt sınıfa yalnız kendine özgü alanı eklemektir.
- `Person` – `Employee` – `Manager` örneğinde `Employee` kurucusu `name` alanına doğrudan erişemez (alan `private`'tır ve setter yoktur). Alanı `protected` yapmak gerekmez; doğru yol `super(name);` ile üst sınıfın kurucusunu çağırmaktır. Bu satırın kurucudaki ilk ifade olması zorunludur. `Manager` da aynı biçimde `super(name, salary);` çağırır. `getSalary()` müdürde yeniden tanımlanırken `salary + bonus` yazılamaz (alan `private`), `getSalary() + bonus` ise metodu kendini çağıran sonsuz bir özyinelemeye sokar; doğrusu `super.getSalary() + bonus`'tur.

```java
public class Manager extends Employee {
    private int bonus;
    public Manager( String name, int salary ) {
        super(name, salary);
    }
    public void setBonus(int bonus) {
        this.bonus = bonus;
    }
    public int getSalary() {
        return super.getSalary() + bonus;
    }
}
```

- (ekrandan, 01:10:00 ve 01:25:00) Testte müdür 8000 maaş ve 2500 primle, iki çalışan 7500 ve 7000 maaşla oluşturuldu; döngü çıktısı müdür için 10500, çalışanlar için 7500 ve 7000 oldu. `bilgiYaz()` metodu aynı nesnede `super.getSalary()` ile 8000, `getSalary()` ile 10500 yazdırarak iki sürüme de erişilebildiğini gösterdi. Kod, örnek adlar genel adlarla değiştirilerek ajan tarafından Java 25 ile çalıştırıldı ve aynı sayıları verdi.
- `toString()` örneğinde hoca önce yeniden tanımlanmamış `toString()`'in `hafta07.Manager@71dac704` gibi bir çıktı verdiğini, döngüdeki `staff[0]` ile en sondaki `boss` için aynı değerin çıktığını gösterdi. Ardından `Employee` içinde `toString()` yeniden tanımlandı; `Manager`'da tanımlanmadığı hâlde müdürün satırında 10500 çıktı, çünkü devralınan `toString()` içindeki `getSalary()` çağrısı da çok biçimli çalışır.
- Ders sonrası not: Hoca `toString()`'in döndürdüğü onaltılı sayıyı bire bir bir özet (hash) fonksiyonunun sonucu olarak anlattı ve iki nesnenin değeri aynıysa aynı nesne olduklarını söyledi. Doğrusu: bu sayı `hashCode()` değeridir; farklı nesnelerin değerinin farklı olması garanti edilmez (büyük olasılıkla nadiren çakışır), bu yüzden aynı değer aynı nesne olmanın kesin kanıtı değildir. Değerin ardışık çalıştırmalarda aynı kalması da garanti değildir.
- Ders sonrası not: Hoca C#'ta çok biçimliliğin varsayılan olarak kapalı olduğunu ve her metodun başına bir "override" etiketi eklemek gerektiğini söyledi. C#'ta metotlar varsayılan olarak sanal değildir; üst sınıfta `virtual`, alt sınıfta `override` anahtar sözcükleri kullanılır (etiket değil, anahtar sözcüktür). Java'daki karşılığı isteğe bağlı `@Override` ek açıklamasıdır; küçük harfli `@override` derleme hatası verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
