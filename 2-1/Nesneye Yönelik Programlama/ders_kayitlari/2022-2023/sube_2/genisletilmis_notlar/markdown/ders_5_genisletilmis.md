# Ders 5 Genişletilmiş Notu: Nesneler Arası İlişkilerin Kodlanması: Çift Yönlü İlişki, Kümelenme ve Bileşim

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. `main` metodunun sıralı diyagramı
- 2. Ek alıştırma: kişinin arabasının plakasını değiştirmesi
- 3. Sınıf diyagramlarında gizli bilgi
- 4. Çift yönlü ilişki
- 5. İlişkiyi tek çağrıyla iki yönde kurmak
- 6. İkinci kurucuya aynı esnekliği vermek
- 7. Çift yönlü ilişki üzerine sonuçlar
- 8. Kümelenme ve bileşim
- 9. Galeri örneği: nesneleri dizide saklamak
- 10. Satış metodu ve test
- 11. Alıştırma: satışa para girince
- Örnek Sorular

## 1. `main` metodunun sıralı diyagramı

Ders, bir önceki hafta çizilen `introduceSelf` sıralı (sequence) diyagramının geliştirilmesiyle başlıyor. Amaç bu kez `MainProgram01` sınıfındaki `main` metodunun tamamını göstermek. Hoca çizimde ücretsiz bir araç olan Violet UML'i kullanıyor ve aracın kusurları olsa da ücretsiz olduğu için sorun etmediğini söylüyor.

Çizilen `main` metodunun kodu şudur (ekrandan, 00:20:00):

```java
package nyp02;

public class MainProgram01 {

    public static void main(String[] args) {
        Person oktay;
        oktay = new Person( "Oktay Sinanoğlu" );
        Car rover = new Car( "34 OS 1934" );
        oktay.setCar( rover );
        System.out.println( oktay.introduceSelf() );
        Person aziz = new Person( "Aziz Sancar" );
        System.out.println( aziz.introduceSelf() );
    }
}
```

Diyagramdaki yaşam çizgileri (lifeline) soldan sağa `MainProgram01`, `oktay : Person` ve `rover : Car` nesneleridir. En solda `main(...)` mesajı gelir ve `MainProgram01` üzerinde bir aktivasyon çubuğu açılır. Mesajlar yukarıdan aşağıya, yani zaman sırasıyla şöyledir (ekrandan, 00:20:00):

| Sıra | Gönderen | Alıcı | Mesaj | Dönüş |
|---|---|---|---|---|
| 1 | `MainProgram01` | `oktay : Person` | `new("Oktay Sinanoğlu")` | boş dönüş oku |
| 2 | `MainProgram01` | `rover : Car` | `new("34 OS 1934")` | boş dönüş oku |
| 3 | `MainProgram01` | `oktay : Person` | `setCar(rover)` | boş dönüş oku |
| 4 | `MainProgram01` | `oktay : Person` | `introduceSelf()` | `intro` |
| 4a | `oktay : Person` | `oktay : Person` | `intro += getName()` (kendine çağrı) | kendine dönüş |
| 4b | `oktay : Person` | `rover : Car` | `[!null] intro += getPlate()` | `plate` |

Kurucular yalnız üye alanları ilklediği için çağrının hemen ardından dönüş oku çizilebilir. `setCar` basit bir set metodu olduğu için içinde başka bir şey gösterilmez. `introduceSelf` çağrısında nesne önce kendi `getName()` metodunu çağırır; bu, kendine dönen bir okla ve iç içe ikinci bir aktivasyon çubuğuyla gösterilir.

Ardından gelen koşullu çağrı önemli: kod `car` üye alanını kullanır, ama `main` metodunun o anki durumunda `oktay` nesnesinin `car` alanı `rover` nesnesini göstermektedir. Bu yüzden mesaj `oktay`'dan başlayıp `rover`'da biter. Çağrı yalnız araba varsa yapıldığı için köşeli parantez içinde `[!null]` koşulu yazılır. `getPlate` basit bir get metodudur ve `plate` değerini döndürür. `introduceSelf` içinde başka iş olmadığından `intro` metni `main`'e döner.

Sonra `aziz` nesnesi yaratılır ve hemen `introduceSelf` çağrılır. Hoca okunabilirliği artırmak için `aziz : Person` etiketinde iki noktanın çevresine boşluk ekliyor. `oktay` için `introduceSelf` zaten ayrıntılı çizildiğinden `aziz` için yalnız çağrı ve dönüş oku çiziliyor, ardından `main`'in dönüş oku konuyor. Arabası olmayan `aziz` için koşullu çağrı da gerçekleşmez.

Hoca kendi çizimini ders notundaki diyagramla karşılaştırıyor: ders notunda `getPlate` dönüşüne `plate` yazılmamış ve dönen değişkenin adı bir yerde yanlışlıkla `info` diye geçmiş; doğrusu `intro`. Bunu küçük bir hata olarak düzeltiyor.

### 1.1 Soru-cevap: `intro +=` neden yazıldı?

**Soru (sohbetten):** `getPlate` çağrısında neden `intro +=` yazıldığı anlaşılmadı.

**Cevap:** `introduceSelf` metodunda önce `intro` metni ad ile oluşturuluyor, sonra ona sabit bir metin ve `getPlate` sonucu ekleniyor. Nesnenin kendisi hakkındaki bilginin bir string içinde birikimli olarak toplandığını göstermek için `intro +=` yazıldı; böylece en sonda dönen `intro` değerinin ne içerdiği daha iyi görülür. İlk adımda (`getName` çağrısında) `intro =` yazmak belki daha doğru olurdu, alışkanlıkla `+=` yazılmış. Daha sade bir çizim için bu etiketler kaldırılabilir, ama o zaman dönüş okundaki `intro`'nun nereden çıktığı merak edilebilir; ayrıntılı yazmak en iyisidir.

## 2. Ek alıştırma: kişinin arabasının plakasını değiştirmesi

Slayt "What else can be done?" başlığıyla şunu söylüyor (ekrandan, 00:25:00): bir kişi arabasının plakasını öğrenebildiği gibi, araba üyesine bir iş de yaptırabilir ya da onun durumunu değiştirebilir. Bir nesnenin başka bir nesneye referansı olduğu sürece (UML sınıf diyagramında bir okla gösterilen ilişki), görünürlük kurallarına uygun olarak o nesnenin her metodunu çağırabilir. `Person` sınıfına, kişinin arabası varsa plakasını değiştiren bir metot eklenmesi öğrencilere alıştırma olarak bırakılıyor. Hoca bunun zor olmadığını, takılan olursa bir arkadaşına ya da kendisine sorabileceğini söylüyor. (Çözüm için Örnek Sorular bölümüne bakın.)

## 3. Sınıf diyagramlarında gizli bilgi

> **Hocanın vurgusu:** Bu slayt çok önemlidir ve sınav notlarınızı doğrudan etkiler.

UML sınıf diyagramlarında bazı uygulama ayrıntıları bilerek gizlenebilir, çünkü sınıf diyagramındaki bazı bilgiler gereksiz tekrardır (redundant). Hoca "redundant" kavramını bir yolcu uçağıyla anlatıyor: dört motorlu bir uçağın bir motoru bozulsa da uçak uçmaya devam edip en yakın havalimanına inebilir, hatta iki motor bozulsa da uçabilir; yani motorlardan ikisi yedektir. İki motorlu bir uçakta da yüke göre motorlardan biri yedek sayılabilir. UML'de de mümkün olduğunca ayrıntılı olmak isteriz, ama sınavlar ve dikkati dağıtmamak için bazı ayrıntılar sınıf diyagramında gizlenebilir.

Slayttaki üç ilişki grubunun her birinde üstteki çizim gizli, alttaki çizim açık gösterimdir (ekrandan, 00:30:00):

| Gizli gösterim | Açık gösterim | Anlamı |
|---|---|---|
| `A` → `B`, `A` ucunda 1, `B` ucunda 2 | `A` sınıfında `- b1, b2 : B` | `A`, `B` türünden iki üye alan tutar |
| `A` - - → `B` (kesikli), 1'e 1 | `A` sınıfında `+ metot( b : B )` | `A`, `B`'yi geçici olarak, metot parametresi olarak kullanır (bağımlılık) |
| `A` ◇— `B`, `B` ucunda `*` | `A` sınıfında `- b[] : B` | `A`, `B` türünden bir dizi ya da koleksiyon tutar |

Düz bir okun iki ucunda 1 ve 1 yazıyorsa bu, `A` sınıfında `B` türünden bir üye alan olduğu anlamına gelir; üye alanın adı küçük harfli `b` ya da başka bir ad olabilir, önemli olan türdür. Bu durumda ya yalnız 1'e 1 ok çizilip üye alan yazılmaz (ama orada olduğu bilinir) ya da üye alan açıkça yazılır. Ok ucundaki sayı 2 ise `B` türünden `b1` ve `b2` gibi iki üye alan vardır.

Kesikli ok geçici kullanımı (dependency) gösterir: üstteki çizim alttakiyle aynı anlama gelir, yani `A` sınıfının `B` türünden parametre alan bir metodu vardır.

Bire çok ilişkide bir uç 1, öbür uç "çok" (`*`) olduğunda `A` sınıfında `B` türünden bir dizi vardır. İlerleyen haftalarda listeler ve haritalar (map) gibi başka veri yapıları da öğrenilecek; bu durumda `A` sınıfındaki üye alan yalnız dizi değil, bu veri yapılarından biri de olabilir.

## 4. Çift yönlü ilişki

### 4.1 Tasarım

Önceki tasarımda kişi arabasını bilir, ama araba sahibi hakkında hiçbir şey bilmez. Bir araba nesnesine sahibini sorabilmek istiyorsak ilişkiyi çift yönlü (two-way association) yapmamız gerekir. Slayttaki tasarım şöyledir (ekrandan, 00:35:00):

```text
Paket nyp03

Person                              Car
- name : String                     - plate : String
- car : Car                         - owner : Person
+ Person( name : String )           + Car( String )
+ getName( ) : String               + Car( plateNo : String, Person )
+ getCar( ) : Car                   + getOwner( ) : Person
+ setCar( Car )                     + setOwner( Person )
+ introduceSelf( ) : String         + getPlate( ) : String
                                    + setPlate( String )
                                    + introduceSelf( ) : String

Person <-------------------------> Car
        0..1                 0..1

MainProgram03 (+ main( String[] )) - - -> Person
MainProgram03 - - -> Car
```

Çokluklar şöyle okunur. Önce `Car` sınıfının ikinci (aşırı yüklenmiş) kurucusunu hesaba katmayalım. Bir kişi yalnız adıyla yaratılır, arabası sonradan olabilir; bu yüzden kişi tarafından bakıldığında arabası 0 ya da 1'dir. Araba her zaman plakasıyla yaratılır; plakayı alan tek parametreli kurucu bunu gösterir, ama sahibi yaratılırken verilmez, sonradan atanabilir. İkinci kurucu (`Car(plateNo, Person)`) eklense de durum değişmez: tek parametreli kurucu durduğu sürece sahipsiz araba yaratılabilir. Böylece her iki uçta da çokluk `0..1` olur. Kodu sınamak için `main` metodu olan ayrı bir sınıf (`MainProgram03`) yazılır.

`Car` sınıfında bu yönü kurmak için gerekenler:

- `Person` türünden `owner` üye alanı,
- arabaya sahibini sormak için `getOwner`, arabanın başka birine satılabilmesi için `setOwner`,
- `introduceSelf` metodunda değişiklik: araba birine aitse sahibinin adını da tanıtım metnine ekler.

Hoca, bu metotlarla ilgili önemli ayrıntılara birazdan değineceğini söylüyor.

### 4.2 Kodlama

Kodlama için Eclipse'te yeni bir paket (`hafta05`) açılıyor ve önceki haftanın `Person` sınıfı kopyalanıyor. Hoca, kopyalanan sınıfın ders notundaki sınıfla aynı olduğunu göstermek için iki dosyayı Ctrl ile seçip sağ tıklayarak "Compare With > Each Other" komutunu kullanıyor. Farklar renkle işaretleniyor: birkaç boşluk karakteri, fazladan bir `getCar` metodu, metotların farklı sırada olması ve `introduceSelf` içindeki sabit metin farkları dışında kod aynıdır. Araç, farkları bir taraftan öbürüne aktarma seçeneği de sunuyor.

`Person` sınıfı `Car` sınıfına bağımlı olduğu için `Car` da pakete kopyalanıyor. `Person` sınıfında değişiklik yok (ekrandan, 00:40:00):

```java
package hafta05;

public class Person {
    private String name;
    private Car car;

    public Person(String name) {
        this.name = name;
    }
    public Car getCar() {
        return car;
    }
    public void setCar(Car car) {
        this.car = car;
    }
    public String getName() {
        return name;
    }
    public String introduceSelf() {
        String info = "My name is " + getName();
        if(car != null)
            info += " and I have a car with plate "
                    + car.getPlate();
        return info;
    }
}
```

`Car` sınıfına `private Person owner;` ekleniyor. İkinci kurucu, en az değişiklik ilkesiyle şimdilik eklenmiyor. `owner` üzerine sağ tıklayıp "Source > Generate Getters and Setters" ile iki metot da üretiliyor. `introduceSelf` metodu `Person` sınıfındakine benzer biçimde değiştiriliyor: her arabanın plakası vardır ama her arabanın sahibi yoktur, bu yüzden önce plaka metni kurulup sonra `if` ile sahip eklenir (kod, aynı metodun sonraki pakette görünen hâlinden, ekrandan, 00:55:00):

```java
public String introduceSelf( ) {
    String info = "My plate: " + getPlate();
    if( owner != null )
        info += " and my owner is " + owner.getName();
    return info;
}
```

`Person` sınıfında `car != null` denetimi nasıl gerekliyse burada da `owner != null` denetimi gereklidir.

### 4.3 İlişkiyi iki yönde de kurmak

Test kodunda arabayı kişiye vermek artık yetmez; ilişkinin öbür yönünü de korumak için kişiyi arabaya da vermek gerekir (ekrandan, 00:45:00):

```java
package hafta05;
public class MainProgram02 {
    public static void main(String[] args) {
        Person oktay = new Person("Oktay Sinanoğlu");
        Car rover = new Car("06 OS 1934");
        oktay.setCar(rover);
        rover.setOwner(oktay);
        System.out.println( oktay.introduceSelf() );
        System.out.println( rover.introduceSelf() );

        Person aziz = new Person("Aziz Sancar");
        Car honda = new Car("47 AS 1946");
        aziz.setCar(honda);
        honda.setOwner(aziz);
        System.out.println( aziz.introduceSelf() );
        System.out.println( honda.introduceSelf() );
    }
}
```

Çıktı (ekrandan, 00:45:00):

```text
My name is Oktay Sinanoğlu and I have a car with plate 06 OS 1934
My plate: 06 OS 1934 and my owner is Oktay Sinanoğlu
My name is Aziz Sancar and I have a car with plate 47 AS 1946
My plate: 47 AS 1946 and my owner is Aziz Sancar
```

Çift yönlü ilişki için sınıflara eklemeler yetmedi; `main` metodunda da fazladan iş yapmak gerekti. İki kurma satırından biri unutulursa istisna oluşmaz, ama hata (bug) oluşur. Hoca bunu satırları yorum yapıp gösteriyor: `rover.setOwner(oktay)` unutulunca araba "sahibim yok, boştayım" der, oysa kişi arabası olduğunu söyler; `aziz.setCar(honda)` unutulunca kişi arabası olmadığını söyler, ama araba sahibinin bu kişi olduğunu söyler. Bu yüzden ilişki iki yönde de kurulmalıdır.

## 5. İlişkiyi tek çağrıyla iki yönde kurmak

### 5.1 İlk deneme ve sonsuz özyineleme

Şimdi daha esnek bir istek var: `main` içinde ilişkinin yalnız bir yönünü kurmak yetsin, öbür yön kendiliğinden kurulsun; hangi satır unutulursa unutulsun kod çalışsın. Hoca bunun işleri biraz karmaşıklaştıracağını söylüyor ve paketi `hafta05b` adıyla kopyalıyor.

İlk adımda `rover.setOwner(oktay)` satırı yorum yapılıyor. Bu mantık `setCar` metodunun içine konmalıdır: kişi arabayla ilişkilendirildikten sonra `car.setOwner(...)` çağrılır. Peki sahip kim olacak? Örnekte sahip `oktay`'dır, ama sınıfın içine `oktay` yazılamaz. Burada `this` işaretçisi kullanılır: `this`, mesajın gönderildiği, yani metodu çağrılan nesnedir. Eclipse de kod tamamlamada `this` önerisini veriyor.

```java
public void setCar(Car car) {
    this.car = car;
    car.setOwner(this);
}
```

Bu sürüm `oktay` ve `rover` için doğru çıktı veriyor. Ama `aziz` için çalışmıyor, çünkü orada `aziz.setCar(honda)` satırı değil `honda.setOwner(aziz)` satırı kaldı ve `aziz` arabasından habersiz. Benzer mantık `Car.setOwner` metoduna da ekleniyor (ekrandan, 00:55:00):

```java
public void setOwner(Person owner) {
    this.owner = owner;
    owner.setCar(this);
}
```

Program çalıştırılınca konsol şu yığın iziyle doluyor (ekrandan, 00:50:00):

```text
Exception in thread "main" java.lang.StackOverflowError
    at hafta05b.Car.setOwner(Car.java:20)
    at hafta05b.Person.setCar(Person.java:15)
    at hafta05b.Car.setOwner(Car.java:20)
    at hafta05b.Person.setCar(Person.java:15)
    ...
```

Bu istisna ilk bakışta hatamızla ilgisiz görünebilir, ama ilgilidir. `Car.setOwner` çalışır, ardından `Person.setCar`, sonra yine `Car.setOwner`, yine `Person.setCar`... Bu sonsuz bir döngüdür. Bilgisayarın belleği sonsuz olsaydı program sonsuza kadar ya da biz sıkılıp elle durdurana kadar çalışırdı.

Neden bellek tükeniyor? Bir metodun içinden başka bir metot çağrıldığında, Java sanal makinesi dıştaki metodun durum bilgisini bir yığına (stack) iter ve yeni metodu çalıştırır. O metodun içinden başka bir metot çağrılırsa yine durum bilgisi yığının tepesine itilir ve iç metot çağrılır. Burada `setCar` ve `setOwner` birbirini sonsuza kadar çağırdığı için yığın kullanılabilir belleğin tamamını tüketir ve `StackOverflowError` oluşur.

> **Ders sonrası not:** Hoca durum bilgisinin "heap belleğindeki bir yığına" itildiğini söyledi; büyük olasılıkla demek istediği, her iş parçacığına (thread) ait çağrı yığınıdır (stack). Java'da nesneler heap'te, metot çağrılarının çerçeveleri ise ayrı bir çağrı yığınında tutulur. Hoca istisnayı bir yerde "exception" diye andı; `StackOverflowError` teknik olarak `Exception` değil `Error` sınıfındandır.

### 5.2 Akışın izlenmesi

Hoca sorunu görünür kılmak için `Person` kodunu bir Word belgesine yapıştırıyor, `Car` kodunu Eclipse'te yanında açıyor ve akışı kalemle çiziyor (ekrandan, 00:55:00 ve 01:05:00). Akış `honda.setOwner(aziz)` gibi bir çağrıyla başlasın; anlatımda örnek nesneler `oktay` ve `rover` olarak adlandırılıyor:

1. `rover.setOwner(oktay)` çağrılır. Bu metotta `this` = `rover`. Başlangıçta `owner` alanı `null`dır, çünkü tek parametreli kurucu kullanıldı. Parametre `oktay` olduğu için `this.owner = owner;` ile alan `oktay` olur.
2. `owner.setCar(this)`, yani `oktay.setCar(rover)` çağrılır. Denetim akışı `Person` sınıfına ve `oktay` nesnesine geçer. Bu nesnenin `car` alanı başlangıçta `null`dır, çünkü ilgili satır yorum yapıldı. `this.car = car;` ile alan `rover` olur.
3. `car.setOwner(this)`, yani `rover.setOwner(oktay)` ikinci kez çağrılır. Sahip zaten `oktay`dır, alanın üzerine yine `oktay` yazılır ve yine `oktay.setCar(rover)` çağrılır.
4. Bu döngü sonsuza kadar sürer.

Döngüye yol açan, `setCar` metodunun ikinci kez çağrılmasıdır. Döngü tam o noktada kesilmelidir: arabayı kişiye yeniden vermeye çalışmayalım. Bunu anlamanın yolu şudur: araba o sahibe zaten atanmışsa ek metot çağrısını yapma.

### 5.3 Düzeltme

`Car.setOwner` içinde, sahip nesnenin arabası zaten bu araba değilse `setCar` çağrılır; `Person.setCar` içinde de, arabanın sahibi zaten bu kişi değilse `setOwner` çağrılır (ekrandan, 01:05:00 ve 01:25:00):

```java
// Person
public void setCar(Car car) {
    this.car = car;
    if( car.getOwner() != this )
        car.setOwner(this);
}

// Car
public void setOwner(Person owner) {
    this.owner = owner;
    if( owner.getCar() != this )
        owner.setCar(this);
}
```

Program artık doğru çalışıyor: `oktay` 06 plakalı arabası olduğunu, araba sahibinin `oktay` olduğunu; `aziz` 47 plakalı arabası olduğunu, araba da sahibinin `aziz` olduğunu söylüyor. Her şey istendiği gibi, ama biraz karmaşık.

Hoca akışı bu kez öbür yönden, `oktay.setCar(rover)` ile başlayarak yeniden izliyor:

1. `oktay.setCar(rover)`: `this` = `oktay`, `car` alanı `null`dan `rover`'a döner.
2. `car.getOwner()` çağrılır; `rover`'ın sahibi henüz `null`dır, `null` döner. `null`, `oktay`'a eşit değildir, bu yüzden `if` bloğuna girilir ve `rover.setOwner(oktay)` çağrılır.
3. `rover.setOwner(oktay)`: `owner` alanı `oktay` olur. `owner.getCar()` çağrılır; `oktay`'ın arabası artık `rover`'dır ve `rover` döner.
4. `rover != rover` ifadesi yanlıştır; bu yüzden ilgili satır (21. satır) çalışmaz. Akış çağıranlara geri döner ve `setCar` metodunda başka iş olmadığı için sona erer.

Hoca sonucu Türkçe özetliyor: çift yönlü ilişkiler daha güçlüdür ama dikkat ister. İlişkiyi ne kadar esnek tutmak isterseniz o kadar çok kod yazmanız gerekir; bunları yazarken hata yapmak son derece doğaldır, kodlama kolay bir iş değildir. Önemli olan yapılan hatayı keşfetmeyi öğrenmektir.

### 5.4 Soru-cevap: `this` tam olarak neyin yerine geçiyor?

**Soru:** Bu `this` tam olarak neyin yerine geçiyor?

**Cevap:** `this`'in geçtiği metot mutlaka bir nesne için çağrılır. Çağrıldığında `this` işaretçisi, metodu çağrılan nesnenin yerine geçer. Örneğin `oktay`'ın `setCar` metodu çağrıldığında oradaki `this` `oktay`'dır; `aziz`'in `setCar` metodu çağrıldığında aynı `this` `aziz`'i gösterir.

Hoca ardından `main` içindeki yorumları kaldırıp her iki kurma satırını da çalıştırıyor ve yine sorun çıkmadığını gösteriyor. İlk satır bütün ilişkileri kurduktan sonra ikinci satır `rover.setOwner(oktay)` çalışırken `owner` zaten `oktay`dır; `oktay.getCar()` çağrısı `rover`'ı döndürür ve `rover != rover` yanlış olduğu için `if` bloğuna girilmez. Bu örnek her senaryoda işe yarar.

## 6. İkinci kurucuya aynı esnekliği vermek

Arada verilen moladan sonra `Car(String, Person)` kurucusuna geçiliyor. Slayt bunu "Car sınıfının ikinci kurucusuna aynı esnekliği vermek: araba sahibini `Car(String, Person)` içinde bilgilendirsin" diye soruyor ve bunun derste yapılacağını söylüyor (ekrandan, 01:20:00).

Kurucu önce Eclipse'in "Source > Generate Constructor using Fields" komutuyla iki alanı da atayan basit biçimde üretiliyor. Bu yetmez: sahip atandığı anda sahip nesne arabadan habersizdir. Hoca bunu `MainProgram03` adlı yeni bir test sınıfıyla gösteriyor: `oktay` arabanın kurucusuna sahip olarak veriliyor ama `oktay`'a araba hakkında bir şey söylenmiyor. Çıktıda araba "sahibim `oktay`" diyor, ama `oktay` arabası olmadığını söylüyor.

Çözüm, basit atamanın ardından sahibi de bilgilendirmektir:

```java
public Car(String plateNr, Person owner) {
    plate = plateNr;
    this.owner = owner;
    this.owner.setCar(this);
}
```

Burada `this`, ilklenmekte olan nesneyi, örnekte yeni yaratılan arabayı gösterir. Hoca önce atama satırını silip yalnız `this.owner.setCar(this)` bırakınca program hata veriyor ve atamanın kalması gerektiğini söyleyip geri ekliyor.
<!-- BELİRSİZ: Atama silinince oluşan hatanın türü altyazıda söylenmiyor ve o anın karesi yok; alan henüz null olduğundan büyük olasılıkla NullPointerException'dır. -->
Bu sürümde yalnız ikinci kurucu çağrılarak ilişkinin iki yönü de kurulur.

İkinci bir yol da var: atamayı yazmadan, `this.` önekini de kaldırarak yalnız parametreyi kullanmak:

```java
public Car(String plateNr, Person owner) {
    plate = plateNr;
    owner.setCar(this);
}
```

Bu da çalışır. Burada `owner` üye alan değil, kurucuya verilen parametredir. `setCar` metodu çalışırken `car.getOwner()` henüz `null` döndürür ve `car.setOwner(this)` satırı çalışır; böylece arabanın sahip alanı da atanır ve ilişkinin öbür yönü de kurulur.

İki sürümün farkını görmek için hoca `setCar` metoduna geçici olarak bir yazdırma komutu ekliyor. Konsolda `setCar` satırı yalnız bir kez görünüyor (ekrandan, 02:15:00); hoca bunun öbür kişi-araba çiftinin ilişkisinden geldiğini söylüyor. Önceki sürüme dönülünce akışın farklı satırlardan geçtiği görülüyor: bir sürümde kurucudaki iki satır sırayla çalışıyor, öbüründe önce `setCar` içindeki satırlar çalışıyor, gerisi oradan devam ediyor. Hoca ilk başta kendisinin de şaşırdığını, bu noktalara dikkat etmek gerektiğini söylüyor.

<!-- BELİRSİZ: İki sürümün karşılaştırıldığı satır numaraları ve hangi test satırının hangi kurucuyu çağırdığı altyazıdan tam çıkmıyor; o dakikaların karesi yok. -->

Hoca, kâğıt üstünde yapılacak bir sınav için de bu örnekten bir ders çıkarıyor: önce bütün soruları elinizden geldiğince çözün, vakit kalırsa geri dönüp kodunuzun üstünden satır satır geçin. Unutulmuş tek bir satır bulup düzeltebilirsiniz.

## 7. Çift yönlü ilişki üzerine sonuçlar

Slayttaki sonuçlar şunlardır (ekrandan, 01:20:00):

- Çift yönlü ilişkiler tek yönlü ilişkilerden güçlüdür, ama kodlamaları daha zordur.
- Bu yüzden çift yönlü ilişkiye ihtiyacınız yoksa ilişkiyi tek yönlü kodlayın.
- Sonradan çift yönlü ilişki gerekirse? Şimdiden onunla vakit kaybetmeyin, sonra yapın; zaten başka gereksinimleri kodlamakla meşgul olacaksınız.

> **Hocanın vurgusu:** Gereksinimler özellikle çift yönlü ilişki istiyorsa çift yönlü yapın; istemiyorsa tek yönlü yapın.

## 8. Kümelenme ve bileşim

### 8.1 Kümelenme (aggregation)

Literatürde kümelenme (aggregation) diye geçen yeni bir ilişki türü, bütün-parça ilişkisidir; hoca Türkçede "parça-bütün ilişkisi" diyor. Slayt bunu zayıf bir bütün-parça ilişkisi olarak tanımlıyor (ekrandan, 01:30:00):

```text
A <>-----> B      (aggregation)
A: bütün (whole), B: parça (part)
A örneği birden çok B örneğine sahiptir.
```

Elmasın öbür ucu çizimde açık bırakılmış olabilir, ama bu da gizli bilgidir: diyagramda gösterilmese bile kümelenme şunları ima eder:

- elmas ucunda 1,
- öbür uçta `*` (çokluk) ve ok.

Elmas bütün nesnenin tarafındadır; öbür taraf parça nesnedir. Bütün nesne birçok parça örneği içerir; bu, elmas tarafında 1, öbür tarafta `*` yani 0 ya da daha fazla demektir. Şimdilik dizilerle, ileride genel (generic) listeler ve haritalarla kodlanacak.

Kümelenme, ilişkiden (association) daha güçlüdür, ama yalnız kavramsal olarak. İstenirse aynı örnekte düz bir ok çizilip aynı çokluklar yazılabilirdi. Peki farkı ne? Birincisi, elmas aynı zamanda bir ok sayılır; yani ilişki iki yönlüdür. İkincisi, elmas dikkat çeker ve şunu söyler: bütüne bir parça eklemek için bazı iş kuralları vardır; parçayı bütüne eklerken bu kuralları kodlayın. Bu kavramsal bir güçtür.

Slayttaki örnek: bir otobüs hattı (`Bus Route`) iki ya da daha fazla duraktan (`Stop`) oluşur ve var olan bir hatta yeni durak eklemenin birçok kuralı vardır (ekrandan, 01:30:00):

```text
Bus Route <>------------> Stop
           1          2..*
```

Ayrıca bir durak nesnesi belirli bir hatta özel olarak ait değildir; bir duraktan birden fazla otobüs hattı geçebilir. Bir durak bir hatla ilişkilendirildiğinde başka hatlara ait olamaz diye bir kural yoktur. Kodlamada her iki durumda da (ilişki ya da kümelenme) bütün tarafında bir veri yapısı tutmak gerekir.

### 8.2 Bileşim (composition)

Bileşim (composition) kümelenmeye çok benzer, ama bir adım daha güçlüdür. Gösteriminde elmas doludur (ekrandan, 01:35:00):

```text
A <#>-----> B      (composition; dolu elmas)
```

Bileşimin kümelenmeye üstünlüğü şudur: parça aynı anda yalnız bir bütüne ait olabilir. Örnek: bir takım birden çok oyuncudan oluşur ve profesyonel bir oyuncu belli bir anda yalnız bir takımda oynar.

```text
Team <#>------------> Player
      1     <plays   *
```

Bazen bir takım bir oyuncuyu başka bir takıma kiralar. Bu durumda oyuncunun sözleşmesi bir takımdadır, ama oyuncu o an öbür takımın kadrosundadır; yani belli bir anda yalnız bir takımda oynar. Hoca bu yüzden ilişkiye "plays" etiketini koyuyor ve okuma yönünü gösteren bir ok ekliyor: ilişki bu yönde okunduğunda "bir oyuncu ancak ve ancak bir takımda oynar" anlamına gelir.

Bunun dışında hepsi aynıdır: bütün sınıfta bir veri yapısı bulunur. Günün sonunda kodda pek fark yaratmaz, ama kavramsal bir fark olduğunu bilmek yeterlidir. İlişki, kümelenme ve bileşim bire çoksa uygulamaları benzerdir; çokluğu gerçeklemek için bir veri yapısı seçilir. Derse dizilerle başlanacak, sonra başka veri yapıları kullanılacak.

## 9. Galeri örneği: nesneleri dizide saklamak

### 9.1 Tasarım

Örnekte satılık arabaları olan bir `Gallery` sınıfı yaratılıyor ve önceki `Car` sınıfı kullanılıyor. Bu örnekte nesnelerin dizilerde nasıl saklanacağı öğreniliyor. Tasarım şöyledir (ekrandan, 01:40:00):

```text
Paket nyp04

Gallery
- galleryName : String
- cars : Car[]
- carCount : int
- galleryOwner : Person
+ Gallery( name : String, owner : Person )
+ getGalleryName( ) : String
+ setGalleryName( galleryName : String )
+ addCar( car : Car ) : boolean
+ searchCar( aCar : Car ) : boolean
+ searchCar( plate : String ) : Car
+ removeCar( plate : String ) : Car
+ sellCar( plate : String, newOwner : Person ) : boolean
+ introduceSelf( ) : String

İlişkiler:
Person 1 <------> 0..1 Car          (çift yönlü)
Gallery 1 ------> 1 Person          (galleryOwner)
Gallery 1 ------> * Car             (cars dizisi)
MainProgram04 (+ main( String[] )) - - -> Gallery, Car
```

`Car` sınıfı öncekiyle aynıdır, `Person` da korunuyor; ama asıl odak `Gallery` sınıfıdır. Bire çok ilişkideki `*`, bu dizi üye alanını gerektirir. İlkel türlerle (tam sayılar vb.) ya da yapılarla çalışırken olduğu gibi, yeni elemanın nereye ekleneceğini gösteren bir indis tutmak gerekir. Bu yüzden dizi kullanılıyorsa araba sayısını tutan bir sayaç (`carCount`) zorunludur. Galerinin sahibi de bir `Person` nesnesidir.

Galerideki satılmamış arabaların sahibi ne olacak? Ya sahibi `null` bırakılır ya da arabanın sahibi galeri sahibiyle aynı kişi yapılır. Hoca bunun şu an önemli olmadığını, odağın araba-galeri ilişkisi olduğunu söylüyor.

Metotların görevleri:

- Kurucu galeri adını ve sahip nesnesini alır. Buradaki `name` galerinin adıdır, sahibin adı değil; sahip ayrı bir parametredir ve bütün olarak atanır.
- `addCar`: bir `int` dizisine `int` eklemekten pek farklı değildir.
- `searchCar(Car aCar)`: verilen araba nesnesinin dizide olup olmadığını denetler; varsa `true`, yoksa `false` döndürür.
- `searchCar(String plate)`: aşırı yüklenmiş sürümdür; dizideki her nesneye plakasını sorar, plaka eşleşirse o araba nesnesini, eşleşen yoksa `null` döndürür.
- `removeCar`: araba satışı içindir; verilen plakalı arabayı diziden çıkarır ve o araba nesnesini döndürür.
- `sellCar`: `removeCar`'ı çağırır ve arabayı yeni sahibine verir.
- `introduceSelf`: galeri adı, kapasitesi ve o an satılık araba sayısı gibi bilgileri içeren bir tanıtım metni döndürür.

Hepsi `main` metodu olan bir sınıfla sınanacak.

### 9.2 Üye alanlar ve kurucu

Kodlama yine Eclipse'te yeni bir pakette (`hafta05c`) yapılıyor. Hoca bu kez sınıfları kopyalamak yerine önceki paketten `import` ediyor: `import hafta05b.*;` (ekrandan, 01:45:00). Dizi bildirimi C gösterimiyle `private Car cars[];` biçiminde yazılıyor; istenirse `Car[] cars` biçimi de kullanılabilir, fark etmez.

Kurucuda dizinin belirli bir kapasiteyle ilklenmesi unutulmamalıdır. Kapasite 50 gibi keyfi bir sayı olursa büyük otoparklı ve 60 ya da 100 arabalı bir galeri sığmaz; 10 arabalık küçük bir galeri için de yer boşa harcanır. Bu yüzden en azından kapasite kurucuya parametre olarak verilir. Kurucu Eclipse'in Ctrl+Space önerileriyle yazılıyor; araç tür denetimi yaparak `galleryOwner` için `Person` türündeki `owner` parametresini öneriyor.

Herhangi bir dizinin kapasitesi her zaman `diziAdı.length` ile öğrenilebilir; bu yüzden kapasiteyi ayrı bir üye alan olarak tutmak gerekmez (müşteri isterse eklenebilir). İstenirse bunun için bir metot yazılabilir; araba sayısı için de `carCount` kullanılır. Galeri adının get/set metotları Eclipse ile üretiliyor; hoca ekranda daha çok kod göstermek için bunları tek satıra sıkıştırıyor ve bunun gerçek kodda yapılmaması gerektiğini söylüyor. Kod şöyle (ekrandan, 02:00:00):

```java
private String galleryName;
private Car cars[];
private int carCount;
private Person galleryOwner;

public Gallery( String name, Person owner, int capacity ) {
    galleryName = name; galleryOwner = owner;
    cars = new Car[capacity];
}
public int getCapacity() { return cars.length; }
public int getCarCount() { return carCount; }
public String getGalleryName() { return galleryName; }
public void setGalleryName(String galleryName) { this.galleryName = galleryName; }
```

### 9.3 Arama metotları

`addCar` yazılırken dikkat edilmesi gereken bir durum var: araba dizide zaten varsa iki kez eklenmemelidir. Bu yüzden eklemeden önce arama yapmak gerekir, ve tasarımda bunun için iki `searchCar` sürümü zaten var.

> **Hocanın vurgusu:** Sınavda tasarımda böyle bir arama metodu verilmese bile, nesneyi diziye eklemek için böyle bir metodun gerektiğini bilmelisiniz. Arama kodunu ekleme metodunun içine yazmayın; dizide bir nesneyi aramak başlı başına yararlı bir iştir, ayrı bir metot olarak yazıp çağırın.

Dizide eleman aramak birinci sınıftan bilinen bir `for` döngüsüdür. Döngü `carCount`'a kadar döner; kurucu `carCount`'u ilklemediği için değeri varsayılan olarak 0'dır. Birinci sürüm plakaya bakmaz; elde zaten belirli bir araba nesnesinin referansı vardır ve dizinin her elemanı bu referansla `==` ile karşılaştırılır.

Hoca önce eşleşmede `cars[i]` döndürmeyi yazıp hemen düzeltiyor: metot `boolean` döndürmelidir, `Car` değil. Elde zaten olan referansı geri döndürmenin bir yararı yoktur.

> **Hocanın vurgusu:** Bu önemli bir hatadır; sınav kâğıdında böyle bir hatadan 5 puan kırabilirsiniz.

İkinci sürümde nesne eşitliği değil plaka eşitliği denetlenir. Hoca önce dizideki arabanın plakasını büyük-küçük harfe duyarsız olarak parametreyle karşılaştırıp sonucun 0 olmasına bakmayı (`compareToIgnoreCase`) anıyor, ama `equalsIgnoreCase` metodunun burada daha kolay olduğunu söylüyor; kullanıcı Shift tuşuna basmayı unutsa da eşleşme bulunur. Bu sürümün dönüş türü `boolean` değil `Car`'dır; eşleşmede dizinin o elemanı, döngü bitince `false` değil `null` döner (ekrandan, 02:00:00):

```java
public boolean searchCar( Car aCar ) {
    for( int i=0; i<carCount; i++ )
        if( cars[i] == aCar )
            return true;
    return false;
}
public Car searchCar( String plate ) {
    for( int i=0; i<carCount; i++ )
        if( cars[i].getPlate().equalsIgnoreCase(plate) )
            return cars[i];
    return null;
}
```

### 9.4 Ekleme metodu

Hocanın alışkanlığı şudur: önce bütün sorunlar denetlenir, sorun varsa `false`, yoksa işlem yapılıp `true` döndürülür. Ayrı bir hata mesajı yazılmayacağı için bütün sorunlar tek satırda denetleniyor: araba dizide zaten varsa ya da dizide yer kalmamışsa eklenmez. Kapasite için `getCapacity()` de kullanılabilirdi, ama her dizide `length` vardır, her sınıfta kapasite metodu olmayabilir; hoca bu yüzden `cars.length`'i tercih ediyor. Aksi hâlde araba `carCount` indisine konur ve sayaç artırılması unutulmamalıdır (ekrandan, 02:00:00, ekleme satırının sonu altyazıdan):

```java
public boolean addCar( Car aCar ) {
    if( searchCar(aCar) || carCount == cars.length ) {
        return false;
    }
    cars[carCount] = aCar;
    carCount++;
    return true;
}
```

<!-- BELİRSİZ: Karede ekleme satırı yazılırken görünüyor (cars[carCount] = ); aCar ataması ve carCount++ satırı altyazıdan alındı. -->

Bu, ilkel bir değeri ilkel bir diziye eklemekten pek farklı değildir.

### 9.5 Silme metodu

Eleman silmek eklemekten biraz zordur, ama yöntemi bilinir: elemanın konumu bulunur, sonra sağındaki bütün elemanlar birer sola kaydırılır. Bunun için araba nesnesinin tam indisini bilmek gerekir, ama elde bir indis döndüren metot yoktur: bir arama metodu `boolean`, öbürü `Car` döndürür. Bunlardan biri değiştirilebilirdi, ama sıradan bir kullanıcı için indis anlamsız bir bilgidir; üstelik dizide arama karmaşık bir iş değildir. Bu yüzden `int` döndüren üçüncü bir arama metodu ekleniyor. Aynı ad kullanılamaz, çünkü parametre olarak ya nesne referansı ya da plaka verilecek ve imza mevcut sürümlerden biriyle çakışır.

Bu metot yalnız dizi kullanıldığı için gerekir. Başka veri yapıları kullanılsaydı bunlara gerek kalmazdı, çünkü o veri yapılarının eleman silmek için kendi metotları vardır.

> **Hocanın vurgusu:** Dizi ya da başka bir veri yapısı seçmek kodu etkiler, ama arayüzü, yani tasarımdaki metot adlarını ve imzalarını etkilememelidir. Bu yüzden konum bulan metot `private` bir iç metottur.

Konumu `removeCar` içinde de bulmak mümkündü, ama konum bulmak başlı başına bir iş olduğu için ayrı metoda konuyor. Parametre olarak plaka seçiliyor; iki arabanın plakası aynı olmayacağı için bu daha esnektir. Bulamazsa `-1` döner; 0 döndürülemez, çünkü aranan araba dizinin ilk elemanı olabilir ve indisi 0'dır.

`removeCar` neden `Car` döndürüyor? Çünkü çıkarılan arabayla sonradan bir şey yapılmak istenebilir. Önce konum bulunur; `-1` ise `null` döner. Bu satıra gelindiyse araba kesinlikle dizidedir; çıkarılacak araba geçici bir değişkende (`goner`) saklanır, sonra diziden gerçekten çıkarılır ve en sonda bu değişken döndürülür. Derste yazılan kod şöyle (ekrandan, 02:10:00):

```java
private int findPos( String plate ) {
    for( int i=0; i<carCount; i++ )
        if( cars[i].getPlate().equalsIgnoreCase(plate) )
            return i;
    return -1;
}
public Car removeCar( String plate ) {
    int pos = findPos(plate);
    if( pos == -1 )
        return null;
    Car goner = searchCar(plate);
    for( int i=pos; i<carCount-1; i++ ) {
        cars[i] = cars[i+1];
        cars[carCount] = null;
    }
    carCount--;
    return goner;
}
```

Hoca döngü sınırını önce `cars.length` diye yazıp düzeltiyor: sınır `carCount - 1` olmalıdır. En sondaki elemanı ondan da sonraki elemanla atamaya çalışırsanız sorun çıkar, çünkü o kadar eleman yoktur. En sondaki hücre de `null` yapılmalıdır, aksi hâlde eleman dizide iki kez görünür; ardından sayaç bir azaltılır.

> **Hocanın vurgusu:** Döngülerin başlangıç ve bitiş sınırlarına her zaman dikkat edin.

**Soru:** `null` ataması `for` döngüsünün dışında olması gerekmez mi?

**Cevap:** Evet, dışında olması gerekir; haklısın. İçeride olsa da sonuç bozulmaz, ama o komutu boş yere o kadar kez tekrarlamanın anlamı yok. Hoca satırı döngünün dışına taşıyor.

> **Ders sonrası not:** Derste yazılan satır `cars[carCount] = null;` idi ve döngü dışına taşındıktan sonra da sayaç azaltılmadan önce çalışıyordu. Doğrusu, son dolu hücreyi boşaltan `cars[carCount - 1] = null;` satırıdır; hocanın ders notundaki sürümde de böyledir (ekrandan, 02:35:00). `cars[carCount]` biçimi dizi doluyken `ArrayIndexOutOfBoundsException` verir, dolu değilken de son eleman dizide iki kez kalır. Bu davranış ajan tarafından küçük bir Java programıyla denendi.

Ders notundaki `removeCar` konumu ayrı bir metotla değil, kod içinde bulur (ekrandan, 02:35:00):

```java
public Car removeCar( String plate ) {
    for( int i = 0; i < carCount; i++ ) {
        //we need to search again in here as we need the index of the car
        if( cars[i].getPlate().equalsIgnoreCase(plate) ) {
            Car theCar = cars[i];
            for( int j = i; j < carCount; j++ )
                cars[j] = cars[j+1];
            cars[carCount-1] = null; carCount--;
            return theCar;
        }
    }
    return null;
}
```

Hoca bu sürüm için şunu söylüyor: ayrı bir `private` metot eklemek daha iyi olurdu, ama konuma başka bir yerde ihtiyaç olmayacaksa kod burada kalabilir; ihtiyaç olduğu sonradan anlaşılırsa metot o zaman çıkarılabilir (extract method).

> **Ders sonrası not:** Ders notundaki iç döngünün sınırı `j < carCount`'tur. Dizi doluyken (`carCount == cars.length`) son adımda `cars[j+1]` dizinin dışına taşar ve büyük olasılıkla `ArrayIndexOutOfBoundsException` verir; derste yazılan sürümdeki `carCount - 1` sınırı doğrudur.

### 9.6 Tanıtım metodu ve ilk test

`introduceSelf` metodu kolay olduğu için ders notundan kopyalanıyor: galerinin adını, sahibini ve satılacak araba sayısını yazan bir metin döndürür. Test için ders notundaki daha kapsamlı test kodu (`MainProgram04`) kullanılıyor ve yeniden kullanılan sınıflar için `import` satırı ekleniyor. Test kodu şunu yapıyor (ekrandan, 02:20:00 ve 02:25:00):

```java
Gallery cars4U = new Gallery("Cars4U",
        new Person("<galeri sahibi>"), 30);
Car bmw = new Car("34 RA 440");
Car audi = new Car("06 AC 432");
if( cars4U.addCar(bmw) ) {
    System.out.println("Adding operation succeeded");
}
else {
    System.out.println("Adding operation failed");
}
cars4U.addCar(audi);
System.out.println(cars4U.introduceSelf());
System.out.println(bmw.introduceSelf());
if( cars4U.searchCar(bmw) == true ) {
    System.out.println("Search is successful");
}
else
    System.out.println("Search has failed");
if( cars4U.removeCar(audi.getPlate()) == audi )
    System.out.println("Remove operation succeeded");
else
    System.out.println("Remove operation failed");
if( cars4U.searchCar(audi) == false )
    System.out.println("Last operation has correctly failed");
else
    System.out.println("Last operation has incorrectly succeeded");
```

30 araba kapasiteli bir galeri ve iki araba yaratılıyor. İlk ekleme sınanıyor; sonuç `true` ise "ekleme başarılı" yazılır. İkinci ekleme ayrıca sınanmıyor, çünkü ekleme zaten sınandı. Tanıtım metninde iki satılık araba görülmelidir. Arabaya galeriye eklenirken özel bir şey yapılmadığı için `bmw`'nin sahibi `null`dır; arabanın sahibi galeri sahibi olsun istenseydi `addCar` içinde bu atama yapılmalıydı, ama zorunlu değildir. Sonra `bmw` aranıyor, `audi` plakasıyla çıkarılıyor ve çıkarılan araba `audi` olmalı; en sonda `audi` artık bulunamamalıdır. Bulunamazsa "son işlem doğru olarak başarısız oldu" yazılır.

İlk çalıştırmada bir hata çıkıyor: ders notundaki test kodu arabaları `new Car("34 RA 440", null)` biçiminde, iki parametreli kurucuyla yaratıyor (ekrandan, 02:15:00). Yeni kurucu `this.owner.setCar(this)` çağırdığı için sahip `null` olunca çalışmıyor. Hoca, çift yönlü ilişkiyi kodlarken sahibin `null` olabileceğini hesaba katmadıklarını söylüyor; hızlı çözüm olarak tek parametreli kurucu kullanılıyor ve düzeltmenin sonraya bırakıldığı not ediliyor. Çıktı (ekrandan, 02:20:00; galeri sahibinin adı genel bir ifadeyle değiştirildi):

```text
Adding operation succeeded
This is a car gallery named Cars4U,  owned by <galeri sahibi>. There are currently 2 cars to sell.
My plate: 34 RA 440
Search is successful
Remove operation succeeded
Last operation has correctly failed
```

> **Ek bilgi (derste anlatılmadı):** Kurucuyu `null` sahibe karşı korumanın yaygın bir yolu, `setCar` çağrısını `if (owner != null)` denetimine almaktır. Böylece sahipli ve sahipsiz yaratma tek kurucuyla yapılabilir.

### 9.7 Testi iyileştirmek

Hoca test hakkında bir uyarı yapıyor: şu an tanıtım metninde iki araba olması gerektiğini kafasında tutup çıktıyla kendisi karşılaştırdı. Kod yazarken kafada bin bir tilki döner ve bunu unutmak çok kolaydır; ileride üç ya da beş arabayı karşılaştırması gerekebilir. Bu yüzden karşılaştırmayı programa yaptırmak daha iyidir (ekrandan, 02:30:00):

```java
cars4U.addCar(audi);
System.out.println(cars4U.introduceSelf());
if( cars4U.getCarCount()==2 )
    System.out.println("Car count is correct");
else
    System.out.println("Car count is INCORRECT");
```

`else` dalını yazmadan geçmemek gerekir: başarısız olunca hiç çıktı vermezse, çıktı olmamasından başarısızlığı anlamak ilk başta akla gelmeyebilir. Bu yüzden hem `if` hem `else` yazılmalı; hata mesajı da dikkat çeksin diye büyük harfle yazılabilir.

Hoca bununla yetinilmeyeceğini, sınıfları sınamanın daha doğru bir yolu olan birim testinin (unit testing) ilerde işleneceğini söylüyor. Onu görmek için kalıtım ve açıklama (annotation) bilgisi de gerekiyor; o zaman testin endüstri standardına uygun biçimde nasıl yapıldığı görülecek.

## 10. Satış metodu ve test

`sellCar` metodu bakmadan yazılmaya çalışılıyor. İmza `sellCar(String plate, Person newOwner)`. Her şey yolunda giderse `true` döner. Önce arabanın galeride olması gerekir; ilk fikir `searchCar(plate)` ile bulup `null` ise `false` döndürmek. Hoca yerel değişkene "satıldı" anlamında `2sold` gibi bir ad veremeyeceğini, Java'da değişken adlarının harfle başlaması gerektiğini hatırlatıyor ve `soldCar` adını kullanıyor; istenirse `tmp` da olabilir. Satılamadı mesajı yazdırmak mümkün, ama hoca bunları birim testi kısmına bırakmak istiyor.

Sonra daha iyi bir yol fark ediliyor: `removeCar` zaten çıkarılan arabayı döndürüyor, bulamazsa `null` döndürüyor. Bu yüzden önce arayıp sonra çıkarmak yerine doğrudan çıkarmayı denemek yeter: sonuç `null` ise araba galeride yoktur ve `false` döner; değilse araba diziden çıkmıştır ve yeni sahibi atanır (ekrandan, 02:35:00):

```java
public boolean sellCar( String plate, Person newOwner ) {
    Car soldCar = removeCar(plate);
    if( soldCar != null ) {
        soldCar.setOwner(newOwner);
        return true;
    }
    return false;
}
```

Test için yeni bir kişi (`Richie Lucky`) yaratılıyor; hoca, bu devirde sıfır araba alabilmek için hem şanslı hem zengin olmak gerektiğini söyleyerek adı böyle seçiyor. İlk denemede satış başarısız çıkıyor ve hoca uzun süre nedenini arıyor. Sonunda sorunun kodda değil test vakasında olduğunu buluyor: test, daha önce galeriden çıkarılmış olan `audi`'yi satmaya çalışıyordu; satılması gereken, galeride kalan `bmw`'ydi. Ders notunda `sellCar` yazılmış, ama test kodunda sınanmamıştı. Test düzeltilince (ekrandan, 02:40:00):

```java
Person richie = new Person("Richie Lucky");

if( cars4U.sellCar(bmw.getPlate(), richie) == true )
    System.out.println("Selling car is successful");
else
    System.out.println("Selling car is UNSUCCESSFUL");

System.out.println(bmw.introduceSelf());
System.out.println(richie.introduceSelf());
```

Çıktının son satırları (ekrandan, 02:40:00):

```text
Selling car is successful
My plate: 34 RA 440 and my owner is Richie Lucky
My name is Richie Lucky and I have a car with plate 34 RA 440
```

Çift yönlü ilişki sayesinde `setOwner` çağrısı kişinin `car` alanını da atadı. Hoca, kodunun doğru olduğunu ama test kodunun yanlış olduğunu söylüyor.

> **Hocanın vurgusu:** Test etmek kolay değildir; uzmanlar genelde test etmenin kodlamaktan daha zor olduğunu söyler. Kodu nasıl bozabileceğinizi düşünmek daha geniş bir bakış ister.

> **Ek bilgi (derste anlatılmadı):** Bu bölümdeki `Person`, `Car` ve `Gallery` sınıfları (ders notundaki silme satırıyla) ajan tarafından Java ile çalıştırıldı; ekleme, arama, silme ve satış testlerinin çıktıları derste görülen çıktılarla aynıdır.

## 11. Alıştırma: satışa para girince

Dersin sonunda hoca, şu anki satışın yalnız sahip değişikliğinden ibaret olduğunu, işin içine para girerse daha fazlasını yapmak gerektiğini söylüyor ve bir alıştırma veriyor. Öğrencilerden önce kendileri tasarlamayı denemelerini istiyor; isteyen arkadaşıyla kim önce yapacak diye yarışabilir. Sonra tasarım ipucunu veriyor:

- Arabaların alış fiyatı ve satış fiyatı olmalıdır.
- Galerinin bir bütçesi olmalıdır.
- Galeriye araba eklenirken bütçenin yetip yetmediğine bakılmalıdır. Bütçe yetiyorsa galerinin bütçesinden arabanın alış fiyatı kadar para düşülür.
- Araba satılırken galerinin bütçesi satış fiyatı kadar artırılır (satış fiyatının alış fiyatından yüksek olması beklenir).

Öğrencilerden bunu kodlamaları ve test koduna yeni bir test eklemeleri isteniyor. (Çözüm için Örnek Sorular bölümüne bakın.)

## Örnek Sorular

### Soru 1 (ekrandan, 00:25:00)

`Person` sınıfına, kişinin arabası varsa arabasının plakasını değiştiren bir metot ekleyin.

> **Çözüm (derste verilmedi):** Kişinin `car` referansı olduğu için `Car` sınıfının `public` olan `setPlate` metodunu çağırabilir. Araba yoksa işlem yapılmaz; sonucun bildirilmesi için `boolean` döndürmek kullanışlıdır.
>
> ```java
> public boolean changePlate( String newPlate ) {
>     if( car == null )
>         return false;
>     car.setPlate( newPlate );
>     return true;
> }
> ```

### Soru 2 (derste sözlü, 00:27:01)

`introduceSelf` sıralı diyagramında `getPlate` çağrısının etiketinde neden `intro +=` yazılmıştır?

**Cevap (derste verildi):** `intro` metni ad ile oluşturulup sonra sabit metin ve plaka eklenerek birikimli olarak kurulduğu için. Böylece dönüş okundaki `intro` değerinin neyi içerdiği görülür. İlk çağrıda `intro =` yazmak daha doğru olurdu.

### Soru 3 (ekrandan, 00:30:00)

Aşağıdaki gizli gösterimlerin açık karşılıkları nedir? (a) `A` → `B`, çokluk 1 ve 2; (b) `A` - - → `B`, çokluk 1 ve 1 (kesikli); (c) `A` ◇— `B`, `B` ucunda `*`.

**Cevap (derste verildi):** (a) `A` sınıfında `- b1, b2 : B` üye alanları; (b) `A` sınıfında `+ metot( b : B )` gibi `B` parametreli bir metot; (c) `A` sınıfında `- b[] : B` dizisi.

### Soru 4 (ekrandan, 00:50:00)

`Person.setCar` içinde koşulsuz `car.setOwner(this)`, `Car.setOwner` içinde koşulsuz `owner.setCar(this)` çağrılırsa ne olur? Nasıl düzeltilir?

**Cevap (derste verildi):** İki metot birbirini sonsuza kadar çağırır, her çağrıda çağrı yığınına yeni bir çerçeve eklenir ve yığın tükenince `java.lang.StackOverflowError` oluşur. Karşı tarafta ilişki zaten kuruluysa çağrı yapılmaz: `if( car.getOwner() != this ) car.setOwner(this);` ve `if( owner.getCar() != this ) owner.setCar(this);`.

### Soru 5 (derste sözlü, 01:06:00)

`this` tam olarak neyin yerine geçer?

**Cevap (derste verildi):** Metodu çağrılan nesnenin. `oktay.setCar(...)` çağrıldığında `this` `oktay`'dır, `aziz.setCar(...)` çağrıldığında `aziz`'dir. Kurucuda ise ilklenmekte olan nesnedir.

### Soru 6 (derste sözlü, 02:12:13)

`removeCar` içindeki `null` ataması `for` döngüsünün içinde mi olmalı, dışında mı?

**Cevap (derste verildi):** Dışında olmalıdır; içeride olması gereksiz tekrar demektir.

> **Ders sonrası not:** Atanacak hücre `cars[carCount - 1]` olmalıdır (sayaç azaltılmadan önce); bkz. Bölüm 9.5.

### Soru 7 (ekrandan, 02:40:00)

Galeri örneğinde satışa para girsin: arabaların alış ve satış fiyatı, galerinin bütçesi olsun. Ekleme sırasında bütçe denetlensin ve alış fiyatı bütçeden düşülsün; satışta bütçe satış fiyatı kadar artsın. Kodlayın ve yeni bir test ekleyin.

> **Çözüm (derste verilmedi):** `Car` sınıfına `purchasePrice` ve `salePrice` alanları (kurucuda verilen, get metotlu), `Gallery` sınıfına `budget` alanı (kurucuda verilen) eklenir. Arayüz değişmez; yalnız `addCar` ve `sellCar` içi değişir.
>
> ```java
> // Gallery
> private double budget;
>
> public boolean addCar( Car aCar ) {
>     if( searchCar(aCar) || carCount == cars.length
>             || budget < aCar.getPurchasePrice() )
>         return false;
>     cars[carCount] = aCar;
>     carCount++;
>     budget -= aCar.getPurchasePrice();
>     return true;
> }
> public boolean sellCar( String plate, Person newOwner ) {
>     Car soldCar = removeCar(plate);
>     if( soldCar == null )
>         return false;
>     soldCar.setOwner(newOwner);
>     budget += soldCar.getSalePrice();
>     return true;
> }
> ```
>
> Test kodu, bütçeyi aşan bir eklemenin `false` döndüğünü ve ekleme ile satıştan sonra `getBudget()` değerinin beklenen değere eşit olduğunu `if/else` ile denetlemelidir. Bu çözüm ajan tarafından Java ile derlenip çalıştırıldı; bütçe yetmeyen ekleme reddedildi, bütçe ekleme ve satıştan sonra beklenen değerlere ulaştı.

## Dersin Toparlaması

Bu derste nesneler arası ilişkilerin UML'de nasıl gösterildiği ve Java'da nasıl kodlandığı ilerletildi. Önce `main` metodunun sıralı diyagramı çizildi ve kurucu çağrıları, kendine çağrılar ve koşullu mesajların gösterimi pekiştirildi. Ardından sınıf diyagramındaki okların ve çoklukların üye alanları, metot parametrelerini ve dizileri nasıl ima ettiği (gizli bilgi) görüldü. Kişi-araba örneği çift yönlü yapıldı: iki tarafa da üye alan ve get/set eklendi, ilişkiyi tek çağrıyla iki yönde kurma isteği önce sonsuz özyinelemeye ve `StackOverflowError`'a yol açtı, `!= this` denetimiyle çözüldü ve ikinci kurucuya da aynı esneklik verildi. Sonuç olarak çift yönlü ilişkinin güçlü ama zahmetli olduğu, gerekmedikçe tek yönlü kodlanması gerektiği vurgulandı.

Dersin ikinci yarısında kümelenme (zayıf bütün-parça, parça birden çok bütüne ait olabilir) ve bileşim (güçlü bütün-parça, parça aynı anda tek bütüne aittir) tanıtıldı; ikisinin de kodda bütün tarafında bir veri yapısıyla gerçeklendiği söylendi. Galeri örneğinde nesneler bir dizide saklandı: ekleme, iki aşırı yüklenmiş arama, özel konum bulma metodu, kaydırmalı silme ve satış metotları yazıldı, test kodunun kendi kendini denetlemesi gerektiği gösterildi. Derste, ilerleyen haftalarda dizilerin yerine listeler ve haritalar kullanılacağı, testin de birim testi araçlarıyla yapılacağı söylendi; sonraki ders kalıtıma (inheritance) geçilecek noktadan devam edecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
