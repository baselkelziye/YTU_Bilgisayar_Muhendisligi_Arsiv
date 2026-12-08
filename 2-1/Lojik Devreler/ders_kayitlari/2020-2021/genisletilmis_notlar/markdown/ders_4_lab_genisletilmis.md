# Ders 4 Lab Genişletilmiş Notu: Öğrenci Numarasından Minterm Fonksiyonu ve Tek Tip Kapıyla Gerçekleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar çalışmasının tanımı
- 2. Fonksiyonun öğrenci numarasından kurulması
- 3. Minterm ifadesi ve doğruluk tablosu
- 4. Sadeleştirme ve tek tip kapıyla gerçekleme
- 5. Simülasyon programında doğrulama
- Örnek Sorular
- Dersin Toparlaması

## 1. Laboratuvar çalışmasının tanımı

Bu oturum, Lojik Devreler dersinin ilk laboratuvar çalışmasıdır. Oturumun büyük bölümü öğrencilerin soruyu çözmesi ve çözümlerini tek tek göstermesiyle geçer; akademik içerik, ekranda paylaşılan soru metni ve öğrencilerin sorularına verilen cevaplardan oluşur. Kayıtta soru metninin yalnız ilk sayfasının bir kısmı okunabiliyor, sonraki sayfalar görünmüyor.

Soru metninin girişi şöyledir (ekrandan, 00:10:00):

> Bu çalışmada lojik bir $F(X,Y,Z)$ fonksiyonunu NOT ve bunun yanında tek tip bir lojik işlem (kapı) kullanarak elde etmeniz ve gerçeklemeniz istenmiştir. $F(X,Y,Z)$ fonksiyonunun ne olduğu ve kullanacağınız lojik işlemin tipi numaranızdaki çeşitli basamaklar kullanılarak belirlenecektir.

Yani çalışmanın iki bilinmeyeni vardır: hangi fonksiyon gerçeklenecek ve hangi kapı tipi kullanılacak. İkisi de öğrencinin numarasından türetildiği için her öğrencinin sorusu farklıdır. Çalışmanın adımları kabaca şunlardır:

- Numaranın basamaklarından minterm numaralarını bulmak.
- Fonksiyonu minterm (çarpımların toplamı) biçiminde yazmak ve doğruluk tablosunu kurmak.
- Fonksiyonu yalnız lojik cebirle sadeleştirmek.
- Numaraya göre belirlenen tek kapı tipi ve NOT kapılarıyla devreyi tasarlamak.
- Devreyi bir simülasyon programında kurup doğruluk tablosuyla karşılaştırmak.

## 2. Fonksiyonun öğrenci numarasından kurulması

Soru metninin "1. Fonksiyon" bölümünde şu kural verilir (ekrandan, 00:10:00):

> $F(X,Y,Z)$ çarpımların toplamı (minterms) cinsinden ifade edilecek olup, öğrenci numaranıza göre belirlenecektir. Fonksiyonunuzu sadeleştirmek isterseniz sadece lojik cebri kullanarak sadeleştirme yapabilirsiniz.

Ardından "Örnek 1" başlığıyla bir örnek numara üzerinden işlem gösterilir. İlk adım, numaranın **birler basamağının sekize göre modunu** almaktır. Ekrandaki örnekte birler basamağı $8$'dir:

$$8 \bmod 8 = 0$$

Bu sonuç $m_0$ mintermini verir. Aynı işlem **onlar basamağı** için de tekrarlanır (ekranda başlığı görünüyor, değeri kesik). Üç girişli bir fonksiyonda $2^3 = 8$ satır, yani $m_0$ ile $m_7$ arasında sekiz minterm vardır; sekize göre mod almak her basamağı bu aralığa düşürür.

Altyazıda bir öğrenci, soruda fonksiyon için dört değer çıktığını sorar ve cevap olarak sonuçta dört farklı değer çıktığı söylenir. Buna göre fonksiyon büyük olasılıkla dört basamaktan elde edilen dört mintermin toplamıdır. <!-- BELİRSİZ: Hangi dört basamağın kullanıldığı ve iki basamağın modu aynı çıkarsa ne yapıldığı ekranda görünmüyor. Altyazıda "üçüncü örnekte ... 10 olduğu için değerini almışız" diye kesik bir açıklama var; PDF'teki üçüncü örnek görünmüyor. -->

Soru metnindeki örnek numaranın, daha önce dersi almış bir öğrencinin numarası olduğu ve yalnız yöntemi göstermek için verildiği belirtilir; herkes kendi numarasıyla çalışır.

## 3. Minterm ifadesi ve doğruluk tablosu

Minterm, üç değişkenin hepsini içeren bir çarpım terimidir. Bir satırda $1$ olan değişken düz, $0$ olan değişken tümleyen (değil) olarak yazılır. Minterm numarası, $XYZ$ sırasıyla okunan giriş kombinasyonunun ikilik değeridir:

| $m_i$ | $X$ | $Y$ | $Z$ | Çarpım terimi |
|---|---|---|---|---|
| $m_0$ | 0 | 0 | 0 | $\bar X \bar Y \bar Z$ |
| $m_1$ | 0 | 0 | 1 | $\bar X \bar Y Z$ |
| $m_2$ | 0 | 1 | 0 | $\bar X Y \bar Z$ |
| $m_3$ | 0 | 1 | 1 | $\bar X Y Z$ |
| $m_4$ | 1 | 0 | 0 | $X \bar Y \bar Z$ |
| $m_5$ | 1 | 0 | 1 | $X \bar Y Z$ |
| $m_6$ | 1 | 1 | 0 | $X Y \bar Z$ |
| $m_7$ | 1 | 1 | 1 | $X Y Z$ |

> **Ek bilgi (derste anlatılmadı):** Bu tablo, minterm numarası ile çarpım terimi arasındaki standart eşlemedir. Değişken sırası $X$ en anlamlı bit olacak şekilde alınmıştır; soru metninde $F(X,Y,Z)$ yazıldığı için bu sıra büyük olasılıkla soruyla uyumludur.

Fonksiyon, numaradan bulunan mintermlerin toplamıdır: $F = \sum m_i$. Doğruluk tablosunda bu satırlarda $F = 1$, diğer satırlarda $F = 0$ yazılır.

Bir öğrenci sohbetten, fonksiyonu yazarken aradaki toplama işleminin de çarpıma dönüşmesinin gerekip gerekmediğini sorar.

**Soru:** Fonksiyonda terimler arasındaki toplama da çarpıma mı dönüşecek?
**Cevap:** Fonksiyon minterm olarak ifade edildiği için çarpımlar toplanır. Örneğin $XYZ$ artı $XY\bar Z$ gibi bir ifade olur; terimler sorudan çıkan mintermlere göre değişir. Bu sizin fonksiyonunuzdur; sonra onu sadeleştirip kullanacağınız kapıya dönüştürürsünüz.

Bu sözlü örnekte $XYZ$ terimi $m_7$, $XY\bar Z$ terimi $m_6$ satırıdır.

## 4. Sadeleştirme ve tek tip kapıyla gerçekleme

### 4.1 Sadeleştirme

Soru metni sadeleştirmeyi serbest bırakır ama yöntemi sınırlar: yalnız lojik cebir kuralları kullanılabilir (ekrandan, 00:10:00). Öğrencilerin soruları üzerine, tek tip kapı kullanıldığı için devrenin sadeleştirilmiş ifadeye göre kurulması gerektiği söylenir.

**Soru:** Devreyi çizerken sadeleştirilmiş halini mi, yoksa dört terimli ifadeyi mi çizmeliyiz?
**Cevap:** Tek kapı tipi kullanıldığı için sadeleştirilmiş halin devresi yapılmalıdır.

**Soru:** Sadeleştirince ifadede tek bir eleman kaldı; sadeleştirmeyi bırakmalı mıyım?
**Cevap:** Herkesin sorusu farklı olduğu için çözüm kontrol sırasında tek tek incelenecek; doğruysa sorun yoktur.

### 4.2 Tek tip kapı ve NOT

Kullanılacak kapı tipi numaranın son basamağına göre belirlenir. Altyazıda seçenekler arasında OR, AND ve NOR kapıları ile bir kapı daha sayılır. <!-- BELİRSİZ: Dördüncü kapının adı ve basamak değerinin hangi kapıya eşlendiği ekranda görünmüyor; dördüncü kapı büyük olasılıkla NAND'dir. --> Sadeleşmiş fonksiyon, yalnız o kapıyı kullanacak biçime getirilir. NOT kapısı ise istenildiği kadar kullanılabilir; örneğin OR kapısı çıkan bir öğrenci OR'un yanında NOT da kullanabilir. Sonuçta devrenin üç girişi ve bir çıkışı olur.

> **Ek bilgi (derste anlatılmadı):** Dönüşüm De Morgan kurallarıyla yapılır. Yalnız OR ile çarpım: $AB = \overline{\bar A + \bar B}$. Yalnız AND ile toplam: $A + B = \overline{\bar A \cdot \bar B}$. Yalnız NOR ile: $A + B = \overline{\overline{A + B}}$ (NOR çıkışına NOT) ve $AB = \overline{\bar A + \bar B}$ (girişleri tümlenmiş NOR). Yalnız NAND ile: $AB = \overline{\overline{AB}}$ ve $A + B = \overline{\bar A \cdot \bar B}$. Bu eşitlikler doğruluk tablosuyla kontrol edildi.

## 5. Simülasyon programında doğrulama

Kâğıt üzerindeki çözümden sonra devre bir simülasyon programında kurulur. Logisim ya da Digital gibi bilinen herhangi bir program kullanılabilir; soru metnindeki örnek devre Digital'de yapılmıştır. Programın analiz özelliği devrenin doğruluk tablosunu verir.

**Soru:** Logisim'de devreyi kurdum; yalnız resmini almam yeterli mi?
**Cevap:** Ekran görüntüsü alınabilir, ama programdaki analiz kısmıyla doğruluk tablosu da gösterilmelidir. Ayrıca fonksiyonun minterm ifadesi ve numaraya göre hangi kapının kullanıldığı da yazılmalıdır.

Gösterilecek çözümün parçaları şöyle sıralanır:

- Numaradan minterm değerlerinin nasıl bulunduğu.
- Minterm ifadesi.
- Doğruluk tablosu.
- Numaranın son basamağına göre seçilen kapı tipi.
- Programda kurulan devre ve analiz sonucu.

Bir öğrenci Digital programını internette bulamadığını söyler; arama yaparken program adının yanına ek bir anahtar kelime yazmanın işe yarayabileceği söylenir.

## Örnek Sorular

### Soru 1: Lojik Lab 1 (ekrandan, 00:10:00)

Lojik bir $F(X,Y,Z)$ fonksiyonunu NOT ve bunun yanında tek tip bir lojik kapı kullanarak elde edin ve gerçekleyin. $F$, numaranızın basamaklarının sekize göre modlarından elde edilen mintermlerin toplamıdır (örnek: birler basamağı $8$ ise $8 \bmod 8 = 0$, yani $m_0$). Fonksiyonu yalnız lojik cebirle sadeleştirebilirsiniz. Kapı tipi numaranızın son basamağına göre belirlenir. Devreyi bir simülasyon programında kurup doğruluk tablosunu gösterin. <!-- BELİRSİZ: Soru metninin ikinci ve üçüncü sayfası ekranda görünmüyor; basamak seçimi ve kapı eşlemesi altyazıdan kurulmuştur. -->

> **Çözüm (derste verilmedi):** Soru her öğrenci için farklı olduğundan tek bir sayısal çözüm yoktur; genel yol şöyledir. (1) Kullanılan her basamak için $d \bmod 8$ hesaplanır ve $m_{d \bmod 8}$ minterminin satırına $F=1$ yazılır. (2) $F = \sum m_i$ çarpım terimleriyle yazılır (bölüm 3'teki tablo). (3) Ortak çarpan parantezine alınarak ve $A + \bar A = 1$ kuralıyla sadeleştirilir. (4) Sadeleşmiş ifade De Morgan dönüşümleriyle seçilen kapı tipine getirilir (bölüm 4.2'deki ek bilgi). (5) Devre simülasyonda kurulur, analiz çıktısındaki doğruluk tablosu (1)'deki tabloyla karşılaştırılır.

### Soru 2 (derste sözlü, 00:28:05)

Minterm biçimindeki fonksiyonda terimler arasındaki toplama işlemi de çarpıma dönüşür mü?

Cevap derste verildi: Hayır. Minterm ifadesi çarpımların toplamıdır; örneğin $XYZ + XY\bar Z + \dots$ biçimindedir.

### Soru 3 (derste sözlü, 00:59:14)

Devre, sadeleştirilmiş ifadeye göre mi, dört terimli açık ifadeye göre mi çizilmelidir?

Cevap derste verildi: Tek kapı tipi kullanıldığı için sadeleştirilmiş ifadenin devresi çizilir.

## Dersin Toparlaması

Bu laboratuvar çalışması, teoride görülen minterm, doğruluk tablosu, Boole cebriyle sadeleştirme ve kapı dönüşümlerini tek bir uygulamada birleştirir. Öğrenci kendi numarasının basamaklarından sekize göre mod alarak minterm numaralarını bulur, fonksiyonu çarpımların toplamı olarak yazar, yalnız lojik cebirle sadeleştirir ve numarasına göre belirlenen tek bir kapı tipi ile NOT kapılarını kullanarak devreyi tasarlar.

Son adım, devrenin bir simülasyon programında kurulması ve programın ürettiği doğruluk tablosunun elle bulunan tabloyla karşılaştırılmasıdır. Böylece cebirsel çözümün devre düzeyinde de doğru olduğu gösterilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
