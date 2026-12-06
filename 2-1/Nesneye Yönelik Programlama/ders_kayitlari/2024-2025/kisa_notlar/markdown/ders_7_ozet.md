# Ders 7 Çalışma Özeti

## Genel Konular

- Kalıtımın (inheritance) UML'de gösterimi
  - Kalıtım ilişkisi alt sınıftan üst sınıfa çizilen, ucu içi boş üçgen olan okla gösterilir. Ok üst sınıfı (superclass) gösterir; alttaki sınıflar alt sınıflardır (subclass).
  - Bu uygulamadaki şemada `Hesap` üst sınıf, `BireyselHesap` ve `TicariHesap` alt sınıflardır (ekrandan, 01:15:00).
  - Alt sınıf üst sınıfın üye alanlarını ve metotlarını kullanır, bunlara kendi üye alanlarını ve metotlarını ekler. Hoca bunu çocuğa kalan mirasa benzetti: çocuk babasından kalanı alır, üstüne kendi malını koyar.
  - Kalıtım, genel bir sınıftan daha özel sınıflar türetmek gerektiğinde kullanılır. Bir bankada bireysel ve ticari hesap gibi farklı hesap türleri vardır ve para çekme gibi işlemler her türde farklı çalışır.
- `protected` erişim belirteci
  - UML'de `-` private, `+` public, `#` protected demektir. `Hesap` sınıfındaki `# hesapNo: int` ve `# bakiye: double` alanları protected'dır (ekrandan, 01:15:00).
  - Private alan yalnız kendi sınıfında erişilebilir; dışarıdan getter/setter ile okunur. Protected alana alt sınıf getter/setter kullanmadan doğrudan erişir: `bakiye = bakiye - tutar;` gibi.
  - Java'da protected alanlara aynı paketteki sınıflar da, aralarında kalıtım olsun olmasın, doğrudan erişebilir.
- Kurucular ve kurucu aşırı yüklemesi (constructor overloading)
  - Sınıf adıyla aynı adı taşıyan metot kurucudur (constructor). `Hesap` sınıfında iki kurucu vardır: yalnız hesap numarasıyla ve hesap numarası ile başlangıç bakiyesiyle.
  - Aynı adlı metot ya da kurucu farklı parametre sayısı, sırası ya da tipleriyle birden fazla kez yazılabilir. Buna kurucuda constructor overloading, metotta method overloading denir. Parametre listesi birebir aynı olan iki tanım (`Hesap(int, double)` ile yine `Hesap(int, double)`) kabul edilmez.
  - Overloading bir çok biçimlilik (polymorphism) yaklaşımıdır.
  - Sınıfa hiç kurucu yazılmazsa parametresiz `new Hesap()` çalışır. Parametreli bir kurucu yazıldıktan sonra parametresiz nesne oluşturmak isteniyorsa boş kurucu da ayrıca yazılmalıdır.
  - Şemadaki `Hesap(double)` yazım hatasıdır; doğrusu `Hesap(int)` olarak düzeltildi.
- `this` anahtar sözcüğü
  - Kurucuya dışarıdan gelen parametre ile sınıfın üye alanı aynı adı taşıyorsa `this.hesapNo = hesapNo;` yazılır; `this.hesapNo` bu nesnenin alanıdır.
  - Dışarıdan parametre gelmeyen atamada (`bakiye = 0;`) `this` gerekmez; okunurluk için yazılabilir.
- `extends` ve `super`
  - Alt sınıf `public class BireyselHesap extends Hesap` biçiminde tanımlanır. `extends` üst sınıfı "genişletmek" anlamındadır.
  - Alt sınıfın kurucusunda üst sınıftan gelen alan `super(hesapNo);` ile kurulur (ekrandan, 01:35:00).
  - UML'de alt sınıfın kurucusunda üst sınıftan gelen parametre yazılmayabilir: `BireyselHesap(String, double)` görünse de kurucu `int hesapNo` parametresini de alır (ekrandan, 01:40:00).
- Para yatırma, para çekme ve koşullu metotlar
  - `paraYatir(double tutar)`: tutar sıfırdan büyükse bakiyeye eklenir ve yeni bakiye yazdırılır; değilse geçersiz tutar mesajı verilir.
  - `BireyselHesap.paraCek(double tutar, String girilenSifre)`: sırayla şifre (`equals`), tutarın pozitifliği, günlük çekim limiti ve bakiye denetlenir (ekrandan, 01:45:00).
  - `TicariHesap.paraCek(double tutar)`: ticari hesabın bakiyesi eksiye düşebilir; tutar `bakiye + krediLimiti` değerini aşmadıkça çekim yapılır (ekrandan, 02:00:00).
- Override ve overload
  - Üst sınıftaki bir metot alt sınıfta aynı imzayla yeniden yazılırsa buna override denir: metot alt sınıfın ihtiyacına göre "ezilir". Alt sınıf metodu yeniden yazmazsa üst sınıftakini olduğu gibi kullanır.
  - Alt sınıfta aynı adlı ama farklı parametreli bir metot (`paraCek(double, String)`) eklemek overload'dur.
  - `super.paraYatir(tutar)` üst sınıftaki metodu çağırır.
- Soyut sınıf ve soyut metot
  - Bazı tasarımlarda üst sınıftan nesne üretmeye gerek yoktur; üst sınıf yalnız ortak alanları toplayan bir kalıptır. Bu durumda soyut (abstract) sınıf kullanılır.
  - Gövdesi olmayan, süslü parantezsiz metot soyut metottur: `public abstract void paraCek(double tutar);`. Bir sınıfın en az bir metodu soyutsa sınıf da soyut olmak zorundadır.
  - Soyut sınıftan türeyen sınıf soyut metodu doldurmak (override etmek) zorundadır; doldurmazsa derleyici hata verir.

## Hocanın Özellikle Vurguladığı Kısımlar

- UML'de alt sınıfta üst sınıfın alanları tekrar yazılmaz
  - Alt sınıfın kutusunda yalnız yeni alanlar görünür. Bu, kurucunun yalnız o alanlarla kurulacağı anlamına gelmez; üst sınıftan gelen `hesapNo` da kurucuya eklenir ve `super` ile üst sınıfa verilir. Sınavda sık karıştırılan bir konu olarak belirtildi.
- Protected'ın kalıtımdaki rolü
  - Alt sınıfın üst sınıf alanına getter/setter kullanmadan doğrudan erişmesi için alanlar protected yapılır.
- Abstract metodun amacı
  - Üst sınıfta bir metodu abstract yapmak, alt sınıfların o metodu gözden kaçırmadan kendine göre doldurmasını zorunlu kılar.
- Ticari hesapta kredi limitinin sabit kalması
  - Kredi limiti güncellenmez; bakiye eksiye düşer ve çekilebilecek en büyük tutar her an `bakiye + krediLimiti` olur. Bu tek doğru yol değildir, başka bir mantıkla da kurulabilir.

## Kısa Tekrar Notları

- Kalıtım oku: içi boş üçgen, alt sınıftan üst sınıfa.
- UML: `-` private, `+` public, `#` protected.
- Protected alan: alt sınıf ve aynı paketteki sınıflar doğrudan erişir.
- Overloading: aynı ad, farklı parametre sayısı/sırası/tipi.
- Parametreli kurucu yazılınca parametresiz kurucu kendiliğinden gelmez.
- `extends` ile kalıtım, kurucuda `super(...)` ile üst sınıf kurucusu.
- Override: alt sınıfta aynı imzayla yeniden yazma; yazılmazsa üst sınıfınki kullanılır.
- String karşılaştırması `==` ile değil `equals` ile yapılır; büyük/küçük harf duyarlıdır.
- En az bir abstract metot varsa sınıf da abstract olur; alt sınıflar abstract metodu doldurmak zorundadır.
- Ticari hesap: koşul `tutar > 0 && tutar <= bakiye + krediLimiti`.

## Detaylı Açıklamalar

Bu derste bir banka hesap yönetim sistemi üzerinden kalıtım işlendi. Şemada `Hesap` sınıfının `# hesapNo: int`, `# bakiye: double` alanları ile `+ Hesap(int, double)`, `+ Hesap(double)`, `+ paraYatir(double): void`, `+ paraCek(double): void`, `+ bilgiGoster(): void` metotları vardır. `BireyselHesap` sınıfında `- sifre: String`, `- gunlukCekimLimiti: double`, `- bugunCekilenMiktar: double` alanları ile `+ BireyselHesap(String, double)`, `+ paraCek(double, String): void`, `+ paraYatir(double, String): void`, `+ gunlukLimitSifirla(): void`, `+ bilgiGoster(): void` metotları; `TicariHesap` sınıfında `- krediLimiti: double` alanı ile `+ TicariHesap(double)`, `+ paraCek(double): void`, `+ paraYatir(double): void`, `+ bilgiGoster(): void` metotları yer alır (ekrandan, 01:40:00).

```text
Hesap
  # hesapNo: int
  # bakiye: double
  + Hesap(int, double)
  + Hesap(double)          (şemadaki hata; doğrusu Hesap(int))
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

Derste yazılan kodun özü aşağıdadır. Alt sınıfların kurucuları ve para çekme metotları karelerden alınmıştır (ekrandan, 01:45:00 ve 02:00:00). `Hesap.paraYatir` metninin çıktısı konsoldan doğrulanmış, geçersiz tutar mesajının metni karede görünmemiştir.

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

    public void paraYatir(double tutar) {
        if (tutar > 0) {
            bakiye = bakiye + tutar;
            System.out.println(tutar + " TL yatırıldı. Yeni bakiye: " + bakiye);
        } else
            System.out.println("Geçersiz tutar: " + tutar);
    }
}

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
}

public class TicariHesap extends Hesap {
    private double krediLimiti;

    public TicariHesap(int hesapNo, double krediLimiti) {
        super(hesapNo);
        this.krediLimiti = krediLimiti;
    }

    public void paraCek(double tutar) {
        if (tutar > 0 && tutar <= bakiye + krediLimiti) {
            bakiye -= tutar;
            System.out.println(tutar + " TL çekildi. Yeni bakiye: " + bakiye);
        } else
            System.out.println("yetersiz bakiye veya geçersiz tutar.");
    }
}
```

`Main` sınıfında bireysel hesap `new BireyselHesap(1001, "1234", 1000)` ile oluşturuldu. `paraYatir` metodu `BireyselHesap` içinde yazılmadığı hâlde kalıtımla `Hesap`'tan gelir ve IDE önerilerinde görünür. Çağrılar ve çıktılar şöyledir (ekrandan, 02:05:00 ve 02:15:00; kod ajan tarafından aynı çağrılarla çalıştırıldı, çıktılar aynı çıktı):

```text
bireysel.paraYatir(2000);          -> 2000.0 TL yatırıldı. Yeni bakiye: 2000.0
bireysel.paraCek(1500, "1456");    -> hatalı şifre
bireysel.paraCek(1500, "1234");    -> günlük çekim limiti aşıldı
bireysel.paraCek(1000, "1234");    -> 1000.0 TL çekildi.Bugün toplam çekim: 1000.0 TL. Yeni bakiye: 1000.0
ticari = new TicariHesap(2001, 5000);
ticari.paraYatir(10000);           -> 10000.0 TL yatırıldı. Yeni bakiye: 10000.0
ticari.paraCek(12000);             -> 12000.0 TL çekildi. Yeni bakiye: -2000.0
ticari.paraCek(5000);              -> yetersiz bakiye veya geçersiz tutar.
```

Ticari hesap örneğinde bakiye 10 000, kredi limiti 5 000 iken çekilebilecek en büyük tutar 15 000'dir. 12 000 çekilince bakiye −2 000 olur; kalan çekim hakkı −2 000 + 5 000 = 3 000'dir. 3 000 daha çekilirse bakiye −5 000'e iner ve hak sıfırlanır. Kredi limiti hiç değiştirilmez.

Dersin sonunda aynı örneğin soyut sürümü gösterildi: `Hesap` sınıfında `paraCek(double)` gövdesiz `abstract` metot yapıldı, bu yüzden `Hesap` da `abstract class` oldu. Alt sınıflarda bu metot doldurulmadığında derleyici "uygulanmamış soyut metot" hatası verir. Eclipse'te Source menüsündeki "Override/Implement Methods" seçeneği, soyut metotları otomatik işaretleyerek `@Override` ile alt sınıfa ekler. Soyut sürümdeki mesajlar daha açıklayıcıdır ("Hatalı şifre! İşlem iptal edildi.", "Yetersiz bakiye." gibi) (ekrandan, 02:15:00).

- **Ders sonrası not:** Hoca alt sınıfın üst sınıfın "bütün" alanlarına eriştiğini söyledi. Java'da üst sınıfın `private` alanları alt sınıfta doğrudan erişilemez; bu yüzden örnekte alanlar `protected` yapıldı.
- **Ders sonrası not:** Hoca `super(hesapNo)` için "hesapNo'yu üst sınıftan alıyorum" dedi. Bu satır aslında üst sınıfın `Hesap(int)` kurucusunu çağırır ve alt sınıf kurucusunun ilk satırında olmalıdır.
- **Ders sonrası not:** Hoca, `Hesap` sınıfındaki `paraCek` metodunun "bakiyeye istenen tutarı eklediğini" söyledi; para çekmede tutar bakiyeden çıkarılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
