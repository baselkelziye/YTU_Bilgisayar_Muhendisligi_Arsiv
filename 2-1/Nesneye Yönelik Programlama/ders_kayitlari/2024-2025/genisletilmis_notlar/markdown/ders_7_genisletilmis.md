# Ders 7 Genişletilmiş Notu: Kalıtım, protected, super, Override ve Soyut Sınıflar: Banka Hesabı Uygulaması

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kalıtım ve UML'deki Gösterimi
- 2. protected Erişim Belirteci
- 3. Problem: Banka Hesap Yönetim Sistemi
- 4. Hesap Sınıfı: Kurucular, Overloading ve this
- 5. paraYatir Metodu
- 6. Alt Sınıflar: extends ve super
- 7. BireyselHesap.paraCek: Koşullu Para Çekme
- 8. TicariHesap.paraCek: Kredi Limiti ile Eksi Bakiye
- 9. Override ve Overload Ayrımı
- 10. Main Sınıfında Deneme
- 11. Soyut Sınıflar ve Soyut Metotlar
- Örnek Sorular

## 1. Kalıtım ve UML'deki Gösterimi

Bu uygulama dersinin konusu kalıtımdır (inheritance): kalıtımın UML'de nasıl gösterildiği ve Java'da nasıl kodlandığı. Önceki derslerde sınıflar arasındaki bire bir ve bire çok ilişkiler görülmüştü. O ilişkilerde okun yönü ve çeşidi, uçtaki elmasın dolu ya da boş olması farklı anlamlar taşıyordu. Kalıtım ilişkisinin de kendine özgü bir oku vardır: ucu **içi boş üçgen** olan ok. Okun çıktığı sınıflar alt sınıflardır (subclass), üçgenin gösterdiği sınıf üst sınıftır (superclass) (ekrandan, 01:15:00).

Alt sınıf üst sınıfın üye alanlarını ve metotlarını kullanır. Bunun üstüne kendi üye alanlarını ve metotlarını da ekleyebilir. Hoca bunu klasik bir miras ilişkisine benzetti: çocuğa babasının her şeyi miras kalır, çocuk da bunun üstüne kendi malını mülkünü koyar.

Kalıtım ne zaman kullanılır? Genel bir sınıftan daha özel sınıflar oluşturmak gerektiğinde. Üst sınıfta bir metot verilir, ama alt sınıfta o metodun içi o sınıfa göre farklı doldurulmak istenebilir. Bir bankada bireysel hesap, ticari hesap gibi çeşitli hesaplar vardır ve para yatırma, para çekme gibi işlemler hesap türüne göre farklı olabilir. Bu yüzden bu örnekte bir kalıtım ilişkisi kurulur.

> **Ders sonrası not:** Hoca alt sınıfın üst sınıfın "bütün" üye alanlarına eriştiğini söyledi. Java'da alt sınıf üst sınıfın `private` alanlarını miras alır ama onlara doğrudan erişemez; bu yüzden aşağıda alanlar `protected` yapılıyor.

## 2. protected Erişim Belirteci

UML şemasında `Hesap` sınıfının `hesapNo` ve `bakiye` alanlarının başında `#` işareti vardır (ekrandan, 01:15:00). Bu, erişim belirtecinin `protected` olduğunu gösterir. Daha önce iki belirteç görülmüştü:

- `-` : `private`
- `+` : `public`
- `#` : `protected` (bu derste yeni)

`private` bir alana her zaman yalnız kendi sınıfından erişilir. Dışarıdan biri o alana ulaşmak isterse sınıfın public getter/setter metotlarını kullanır. Alanlar `protected` yapılırsa alt sınıf, getter/setter kullanmadan doğrudan erişir: alt sınıfta `getBakiye()`, `getHesapNo()` çağırmaya gerek kalmaz, `bakiye = ...`, `hesapNo = ...` diye doğrudan yazılabilir. Sınıflar arasında zaten bir kalıtım ilişkisi kurulduğu için bu erişim anlamlıdır.

`protected` paketlerde de etkilidir: aynı paketteki sınıflar, aralarında kalıtım ilişkisi olsun ya da olmasın, `protected` alanlara getter/setter kullanmadan erişebilir.

## 3. Problem: Banka Hesap Yönetim Sistemi

Derste çözülen soru bir Word belgesinde, UML şeması ve açıklama metniyle verildi (ekrandan, 01:30:00). Şema şöyledir (ekrandan, 01:40:00):

```text
Hesap
  # hesapNo: int
  # bakiye: double
  + Hesap(int, double)
  + Hesap(double)
  + paraYatir(double): void
  + paraCek(double): void
  + bilgiGoster(): void
        ^ (içi boş üçgen: kalıtım)
        |
   +----+-----------------------------+
   |                                  |
BireyselHesap                     TicariHesap
  - sifre: String                   - krediLimiti: double
  - gunlukCekimLimiti: double       + TicariHesap(double)
  - bugunCekilenMiktar: double      + paraCek(double): void
  + BireyselHesap(String, double)   + paraYatir(double): void
  + paraCek(double, String): void   + bilgiGoster(): void
  + paraYatir(double, String): void
  + gunlukLimitSifirla(): void
  + bilgiGoster(): void
```

Açıklama metninin karede okunan kısmı: "Bir banka için hesap yönetim sistemi geliştirilmesi istenmektedir. Sistem, tüm hesaplar için temel özellik ve işlemleri içeren bir **Hesap** sınıfı ile başlamalıdır. Bu sınıfta, hesap numarası (`hesapNo`), bakiye (`bakiye`), para yatırma (`paraYatir`) ve para çekme (`paraCek`) gibi ortak işlemler tanımlanmalıdır. Ayrıca, `bilgiGoster` metodu hesap numarası ve bakiye bilgilerini göstermelidir. Sistem, Bireysel Hesap ve Ticari Hesap olmak üzere iki farklı hesap türünü desteklemelidir. Her iki hesap türü de oluşturulurken "hesap no" bilgisinin olması gereklidir. Hesap numarası bilgisine ek olarak, Bireysel Hesaplar için "şifre" ve "günlük çekim limiti"; Ticari Hesaplar için "kredi limiti" verilerek hesaplar oluşturulmalıdır. **Bireysel Hesap**, `Hesap` sınıfından türetilerek günlük çekim limiti (`gunlukCekimLimiti`) ve gün içinde çekilen tutarı takip eden özellikler içermelidir. Şifre doğrulaması ile korunan bireysel hesaplar, günlük limiti aşan veya hatalı şifreyle yapılan çekim işlemlerini reddetmelidir. Öte yandan, **Ticari Hesap** kredi limiti (`krediLimiti`) ile negatif bakiye ..." (ekrandan, 01:30:00)

<!-- BELİRSİZ: Metnin devamı (ticari hesabın negatif bakiye kuralının tam ifadesi ve sonrası) karede görünmüyor. -->

Belgenin altında metotların kısa açıklamaları da vardır; bunlar karelerde görünmemektedir.

## 4. Hesap Sınıfı: Kurucular, Overloading ve this

Kod Eclipse'te bir paket içinde yazıldı. `Hesap` sınıfının üye alanları şemadaki `#` işaretine uygun olarak `protected` tanımlanır: bir `int hesapNo` ve bir `double bakiye`. Her hesabın bir numarası ve bir bakiyesi vardır.

### 4.1 Kurucu ve kurucu aşırı yüklemesi

Sınıf adıyla birebir aynı adı taşıyan metot kurucudur (constructor, yapıcı metot). Şemada iki kurucu vardır. Aynı adlı bir metot ya da kurucu farklı parametrelerle birden fazla kez yazılabilir; kurucuda buna **constructor overloading**, metotta **method overloading** denir. Kural şudur: parametrelerin sayısı, sırası ya da tipleri farklı olmalıdır. Örneğin biri iki, öbürü tek parametreli olabilir; ya da ikisi de iki parametreli olup biri `(int, double)`, öbürü `(double, double)` olabilir. Ama iki kez `Hesap(int, double)` yazılamaz. Böylece aynı adlı bir metot farklı parametreler için özelleştirilmiş olur; overloading bir çok biçimlilik (polymorphism) yaklaşımıdır.

Şemadaki `Hesap(double)` bir yazım hatasıdır. Doğrusu `Hesap(int)`'tir: hesap ya yalnız hesap numarasıyla ya da hesap numarası ve başlangıç bakiyesiyle açılır.

### 4.2 Boş kurucu

Bir sınıfa hiç kurucu yazılmazsa da nesne oluşturulabilir, metotları çalıştırılabilir. Ama parametreli kurucular yazıldıktan sonra `new Hesap()` diye parametresiz bir nesne oluşturup üye alanları sonradan atamak istenirse, parametre almayan boş bir kurucu da ayrıca yazılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Java derleyicisi parametresiz varsayılan kurucuyu yalnız sınıfta hiç kurucu yoksa kendiliğinden ekler. Herhangi bir kurucu yazıldığında bu varsayılan kurucu artık üretilmez.

### 4.3 this

Kurucuya dışarıdan bir parametre gelir ve bu parametre üye alanla aynı adı taşır. `this.hesapNo = hesapNo;` satırı "bu nesnenin `hesapNo` alanı, dışarıdan gönderilen `hesapNo` olsun" anlamındadır. Sınıfın metotları bu alanlar üzerinden çalışacağı için değer nesnenin alanına kaydedilir. Tek parametreli kurucuda bakiye dışarıdan gelmez, doğrudan sıfırlanır; burada `this` gerekmez, ama `this.bakiye` yazmak alanın sınıf değişkeni olduğunu gösterdiği için okunurluğu artırabilir. İki parametreli kurucuda bakiye de dışarıdan gelir ve `this.bakiye = bakiye;` ile kaydedilir.

```java
public class Hesap {
    protected int hesapNo;
    protected double bakiye;

    public Hesap(int hesapNo) {
        this.hesapNo = hesapNo;
        this.bakiye = 0;
    }

    public Hesap(int hesapNo, double bakiye) {
        this.hesapNo = hesapNo;
        this.bakiye = bakiye;
    }
}
```

## 5. paraYatir Metodu

Şemada `Hesap` sınıfının para yatırma, para çekme ve bilgi gösterme metotları vardır. `paraYatir(double)` metodunun parametresi yatırılacak tutardır. Metot bu tutarı bakiyeye ekler ve yeni bakiyeyi ekrana yazar. Yalnız bilgi mesajı yazdırdığı, bir değer döndürmediği için dönüş tipi `void`'dir.

Ek olarak bir denetim konur: kullanıcı −500 gibi eksi bir tutar ya da sıfır yatırmamalıdır. Tutar sıfırdan büyükse bakiye güncellenir ve "şu kadar tutar yatırıldı, yeni bakiye şu" yazılır; değilse geçersiz tutar mesajı ve yatırılmaya çalışılan tutar yazılır.

```java
public void paraYatir(double tutar) {
    if (tutar > 0) {
        bakiye = bakiye + tutar;
        System.out.println(tutar + " TL yatırıldı. Yeni bakiye: " + bakiye);
    } else
        System.out.println("Geçersiz tutar: " + tutar);
}
```

Başarılı yatırma mesajının biçimi konsol çıktısından alınmıştır (ekrandan, 02:15:00).

<!-- BELİRSİZ: Geçersiz tutar mesajının tam metni karede görünmüyor; altyazıda "geçersiz tutar yatırıldı" ve tutarın yazdırıldığı söyleniyor. -->

## 6. Alt Sınıflar: extends ve super

### 6.1 extends

`BireyselHesap` ve `TicariHesap` sınıfları oluşturulur. Kalıtım ilişkisi, sınıf adından sonra `extends` anahtar sözcüğü ve üst sınıfın adı yazılarak kurulur. "Extend" genişletmek demektir: alt sınıf hem üst sınıfı kullanır hem de ona bir şeyler ekler.

### 6.2 UML'de gizli kalan kurucu parametresi

Soruya göre bireysel hesap oluşturulurken üç bilgi gerekir: hesap numarası, şifre ve günlük çekim limiti. Oysa şemada `BireyselHesap(String, double)` görünür; yalnız şifre (`String`) ve günlük çekim limiti (`double`). Bunun nedeni `hesapNo` alanının üst sınıfta tanımlı olmasıdır. UML'de alt sınıfın kutusuna yalnız yeni alanlar yazılır ve üst sınıftan gelen parametre kurucuda gösterilmeyebilir.

> **Hocanın vurgusu:** Alt sınıfta yalnız iki alan görünmesi, kurucunun yalnız bu iki değişkenle kurulduğu anlamına gelmez. Soruda istendiği gibi üst sınıftan gelen alan da kurucuya eklenir. Bu, sınavda çok karıştırılan bir konudur.

`bugunCekilenMiktar` alanı kurucunun parametresi değildir; başka bir metotta (para çekmede) kullanılacaktır. Her üye alan için kurucu parametresi gerekmez.

### 6.3 BireyselHesap kurucusu

Alanlar `private` tanımlanır: `String sifre`, `double gunlukCekimLimiti`, `double bugunCekilenMiktar`. Kurucu `int hesapNo, String sifre, double gunlukCekimLimiti` alır. `hesapNo` bu sınıfta değil üst sınıfta olduğu için `super(hesapNo);` ile üst sınıfa verilir. Şifre ve günlük çekim limiti `this` ile kaydedilir. Başlangıçta bugün çekilen miktar sıfırdır (ekrandan, 01:35:00 ve 01:45:00).

```java
public class BireyselHesap extends Hesap {
    private String sifre;
    private double gunlukCekimLimiti;
    private double bugunCekilenMiktar;

    public BireyselHesap(int hesapNo, String sifre, double gunlukCekimLimiti) {
        super(hesapNo);
        this.sifre = sifre;
        this.gunlukCekimLimiti = gunlukCekimLimiti;
        this.bugunCekilenMiktar = 0;
    }
}
```

**Soru:** `bugunCekilenMiktar` için de `this` yazmak gerekir mi? **Cevap:** Gerekmez, çünkü dışarıdan aynı adlı bir parametre gelmiyor. `this` koyulabilir de koyulmayabilir de; okunurluk için, alanın sınıf değişkeni olduğunu belirtmek amacıyla kullanılabilir.

**Soru:** Kurucuda `hesapNo` için ayrıca bir atama yapılır mı? **Cevap:** Hayır. `super(hesapNo)` üst sınıftaki alanı kurar; alt sınıfta ayrıca bir eşitleme gerekmez.

> **Ders sonrası not:** Hoca `super(hesapNo)` için "hesapNo'yu üst sınıftan alıyorum" dedi. Bu satır aslında üst sınıfın `Hesap(int)` kurucusunu çağırır ve alanı üst sınıf kurucusu atar. `super(...)` çağrısı alt sınıf kurucusunun ilk deyimi olmak zorundadır.

### 6.4 TicariHesap kurucusu

Ticari hesabın da bir hesap numarası, ayrıca bir kredi limiti vardır. Ticari hesapta bakiye sıfırın altına düşebilecektir; hesap, kendisine tanınan kredi limitinden kullanabilir. Şemada yalnız `- krediLimiti: double` görünür, `hesapNo` yine üst sınıftan gelir. Kurucu Eclipse'in "Generate Constructor using Fields" seçeneğiyle oluşturuldu, sonra parametre listesine `int hesapNo` eklendi ve `super(hesapNo)` yazıldı (ekrandan, 01:50:00).

```java
public class TicariHesap extends Hesap {
    private double krediLimiti;

    public TicariHesap(int hesapNo, double krediLimiti) {
        super(hesapNo);
        this.krediLimiti = krediLimiti;
    }
}
```

## 7. BireyselHesap.paraCek: Koşullu Para Çekme

Bireysel hesap para çekerken iki bilgi verir: çekilecek tutar ve şifre (`paraCek(double, String)`). Metot sırayla şu denetimleri yapar:

- Şifre doğru mu?
- Tutar sıfırdan büyük mü?
- Bugün çekilen miktar ile bu tutarın toplamı günlük çekim limitini aşıyor mu?
- Tutar bakiyeyi aşıyor mu? Bakiye eksiye düşmemelidir.

Bütün koşullar sağlanırsa tutar bakiyeden çıkarılır, bugün çekilen miktara eklenir ve sonuç ekrana yazılır. Dönüş tipi yine `void`'dir.

Şifre bir `String` olduğu için `equals` metoduyla karşılaştırılır. `girilenSifre.equals(sifre)` iki metin birebir aynıysa, büyük/küçük harf de dahil, `true` döner. Burada yanlış şifre durumu yakalanmak istendiği için başına `!` konur: sonuç `false` ise "hatalı şifre" yazılır. Diğer koşullar `else if` zinciriyle eklenir (ekrandan, 01:45:00).

```java
public void paraCek(double tutar, String girilenSifre) {
    if (!girilenSifre.equals(sifre))
        System.out.println("hatalı şifre");
    else if (tutar <= 0)
        System.out.println("girilen tutar sıfırdan büyük olmalı");
    else if (bugunCekilenMiktar + tutar > gunlukCekimLimiti)
        System.out.println("günlük çekim limiti aşıldı");
    else if (tutar <= bakiye) {
        bakiye = bakiye - tutar;
        bugunCekilenMiktar = bugunCekilenMiktar + tutar;
        System.out.println(tutar + " TL çekildi.Bugün toplam çekim: "
                + bugunCekilenMiktar + " TL. Yeni bakiye: " + bakiye);
    } else
        System.out.println("yetersiz bakiye");
}
```

İlk üç dalın metinleri kareden, başarı mesajının biçimi konsol çıktısından alınmıştır (ekrandan, 01:45:00 ve 02:05:00). Son dalın metni ("yetersiz bakiye") altyazıdan alınmıştır. `bakiye` alanı `protected` olduğu için alt sınıfta doğrudan kullanılabildi.

> **Ek bilgi (derste anlatılmadı):** Java'da `==` iki `String` referansının aynı nesneyi gösterip göstermediğini karşılaştırır, içeriği değil. Bu yüzden metin içeriği `equals` ile karşılaştırılır; büyük/küçük harf ayrımı istenmiyorsa `equalsIgnoreCase` kullanılabilir.

## 8. TicariHesap.paraCek: Kredi Limiti ile Eksi Bakiye

Ticari hesapta `paraCek` yalnız tutar alır (`paraCek(double)`). Ticari hesapların bir kredi limiti vardır, bakiyeleri eksiye düşebilir. İki koşul denetlenir:

- Tutar sıfırdan büyük olmalıdır.
- Tutar bakiye ile kredi limitinin toplamından küçük ya da ona eşit olmalıdır. Eşitlik durumunda bütün hak kullanılmış olur.

Koşul sağlanırsa bakiye `bakiye - tutar` olur ve yeni bakiye yazılır; sağlanmazsa ya bakiye yetmiyordur ya da geçersiz (örneğin −500) bir tutar girilmiştir (ekrandan, 02:00:00).

```java
public void paraCek(double tutar) {
    if (tutar > 0 && tutar <= bakiye + krediLimiti) {
        bakiye -= tutar;
        System.out.println(tutar + " TL çekildi. Yeni bakiye: " + bakiye);
    } else
        System.out.println("yetersiz bakiye veya geçersiz tutar.");
}
```

**Soru:** Bakiye eksiye düşebilir mi? **Cevap:** Ticari hesapta evet, bakiye eksiye düşebilir. Yeter ki çekilen tutar bakiye ile kredi limitinin toplamını aşmasın.

### 8.1 Sayısal örnek: kredi limiti neden güncellenmiyor?

Hoca kredi limitinin sabit kalıp bakiyenin eksiye düşmesinin nasıl işlediğini bir örnekle anlattı:

- Verilen: bakiye 10 000, kredi limiti 5 000. Çekilebilecek en büyük tutar $10\,000 + 5\,000 = 15\,000$.
- 12 000 çekilmek isteniyor: $12\,000 \le 15\,000$, çekim yapılır. Yeni bakiye $10\,000 - 12\,000 = -2\,000$.
- Kredi limiti değişmez, 5 000 kalır. Kalan hak $-2\,000 + 5\,000 = 3\,000$.
- 3 000 daha çekilmek isteniyor: $3\,000 \le 3\,000$, çekim yapılır. Yeni bakiye $-5\,000$.
- Kalan hak $-5\,000 + 5\,000 = 0$; bundan sonra çekim yapılamaz.

Bakiye eksiye düştükçe toplam hak kendiliğinden azaldığı için kredi limitini ayrıca güncellemeye gerek kalmaz. Hoca bunun tek yöntem olmadığını, farklı bir mantıkla da kurulabileceğini belirtti; bu tasarımda kredi limiti pratiklik için sabit tutuldu.

## 9. Override ve Overload Ayrımı

Derste bir öğrenci, üst sınıftaki `paraCek` ile alt sınıflardaki `paraCek` metotlarının ilişkisini sordu. Bu örnekte `Hesap` sınıfında yalnız `paraYatir` doldurulmuştu, `paraCek` doldurulmamıştı.

Üst sınıfta yazılmış bir metot alt sınıfta aynı adla (ve aynı parametrelerle) yeniden yazılıp içi doldurulursa buna **override** denir: metodu ezip alt sınıfın ihtiyacına göre yeniden düzenlemek. Alt sınıf bir metodu hiç yazmazsa üst sınıftakini aynen kullanır. Bu örnekte `paraYatir` alt sınıflarda hiç yazılmayacak, doğrudan üst sınıftan alınacaktır.

**Soru:** Üst sınıfta şifresiz `paraCek(double)` varsa bireysel hesap şifresiz de para çekebilir mi? **Cevap:** Evet. Üst sınıfta şifresiz çekim tanımlıysa alt sınıf da onu kullanma hakkına sahiptir. Bireysel hesapta ayrıca şifreli `paraCek(double, String)` de vardır; aynı adlı ama farklı parametreli bu ikinci metot **overload** olur. Alt sınıfın üst sınıftaki aynı imzalı metodu kullanmaması isteniyorsa o metot alt sınıfta override edilip yeniden düzenlenmelidir.

Ders bittikten sonra bir öğrencinin sorusu üzerine `super` ile üst sınıf metodunun çağrılması da gösterildi: alt sınıfta `paraYatir` yeniden yazılır ve içinde `super.paraYatir(tutar)` çağrılırsa "burada da bir metot var ama yukarıdakini kullan" denmiş olur. Alt sınıfta `paraYatir` yazmaya aslında gerek yoktur, çünkü üst sınıfınki zaten kalıtımla gelir. Yine de yazılacaksa bu biçimde yazılabilir ya da içi özelleştirilerek düzenlenebilir.

> **Ek bilgi (derste anlatılmadı):** Override eden metodun başına `@Override` notu (annotation) yazmak iyi bir alışkanlıktır. Metot imzası üst sınıftakiyle yanlışlıkla farklı yazılırsa derleyici hata verir; not yazılmazsa bu durum fark edilmeden yeni bir overload'a dönüşebilir.

## 10. Main Sınıfında Deneme

`main` metodunu içeren bir `Main` sınıfı oluşturuldu (ekrandan, 02:05:00). Bireysel hesap hesap numarası 1001, şifre `"1234"` (şifre `String` olduğu için tırnak içinde) ve günlük limit 1000 ile oluşturuldu:

```java
BireyselHesap bireysel = new BireyselHesap(1001, "1234", 1000);

bireysel.paraYatir(2000);
bireysel.paraCek(1500, "1456");
bireysel.paraCek(1500, "1234");
bireysel.paraCek(1000, "1234");

TicariHesap ticari = new TicariHesap(2001, 5000);
ticari.paraYatir(10000);
ticari.paraCek(12000);
ticari.paraCek(5000);
```

`BireyselHesap` içinde `paraYatir` yazılmamıştır, ama `bireysel.` yazıldığında IDE önerilerinde görünür; çünkü `Hesap` sınıfında kodlanmıştır ve kalıtımla gelir. Ticari hesap için de aynısı geçerlidir. Konsol çıktısı şöyledir (ekrandan, 02:05:00 ve 02:15:00):

```text
2000.0 TL yatırıldı. Yeni bakiye: 2000.0
hatalı şifre
günlük çekim limiti aşıldı
1000.0 TL çekildi.Bugün toplam çekim: 1000.0 TL. Yeni bakiye: 1000.0
10000.0 TL yatırıldı. Yeni bakiye: 10000.0
12000.0 TL çekildi. Yeni bakiye: -2000.0
yetersiz bakiye veya geçersiz tutar.
```

Satırların açıklaması:

- Yanlış şifreyle (`"1456"`) çekim reddedilir.
- Şifre doğru ama 1500, günlük limit olan 1000'i aşar: $0 + 1500 > 1000$.
- 1000 çekilebilir: limit tam 1000'dir ve $1000 \le 2000$ bakiye. Yeni bakiye 1000, bugünkü toplam çekim 1000.
- Ticari hesapta 10 000 yatırılır, 12 000 çekilir; bakiye −2 000 olur.
- 5 000 çekilmek istenir: $-2\,000 + 5\,000 = 3\,000 < 5\,000$, kredi limiti aşıldığı için reddedilir.

Yukarıdaki sınıflar ve `main` ajan tarafından aynı çağrılarla çalıştırıldı; çıktı karedeki konsol çıktısıyla aynıdır.

Şemadaki `bilgiGoster()` metodu her sınıfın hesap numarası, bakiye gibi bilgilerini yazdırır; hoca bunu `toString`'in biçimlendirilmiş bir hâline benzetti. Bu metot derste kodlanmadı, paylaşılacak kodda yer alacağı söylendi. Şemadaki `gunlukLimitSifirla()` metodu da derste kodlanmadı. Para yatırma üst sınıftan aynen alındığı için alt sınıfların şemasındaki `paraYatir` satırlarına gerek olmadığı belirtildi.

## 11. Soyut Sınıflar ve Soyut Metotlar

### 11.1 Neden soyut sınıf?

Para yatırma her hesapta aynıdır, ama para çekmeyi her sınıf kendine göre farklı yapar: biri şifreyle, öbürü kredi limitiyle. Üst sınıfa da bir `paraCek` yazılıp içi doldurulabilir; bu örnekteki tasarımda `Hesap` sınıfından nesne üretmek de mümkündür.

Bazı tasarımlarda ise üst sınıftan hiç nesne üretmek gerekmez. Üst sınıf yalnız bir kalıp (template) olarak vardır; ortak üye alanlar alt sınıflarda tekrar tekrar yazılmasın diye oraya konmuştur, ama alt sınıflar her zaman kendine göre özelleşmek zorundadır. Bu durumda soyutlama (abstraction) kullanılır: üst sınıfta metot yalnız tanımlanır ve "bunu altta kendine göre kodla" denir.

> **Ders sonrası not:** Hoca `Hesap` sınıfındaki `paraCek` metodunun "bakiyeye istenen tutarı eklediğini" söyledi. Para çekmede tutar bakiyeden çıkarılır; ekleme para yatırmada yapılır.

### 11.2 Soyut metot ve soyut sınıf

Aynı örneğin soyut sürümü ayrı bir pakette gösterildi. `Hesap` sınıfındaki `paraCek` metodu gövdesiz yazılır: süslü parantez açılmaz, içi doldurulmaz. Böyle metoda soyut (abstract) metot denir:

```java
public abstract class Hesap {
    protected int hesapNo;
    protected double bakiye;
    // kurucular ve paraYatir aynı
    public abstract void paraCek(double tutar);
}
```

Sınıfın metotlarından biri soyutsa sınıf da soyut olmak zorundadır; `abstract class` dışında bir şey olarak tanımlanamaz. Soyut sınıfta soyut olmayan, gövdesi dolu (concrete) metotlar da bulunabilir; en az bir metodun soyut olması sınıfın soyut olması için yeterlidir.

> **Hocanın vurgusu:** Bir metodu üst sınıfta abstract yapmanın amacı, alt sınıfların o metodu gözden kaçırmamasıdır. Alt sınıflar onu mutlaka kendilerine uygun biçimde doldurmalı, override etmelidir.

Alt sınıfta bu metot doldurulmadan kaydedilirse Eclipse hata verir: sınıf, üst sınıftaki uygulanmamış soyut metodu uygulamak (implement etmek) zorundadır. Eclipse'te Source menüsündeki "Override/Implement Methods" seçeneği üst sınıfın metotlarını listeler. Soyut olan `paraCek` başında "A" işaretiyle görünür ve otomatik işaretlenmiştir, çünkü kesinlikle override edilmesi gerekir. `paraYatir` istenirse işaretlenip override edilebilir. Seçilen metotlar alt sınıfa başlarında `@Override` ile eklenir.

Soyut sürümdeki `BireyselHesap.paraCek(double, String)` metodu aynı mantıkla, daha açıklayıcı mesajlarla yazılmıştır (ekrandan, 02:15:00):

```java
public void paraCek(double tutar, String girilenSifre) {
    if (!girilenSifre.equals(sifre)) {
        System.out.println("Hatalı şifre! İşlem iptal edildi.");
    } else if (tutar <= 0) {
        System.out.println("Hatalı tutar! Girilen tutar pozitif ...");
    } else if (bugunCekilenMiktar + tutar > gunlukCekimLimiti) {
        System.out.println("Günlük çekim limiti aşıldı! Limit: ...");
    } else if (tutar <= bakiye) {
        bakiye -= tutar;
        bugunCekilenMiktar += tutar;
        System.out.println(tutar + " TL çekildi. Bugün toplam ç...");
    } else {
        System.out.println("Yetersiz bakiye.");
    }
}
```

<!-- BELİRSİZ: Soyut sürümdeki uzun mesajların sonu karede kesik ("...") görünüyor. Bu sürümde soyut paraCek(double) metodunun BireyselHesap'ta nasıl doldurulduğu karelerde görünmüyor. -->

> **Ek bilgi (derste anlatılmadı):** Soyut bir sınıftan `new` ile doğrudan nesne oluşturulamaz; `new Hesap(1)` derleme hatası verir. Ama soyut sınıf türünde değişken tanımlanabilir: `Hesap h = new TicariHesap(2001, 5000);` geçerlidir ve `h.paraCek(...)` çağrısı çalışma anında alt sınıfın metodunu çalıştırır.

## Örnek Sorular

### Soru 1: Banka hesap yönetim sistemi (ekrandan, 01:30:00 ve 01:40:00)

Bölüm 3'teki UML şemasına ve açıklamaya göre `Hesap`, `BireyselHesap` ve `TicariHesap` sınıflarını yazınız. Her iki hesap türü oluşturulurken hesap numarası verilmelidir; bireysel hesap ayrıca şifre ve günlük çekim limitiyle, ticari hesap kredi limitiyle oluşturulur. Bireysel hesap hatalı şifreyle ya da günlük limiti aşan çekimleri reddetmelidir; ticari hesap kredi limiti kadar eksi bakiyeye izin vermelidir.

> **Çözüm (derste verildi):** Bölüm 4-8'deki kodlar. Kurucular üst sınıftan gelen `hesapNo` parametresini de alır ve `super(hesapNo)` çağırır. `bilgiGoster()` ve `gunlukLimitSifirla()` derste yazılmadı.

### Soru 2: Main çıktısı (ekrandan, 02:05:00)

`new BireyselHesap(1001, "1234", 1000)` nesnesi için sırasıyla `paraYatir(2000)`, `paraCek(1500, "1456")`, `paraCek(1500, "1234")`, `paraCek(1000, "1234")`; `new TicariHesap(2001, 5000)` nesnesi için `paraYatir(10000)`, `paraCek(12000)`, `paraCek(5000)` çağrılırsa ekranda ne yazar?

> **Çözüm (derste verildi):** Bölüm 10'daki konsol çıktısı. Bireysel hesapta sırasıyla yatırma, hatalı şifre, günlük limit aşımı ve başarılı çekim (bakiye 1000); ticari hesapta yatırma, −2 000'e inen çekim ve kredi limiti aşıldığı için reddedilen çekim.

### Soru 3: Kredi limiti hesabı (derste sözlü, 01:58:29)

Bakiyesi 10 000, kredi limiti 5 000 olan ticari hesaptan önce 12 000, sonra 3 000 çekilmek isteniyor. Çekimler yapılabilir mi, bakiye ve kalan hak ne olur?

> **Çözüm (derste verildi):** İlk çekimde $12\,000 \le 15\,000$; bakiye −2 000, kalan hak 3 000. İkinci çekimde $3\,000 \le 3\,000$; bakiye −5 000, kalan hak 0. Kredi limiti 5 000 olarak sabit kalır.

### Soru 4: Abstract sınıf kuralı (derste sözlü, 02:13:44)

Bir sınıfta abstract metot varsa sınıf abstract olmak zorunda mıdır? Abstract sınıfta abstract olmayan metot bulunabilir mi?

> **Çözüm (derste verildi):** Bir sınıfta en az bir metot abstract yazılmışsa sınıf mutlaka abstract olmalıdır. Abstract sınıfta gövdesi dolu (concrete) metotlar da bulunabilir.

## Dersin Toparlaması

Bu uygulamada bir banka hesap sistemi üzerinden kalıtımın UML gösterimi ve Java kodlaması işlendi. İçi boş üçgenli kalıtım oku, `#` ile gösterilen `protected` belirteci, kurucu aşırı yüklemesi ve `this` ile `Hesap` üst sınıfı yazıldı. `extends` ile türetilen `BireyselHesap` ve `TicariHesap` sınıflarında üst sınıftan gelen `hesapNo`, UML'de görünmese de kurucuya eklenip `super(hesapNo)` ile üst sınıfa verildi. Bireysel hesapta şifre, tutar, günlük limit ve bakiye denetimli; ticari hesapta `bakiye + krediLimiti` sınırlı para çekme kodlandı ve `main` içinde denendi. Kalıtımla gelen `paraYatir` alt sınıflarda yazılmadan kullanıldı.

Son bölümde override ile overload ayrıldı, `super.metot()` ile üst sınıf metodunun çağrılması gösterildi. Üst sınıftaki `paraCek` metodu gövdesiz `abstract` yapılınca sınıfın da `abstract` olması gerektiği ve alt sınıfların bu metodu doldurmak zorunda olduğu görüldü. Bu, soyut sınıflar ve çok biçimlilik konularına bir giriş niteliğindedir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
