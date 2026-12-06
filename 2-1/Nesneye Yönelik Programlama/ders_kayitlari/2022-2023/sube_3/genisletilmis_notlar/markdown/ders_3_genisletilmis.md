# Ders 3 Genişletilmiş Notu: Sınıf Tasarımı Uygulaması (Kitap, Raf, Kitaplık) ve Sahiplik İlişkileri: Association ve Dependency

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Eclipse'te Proje ve Paket Oluşturma
- 2. Kitap Sınıfı: Özellikler
- 3. Getter ve Setter Metotları
- 4. Kurucular (Constructor)
- 5. Raf Sınıfı: ArrayList ile Kitap Listesi
- 6. Kitaplık Sınıfı: Klasik Dizi ile Raflar
- 7. Kitaplıkta Kitap Arama ve Rafı Ekrana Yazma
- 8. Ana Sınıf: main Metodu ve Deneme
- 9. Sınıflar Arası İlişkiler ve Association
- 10. Kardinalite ve Gizli Bilgi
- 11. Dependency
- 12. Tek Yönlü Association: Person ve Car
- 13. Sıralama Diyagramı
- 14. Çift Yönlü Association
- Örnek Sorular

## 1. Eclipse'te Proje ve Paket Oluşturma

Dersin ilk yarısı, önceki hafta anlatılan sınıf, nesne, özellik ve metot kavramlarını canlı kod yazarak pekiştirmeye ayrıldı. Hoca IDE olarak Eclipse kullandı. Java platform bağımsız çalıştığı için başka bir IDE de kullanılabilir; fark yalnız kısayollarda ve kullanım alışkanlıklarındadır.

Önce yeni bir Java projesi oluşturuldu. Projenin kaynak kodları `src` klasörüne konur. İleride proje grafik arayüz (GUI) ya da iş parçacıkları (thread) kullanabilir, görseller, belgeler ve jar biçiminde üçüncü parti kütüphaneler içerebilir. Bunların yerleşimi için paket mantığına dikkat etmek gerekir.

Ardından `src` altında `hafta3` adlı bir paket oluşturuldu (ekrandan, 00:05:00). Paket adı serbesttir. Ama bir paketin içindeki sınıfların ortak bir amacı olmalı ve paket buna göre adlandırılmalıdır.

Örnek senaryo şuydu: bir kütüphanede kitaplık vardır, kitaplığın içinde raflar, rafların üzerinde kitaplar dizilidir. Bu yapının nesneye yönelik tarafta nasıl temsil edileceği, kitapların ve rafların özelliklerinin neler olduğu ve birbirlerini nasıl içerdikleri adım adım kuruldu.

## 2. Kitap Sınıfı: Özellikler

İlk sınıf `Kitap` oldu. Bir sınıf tanımlamak için `class` anahtar sözcüğü zorunludur. Eclipse sınıfı kendiliğinden `public` oluşturdu. Sınıflar paket düzeyi, `protected` ya da `private` erişimli de olabilir; bunların örnekleri sonraki haftalarda görülecek. Dosyanın başında, sınıfın hangi pakette olduğu yazılır. Bir sınıf mutlaka bir pakettedir, gerekirse varsayılan pakette.

Önceki haftanın UML diyagramlarını hatırlatan hoca, her sınıfın bir özellik (attribute) alanı ve bir metot alanı olduğunu söyledi. Kitabın özellikleri tartışıldı:

- Kitabın adı. Kitabı diğerlerinden ayırır. Karakter dizisi olduğu için tipi `String`'dir. `String`, `java.lang` paketindeki bir sınıftır.
- Yazarın adı (`String`).
- ISBN numarası (`String`). Hoca bunu kitabın kimlik numarası gibi düşünmeyi önerdi.
- Hangi rafta durduğu (`int`).
- Raftaki sırası (`int`).

Sayfa sayısı, boyut, kâğıt ve kapak türü, yayınevi, baskı sayısı gibi daha pek çok özellik eklenebilirdi. Ama amaç nesnelerin kullanımını göstermek olduğu için örnek sade tutuldu. Raf ve sıra bilgisi, bir kütüphane sisteminde kitabı ödünç almak isteyen kişiye "şu rafa git, şu sırada bulursun" diyebilmek için tutuluyor. Bu iki bilgi değişebilir: kitap başka bir rafa ya da aynı rafta başka bir sıraya taşınabilir.

Özellikler genellikle `private` tanımlanır. Başka bir nesnenin bunlara erişmesi gerekiyorsa getter ve setter metotları kullanılır. Satır sonuna noktalı virgül konur.

```java
package hafta3;

public class Kitap {
    private String kitapAdi;
    private String yazarAdi;
    private String ISBN;
    private int rafNo;
    private int sira;
```

(ekrandan, 00:15:00). Toplamda üçü `String`, ikisi `int` olan beş özellik vardır. Hepsi `private` olduğu için başka bir sınıf (örneğin birazdan yazılacak `Raf`) bunlara doğrudan erişemez.

## 3. Getter ve Setter Metotları

### 3.1 Getter

Genellikle getter ve setter elle yazılmaz, IDE'nin araçlarıyla üretilir. İlk sefer olduğu için hoca birini elle yazdı. Dışarıdan erişilebilmesi için `public` tanımlanır. Metot bildirimi C'deki fonksiyon prototipine benzer: önce dönüş tipi, sonra ad, sonra parantez.

Getter'ın adı `get` ile başlar, ardından özelliğin adı gelir. İsimlendirme alışkanlığına göre ikinci kelimenin ilk harfi büyütülür: `getKitapAdi`. Büyütülmese de program aynı çalışır, ama bu bir teamüldür. Getter genellikle parametre almaz. Okumanın dışında karmaşık işler yapacak bir metodu başka türlü adlandırmak daha doğrudur.

Gövde yazılmadan önce Eclipse uyarı verir: metot `String` döndüreceğini söylemiştir ama `return` yoktur.

```java
public String getKitapAdi() {
    return kitapAdi;
}
```

Bu metot `Kitap` sınıfının bir metodu olduğu için `kitapAdi` `private` olsa bile ona doğrudan erişebilir. Hoca, tam doğru bir benzetme olmadığını belirterek, sınıfın özelliklerinin o sınıfın bütün metotlarında global değişken gibi kullanılabildiğini söyledi.

### 3.2 Setter ve `this`

Setter değeri "yazmak" içindir. Genellikle geriye bir şey döndürmez, bu yüzden dönüş tipi `void`'dir. Adı `set` ile başlar ve atanacak değeri parametre olarak alır. Hoca önce parametreye farklı bir ad verdi (`kitapIsmi`), sonra alışılmış biçime geçti: parametrenin adı da özelliğin adıyla aynı olur.

İki aynı ad görsel bir karışıklık doğurur. Metodun içinde bulunduğu nesnenin özelliğini belirtmek için `this` anahtar sözcüğü kullanılır:

```java
public void setKitapAdi(String kitapAdi) {
    this.kitapAdi = kitapAdi;
}
```

(ekrandan, 00:25:00). Başında `this` olan, bu sınıfın özelliği olan `kitapAdi`'dir; diğeri parametredir.

Varsayılan beklenti bir sınıfın getter ve setter'larının yazılmasıdır. Ama bazen kurucunun yapısı gereği setter'a hiç gerek olmayabilir, ya da özellik `public` olduğu için doğrudan erişilir.

### 3.3 Eclipse ile otomatik üretim

Eclipse, tanımlanıp hiç kullanılmayan özelliklerin altını sarıyla çizer. Diğer dört özelliğin getter ve setter'ları `Source > Generate Getters and Setters` ile üretildi. Pencerede yalnız henüz getter/setter'ı olmayan özellikler listelenir; her biri için yalnız getter ya da yalnız setter da seçilebilir. Hoca hepsini `public` olarak üretti.

> **Hocanın vurgusu:** Anlaşılmayan bir yer olduğunda mutlaka sorun; bu konular önemli.

## 4. Kurucular (Constructor)

Bir sınıftan bir örnek (instance), yani nesne üretmek için o sınıfın kurucusu kullanılır. Kurucu, sınıfın adıyla aynı adı taşıyan metottur. Dışarıdan nesne üretilebilsin diye `public` yazılır.

### 4.1 Varsayılan kurucu

Hiç parametre almayan kurucuya varsayılan kurucu (default constructor) denir:

```java
public Kitap() {

}
```

**Soru:** İçinde hiçbir şey yapılmayan bu da bir metot mu? **Cevap:** Evet, bir metottur. Çağrıldığında `Kitap` sınıfından bir nesne üretilir, ama hiçbir özelliği atanmamıştır. Özellikler sonradan setter'larla atanabilir.

### 4.2 Aşırı yüklenmiş kurucular

Aynı adda ikinci bir parametresiz kurucu yazılırsa Eclipse hata verir. Ama farklı parametreli aynı adlı metotlar olabilir. Hoca, bir kitabın en az adı, yazarı ve ISBN'i girilerek oluşturulmasını isteyen bir senaryo için üç parametreli bir kurucu yazdı. Sonra beş özelliğin hepsini alan kurucuyu `Source > Generate Constructor using Fields` ile üretti:

```java
public Kitap() {

}

public Kitap(String kitapAdi, String yazarAdi, String ISBN) {
    this.kitapAdi = kitapAdi;
    this.yazarAdi = yazarAdi;
    this.ISBN = ISBN;
}

public Kitap(String kitapAdi, String yazarAdi, String ISBN, int rafNo, int sira) {
    this.kitapAdi = kitapAdi;
    this.yazarAdi = yazarAdi;
    this.ISBN = ISBN;
    this.rafNo = rafNo;
    this.sira = sira;
}
```

(ekrandan, 00:30:00). Eclipse otomatik üretirken kurucunun başına `super()` çağrısını da ekledi. Hoca bunun kalıtım konusunda anlatılacağını söyleyip sildi. Eclipse'in `iSBN` biçiminde küçük harfle ürettiği adı da kısaltma olduğu için büyük harfe çevirdi.

İki parametreli kurucu arasındaki fark şudur: varsayılan kurucuyla hiçbir özellik atanmamış bir nesne çıkar. Üç parametreli kurucuyla ad, yazar ve ISBN atanır; raf numarası ve sıra hâlâ atanmamıştır ve setter'larla verilebilir. Beş parametreli kurucuyla bütün özellikler baştan atanır.

Eğer sınıfın tek kurucusu beş parametreli olan olsaydı bu, "kitap üretmek istiyorsan bütün bilgilerini bilmen gerekir" demek olurdu. Varsayılan kurucu ise kitap hakkında hiçbir şey bilmeden nesne üretmeye, bilgiler öğrenildikçe setter'larla doldurmaya izin verir.

Bu noktada sınıfta üç şey görülmüştür: özelliklerin tanımı, yazma ve okuma için setter/getter ve nesne üretmek için kurucular. `Kitap` sınıfı çalıştırılamaz, çünkü `main` metodu yoktur. Bir projede `main` metodu içeren bir sınıf olmalı; çalışma oradan başlar.

## 5. Raf Sınıfı: ArrayList ile Kitap Listesi

İkinci sınıf `Raf` oldu, yine `hafta3` paketinde. Hoca bu haftayı, programlamayı hiç bilmeyen birine anlatır gibi en temel düzeyde anlattığını, sonraki haftalarda daha hızlı ilerleneceğini söyledi.

Rafı raf yapan şey üzerindeki kitaplardır. Yani rafın temel özelliği hangi kitapları barındırdığıdır. Bu, C'deki gibi köşeli parantezle erişilen bir dizi olabilirdi. Hoca burada Java'nın hazır koleksiyonlarından `ArrayList`'i seçti. `ArrayList`, `java.util` paketindedir; bellek düzeni dizilere benzer, ama kendi metotları vardır. Kullanmak için `import java.util.ArrayList;` yazılır. Eclipse, sınıf adına tıklandığında içe aktarmayı kendisi önerir.

<!-- BELİRSİZ: Hoca "liste" diye bir yapının eskidiğini, yerine ArrayList kullanıldığını söyledi; hangi sınıfı kastettiği altyazıdan net değil. -->

Açılı parantez içine listenin eleman tipi yazılır. `ArrayList<String>` her elemanı `String` olan bir liste demektir. Rafın her elemanı kitap olacağı için kendi yazdığımız sınıf da buraya yazılabilir: `ArrayList<Kitap>`. Tanım, `int a;` ya da `String isim;` gibi sıradan bir değişken tanımına benzer: tip, ardından değişkenin adı.

```java
package hafta3;

import java.util.ArrayList;

public class Raf {
    private ArrayList<Kitap> kitaplar;

    public Raf() {
        this.kitaplar = new ArrayList<>();
    }
```

(ekrandan, 00:50:00).

### 5.1 Listenin ilklendirilmesi

`ArrayList` de bir sınıftır, dolayısıyla kullanılmadan önce oluşturulması (construct) gerekir. Bir sınıfın kurucusunun adı sınıfın adıdır; `ArrayList`'in kurucusu da `ArrayList()`'tir. Bu iş `Raf`'ın kurucusunda yapıldı: bir raf oluşturulduğunda içine kitap eklenecek liste de oluşturulmalıdır. Kurucu `new` anahtar sözcüğüyle çağrılır. Tanımda eleman tipi yazıldığı için sağ tarafta genellikle tekrar yazılmaz (`new ArrayList<>()`).

Eclipse'te `Ctrl+Space` ile `ArrayList`'in farklı kurucuları görülebilir. Temelde ikisi kullanılır: parametresiz kurucu ve başlangıç kapasitesi alan kurucu.

### 5.2 Kitap ekleme

```java
public void kitapEkle(Kitap ktp) {
    kitaplar.add(ktp);
}
```

`kitaplar`'dan sonra nokta konunca `ArrayList`'in metotları listelenir: belli bir indise ekleme, listeyi temizleme (`clear`), bir elemanı içeriyor mu (`contains`), boş mu (`isEmpty`), üzerinde dönen bir yineleyici (`iterator`), silme, boyut (`size`), verilen kurala göre sıralama, bütün elemanları `String` olarak yazma gibi. Hoca, `ArrayList` kullanmanın amacının zaten tanımlanmış nesneleri yeniden kullanmak (reusability) olduğunu vurguladı.

`add` metodu `boolean` döndürür: eklenebildiyse `true`, eklenemediyse `false`. Hoca bunu göstermek için metodu önce `boolean` döndüren biçimde de yazdı:

```java
public boolean kitapEkle(Kitap ktp) {
    boolean tmp = kitaplar.add(ktp);
    return tmp;
}
```

Bu iki satır tek satırlık `return kitaplar.add(ktp);` ile aynı işi yapar. Son halde metot `void` bırakıldı.

> **Ders sonrası not:** Hoca `boolean` için "1 ya da 0 değeri alan bir veri tipi" dedi. Java'da `boolean` yalnız `true` ve `false` alır; C'den farklı olarak sayıya ya da sayıdan `boolean`'a dönüştürülemez.

### 5.3 Kitap silme: iki farklı `remove`

Silmede de bir sonuç döndürmek mantıklıdır, çünkü raftan silinmek istenen kitap rafta olmayabilir. `ArrayList`'in iki temel `remove` metodu vardır (ekrandan, 00:50:00):

- `remove(Object o) : boolean`: elemanın kendisi verilir; bulup sildiyse `true` döner.
- `remove(int index) : Kitap`: listedeki sıra numarası (indis) verilir; silinen elemanın kendisi döner.

Hoca aynı adla iki metot yazdı. İndisli olanı önce `boolean` döndürecek biçimde yazınca Eclipse hata verdi; dönüş tipi `Kitap` yapıldı:

```java
public boolean kitapSil(Kitap ktp) {
    return kitaplar.remove(ktp);
}

public Kitap kitapSil(int sira) {
    return kitaplar.remove(sira);
}
```

Böylece `Raf` sınıfının bir özelliği, bir kurucusu, bir ekleme ve iki silme metodu oldu.

**Soru:** Silinen kitabın geri döndürülmesi ne işe yarar? **Cevap:** Örneğin rafın 7. sırasını boşaltmak isteyen biri oradaki kitabın adını, yazarını, ISBN'ini bilmiyor olabilir. Kitabı çekip yerine başka bir şey koyduğunda elinde çektiği kitap kalır. Geri dönen nesne sayesinde kitabın bilgileri kaybolmaz; başka bir rafa yerleştirilebilir. İstenmezse dönen değer kullanılmaz.

**Soru:** `ArrayList`'in bir boyut sınırı var mı? **Cevap:** Boyutu dinamiktir; sanal makinenin izin verdiği kadar büyür. İstenirse başlangıç kapasitesi verilebilir, örneğin `new ArrayList<>(17)`. Parametre verilmezse büyüme arka planda kendiliğinden yönetilir.

> **Ders sonrası not:** Başlangıç kapasitesi bir üst sınır değildir. Kapasite dolduğunda `ArrayList` kendiliğinden büyür; yalnız başlangıçtaki iç dizi boyutunu belirler.

### 5.4 Kurucularla ilgili sorular

**Soru:** Birden çok kurucu hangi durumda kullanılır? **Cevap:** Hoca bir kütüphaneye 300 koli kitap geldiğini düşündürdü. Koliler açılıp hangi kitapların geldiği önce sisteme girilecekse, henüz raflara yerleştirilmemiş kitaplar için ad-yazar-ISBN alan kurucu kullanılır; raf ve sıra numarası kitap rafa konunca setter'la verilir. Koliden bir kitap çekip doğrudan rafına yerleştirmek isteniyorsa beş parametreli kurucu kullanılır. Kitaplar daha gelmemiş ama sayısı biliniyorsa nesneler varsayılan kurucuyla oluşturulup sonradan doldurulabilir.

**Soru:** Kurucu parametrelerine varsayılan değer verilebilir mi, örneğin çağrıda sıra verilmezse 1 olsun? **Cevap:** Hoca önce bunun kötü bir durum olmadığını, farklı kurucuların esneklik sağladığını belirtti. Sonra böyle bir tanımın `static` anahtar sözcüğüyle yapılması gerektiğini, bir özellik bütün kitaplar için aynıysa `static` olması gerektiğini söyledi.

> **Ders sonrası not:** Java'da metot ya da kurucu parametrelerine varsayılan değer verilemez (C++ ve Python'dan farklı olarak). Aynı etki ya aşırı yükleme ile (parametresi eksik kurucunun eksik değeri kendisi vermesi) ya da alana ilk değer vererek (`private int sira = 1;`) sağlanır. `static` ise farklı bir kavramdır: alanın tek bir kopyası olur ve bütün nesnelerce paylaşılır; her nesneye ayrı bir başlangıç değeri vermez.

## 6. Kitaplık Sınıfı: Klasik Dizi ile Raflar

Aradan sonra üçüncü sınıf `Kitaplik` yazıldı. Kitaplığı kitaplık yapan şey raflardır. Bu kez raflar, hoca ilkel tarafı da görülsün istediği için klasik dizi mantığıyla tutuldu. Tanımda boyut belirtilmez:

```java
public class Kitaplik {

    Raf raflar[];
```

Bu, `int a[];` gibi bir dizi tanımından farksızdır; yalnız her eleman `Raf`'tır. Hoca, Java tarafında bu yapının çok kullanılmadığını, liste yapılarının tercih edildiğini belirtti.

### 6.1 Kurucu ve iç içe ilklendirme

Dizinin boyutu oluşturma anında söylenmelidir. Bu yüzden kurucu, kitaplığın kaç raftan oluştuğunu parametre alır:

```java
public Kitaplik(int rafSayisi) {
    raflar = new Raf[rafSayisi];
    for(int i = 0; i < rafSayisi; i++)
        raflar[i] = new Raf();
}
```

(ekrandan, 01:25:00). İki aşama vardır. `new Raf[rafSayisi]` yalnız diziyi oluşturur; içinde `rafSayisi` kadar `Raf` yeri vardır. Ama bu rafların her biri de ayrıca kurulmalıdır. Örneğin 30 raf için tek tek yazmak yerine bir `for` döngüsünde her `raflar[i]` için `new Raf()` çağrılır. `Raf`'ın kurucusu da kendi içinde `kitaplar` listesini oluşturur. Yani iç içe geçmiş bir kurulum zinciri vardır: kitaplık → raf dizisi → her raf → her rafın kitap listesi.

### 6.2 Kitap ekleme

`Kitaplik` sınıfının `kitapEkle` metodu `Raf`'taki aynı adlı metotla karışmamalıdır. Farklı sınıfların aynı adlı metotları olabilir; hangi sınıfın nesnesi üzerinden çağrıldıysa onun kodu çalışır.

```java
public void kitapEkle(Kitap ktp) {
    raflar[ktp.getRafNo()].kitapEkle(ktp);
}
```

(ekrandan, 01:25:00). Kitabın hangi rafa konacağı bilgisi kitabın içindedir. Bu yüzden eklemeden önce kitabın raf numarası ya setter ile ya da raf numarasını alan kurucuyla atanmış olmalıdır. `ktp.getRafNo()` örneğin 3 döndürürse `raflar[3]` bir `Raf` nesnesidir ve onun `kitapEkle` metodu çağrılır.

### 6.3 Kitap silme ve indis bulma

Silmede sildiğimiz kitabın hangisi olduğunu bilmek istediğimiz için dönüş tipi `Kitap` seçildi. Elimizde kitabın bütün bilgileri vardır. Önce kitabın hangi rafta olduğu `getRafNo()` ile bulunur. Sonra o raftaki indisli `kitapSil` çağrılmalıdır, çünkü `Kitap` döndüren odur.

Burada önemli bir ayrım yapıldı: kitabın `sira` özelliği ile rafın `ArrayList`'indeki indisi örtüşmek zorunda değildir. `sira`, programı kullanan kişi için anlamlı bir bilgidir. İndis ise kitabın listeye konduğu yerdir ve programcı için anlamlıdır. Bu yüzden indis ayrıca bulunmalıdır.

Hoca kolay yolu seçti: `Raf` sınıfındaki `kitaplar` alanını `private`'tan `public`'e çevirdi. Böylece `Kitaplik` içinden `kitaplar` listesine erişilip `indexOf` ile indis bulunabildi:

```java
public Kitap kitapSil(Kitap kitap) {
    return raflar[kitap.getRafNo()].kitapSil(raflar[kitap.getRafNo()].kitaplar.indexOf(kitap));
}
```

(ekrandan, 01:35:00). İstenirse doğrudan `kitapSil(kitap)` çağrılıp sonuç `boolean` döndürülebilir. O durumda silinen kitaba artık erişilemez; burada kitabın kaybolmaması istendiği için indisli yol seçildi.

## 7. Kitaplıkta Kitap Arama ve Rafı Ekrana Yazma

### 7.1 `kitapAra`: iç içe döngü ve for-each

Kitaplıkta bir kitabın gerçekten olup olmadığı bilinmek istenir; bulunursa diğer bilgileri de dönsün. Arama kitabın adıyla yapılır. Bulunamazsa geriye `null` döner; `Kitap` bir nesne olduğu için bu "bulamadım" anlamına gelir.

Raflar dizisinin her elemanında bir `ArrayList` vardır. Arama, dizinin içinde liste olduğu için matris taraması gibi düşünülür: önce dizinin ilk elemanına gelinir, onun listesinde aranır; bulunamazsa ikinci elemana geçilir, ve böyle devam edilir. Bu, iç içe iki döngü demektir.

Dış döngü klasik `for`'dur; dizinin boyu `raflar.length` ile alınır. Klasik `for`'da başlangıç, bitiş ve artış istenildiği gibi değiştirilebilir (0 yerine 7'den başlamak, `i += 2` ile çift indisleri dolaşmak gibi). Her eleman sırayla dolaşılacaksa koleksiyonlar için Java'da özel bir döngü vardır: for-each. Eclipse'te `foreach` yazılınca söz dizimi gelir. Her döngüde listenin bir elemanı döngü değişkenine (burada `ktp_temp`) atanır.

```java
public Kitap kitapAra(String kitapismi) {
    for(int i = 0; i < raflar.length; i++)
        for (Kitap ktp_temp : raflar[i].kitaplar)
            if(ktp_temp.getKitapAdi().compareTo(kitapismi) == 0)
                return ktp_temp;
    return null;
}
```

(ekrandan, 01:35:00). Karşılaştırma `compareTo` ile yapılır: iki `String` eşitse 0, değilse farklı değerler döner. Sonuç 0 ise kitap bulunmuştur ve döndürülür. İki döngünün tamamı dolaşılıp bulunamazsa sona `return null;` yazılmalıdır. Bu satır yokken Eclipse hata verdi, çünkü o yolda metot hiçbir şey döndürmüyordu.

**Soru:** `String`'leri karşılaştırırken doğrudan eşitlik (`==`) kullanabilir miyiz? **Cevap:** Eşitlikle karşılaştırma her zaman doğru sonuç vermeyebilir; nedenleri ileride konuşulacak. En doğrusu karşılaştırma metodunu kullanmaktır.

> **Ek bilgi (derste anlatılmadı):** `==` iki `String` referansının aynı nesneyi gösterip göstermediğini karşılaştırır, içeriği değil. Aynı içerikli iki farklı `String` nesnesi için `==` `false` verebilir. İçerik karşılaştırması için `equals` ya da `compareTo(...) == 0` kullanılır.

**Soru:** `ArrayList` yerine klasik dizi kullanırsak for-each kullanabilir miyiz? **Cevap:** Hoca "cast ederek" kullanılabileceğini, ama for-each'in daha çok liste tipindeki verilerle kullanıldığını söyledi. Klasik dizi tanımını yalnız ilkel taraf görülsün diye yazdığını, listeler daha etkili olduğu için genelde onların kullanıldığını ekledi.

> **Ders sonrası not:** Hoca for-each'in dizilerde "cast ederek" kullanılabileceğini söyledi. Java'da for-each dizilerde de dönüştürme gerekmeden doğrudan çalışır: `for (Raf r : raflar) { ... }`.

### 7.2 `rafGoster`: ekrana yazdırma

Bir rafın içindeki kitapları ekrana yazan, geriye değer döndürmeyen bir metot yazıldı. Hangi rafın gösterileceği parametre olarak verilir.

Java'da C'deki `printf`'in karşılığı olarak `System.out.println` kullanılır. `println`, verilen `String`'i yazdıktan sonra yeni satıra geçer; `print` geçmez. Bu artık bir fonksiyon değil, `System.out` nesnesinin bir metodudur. Java'da `String` birleştirme `+` işleciyle yapılır. Sütunlar arasında C'deki gibi `\t` (sekme) kullanılır.

```java
public void rafGoster(int rafNo) {
    System.out.println(rafNo + ". rafta bulunan kitaplar aşağıki gibidir...");
    System.out.println("Kitap Adı\t\t\tYazar\t\t\tISBN");
    for(int i = 0; i < raflar[rafNo].kitaplar.size(); i++)
        System.out.println(raflar[rafNo].kitaplar.get(i).getKitapAdi() + "\t"
            + raflar[rafNo].kitaplar.get(i).getYazarAdi() + "\t"
            + raflar[rafNo].kitaplar.get(i).getISBN());
}
```

İlk iki satır ve döngü başlığının başı karededir (ekrandan, 01:40:00); döngünün tamamı karede görünmüyor, hocanın anlatımına göre kuruldu (ara adım eklendi). Burada klasik `for` kullanıldı; for-each ile de yazılabilirdi.

Hoca iki boyut ifadesini karşılaştırdı:

- `raflar.length`: `raflar` ilkel anlamda bir dizidir; `length` bir alandır, parantez almaz.
- `raflar[rafNo].kitaplar.size()`: `kitaplar` bir `ArrayList`'tir; `size()` bir metottur, parantezden anlaşılır.

Değişken adları C'deki gibi büyük-küçük harfe duyarlıdır (`rafNo` ile `rafno` farklıdır).

> **Ders sonrası not:** Hoca `length` için "static attribute" dedi. `length` her dizi nesnesinin kendi, değiştirilemez (`final`) alanıdır; `static` değildir.

Rafta hiç kitap yoksa yalnız başlık satırları yazılır. Hoca, başlangıçta `size() == 0` kontrolüyle "bu rafta hiç kitap yoktur" yazdırmanın daha iyi bir tasarım olacağını, bunu evde denemeyi önerdi. Ayrıca kitaplığa `rafEkle` ve `rafSil` metotları eklemeyi de alıştırma olarak önerdi.

## 8. Ana Sınıf: main Metodu ve Deneme

Son sınıf `AnaSinif` oldu ve `main` metodu içerdi. `main` metodu `static`'tir, geriye değer döndürmez ve `String` dizisi biçiminde bir argüman listesi alır. Kod komut satırından parametrelerle çalıştırıldığında bu argümanlar kullanılabilir; derste editörden çalıştırıldığı için kullanılmadı. Proje `main` metodunun olduğu yerden başlar. Önce yalnız `Hello World!` yazdırıldı; diğer sınıflar kullanılmadığı için başka çıktı yoktu.

Kitaplık nesnesi raf sayısı parametresiyle oluşturuldu. Kitaplık nesnesi üzerinden yazılan `kitapAra`, `kitapEkle`, `kitapSil`, `rafGoster` metotları ve Java'nın her nesneye sağladığı metotlar görülebilir. Kitaplığa kitap eklerken raf ve kitap ayrıntısı kullanıcıdan soyutlanmış olur.

`Kitap ktp1, ktp2, ktp3;` yalnız bir tanımdır. Bu nesneler `new` ve kurucu ile ilklendirilmeden metotları çağrılırsa `NullPointerException` alınır; Eclipse bazen ilerlemeye bile izin vermez.

> **Hocanın vurgusu:** Bir nesneyi kullanmadan önce mutlaka `new` ile ilklendirin; yoksa `NullPointerException` alırsınız.

Üç kitap, üç farklı kurucuyla oluşturuldu:

```java
public class AnaSinif {

    public static void main(String[] args) {
        int rafSayisi = 5;
        Kitaplik kitaplik = new Kitaplik(rafSayisi);

        Kitap ktp1, ktp2, ktp3;

        ktp1 = new Kitap("Pera Palas'ta Gece Yarısı", "Charles King", "978-605-105-148-2", 1, 1);
        ktp2 = new Kitap("Ali Emiri'nin İzinde", "Serhat Tayşi", "978-975-263-956-0");
        ktp2.setRafNo(1);
        ktp2.setSira(0);
        ktp3 = new Kitap();
        ktp3.setKitapAdi("Bir Türk Ailesinin Öyküsü");
        ktp3.setYazarAdi("İrfan Orga");
        ktp3.setISBN("978-975-289-567-6");
        ktp3.setRafNo(2);
        ktp3.setSira(2);

        kitaplik.kitapEkle(ktp1);
        kitaplik.kitapEkle(ktp2);
        kitaplik.kitapEkle(ktp3);
```

(ekrandan, 02:00:00). İlk kitap bütün bilgileriyle oluşturuldu. İkincinin raf ve sıra numarası sonradan setter'larla verildi. Hoca, Java'da da dizilerin C'deki gibi sıfırdan başladığını hatırlattı. Üçüncü kitap varsayılan kurucuyla boş oluşturulup bütün bilgileri setter'larla girildi.

Kurucu ve setter'lar çalıştığında kitapların raf bilgisi belli olur, ama kitaplar henüz raflara yerleşmemiştir. Yerleştirmek için `kitaplik.kitapEkle(...)` çağrılır. Bu çağrı rafın `kitapEkle` metodunu, o da rafın `ArrayList`'ine `add` işlemini çalıştırır.

### 8.1 Çıktı ve kitabın başka rafa taşınması

`kitaplik.rafGoster(1)` çağrısının ekrandaki çıktısı (ekrandan, 02:00:00):

```text
1. rafta bulunan kitaplar aşağıki gibidir...
Kitap Adı			Yazar			ISBN
Pera Palas'ta Gece Yarısı	Charles King	978-605-105-148-2
Ali Emiri'nin İzinde	Serhat Tayşi	978-975-263-956-0
```

Hoca hizalamayla uğraşmadı; bir kitap adında görüntü düzgün olsun diye ek bir `\t` koydu (ekrandan, 02:00:00 karesinde ikinci kitabın adında `\t` görünür).

Sonra birinci raftaki ikinci kitap silindi ve silmeden önce ve sonra raf yazdırıldı; kitabın listeden çıktığı görüldü. Ardından `kitapSil`'in döndürdüğü kitap bir değişkene alındı, raf numarası 2, sırası 0 yapıldı. İlk denemede kitap ikinci rafta görünmedi. Hoca bunun nedenini açıkladı: yalnız raf numarasını değiştirmek yetmez, kitabın yeni rafa `kitapEkle` ile ayrıca eklenmesi gerekir. Kod şu biçimi aldı (adımlar anlatımdan kuruldu):

```java
Kitap tmp = kitaplik.kitapSil(ktp2);
tmp.setRafNo(2);
tmp.setSira(0);
kitaplik.kitapEkle(tmp);
kitaplik.rafGoster(1);
kitaplik.rafGoster(2);
```

Bu düzeltmeden sonra birinci rafta yalnız ilk kitap kalır, ikinci rafta iki kitap görünür. Var olmayan 4. rafta hiçbir kitap olmadığı için yalnız başlık satırları yazıldı. Hoca bu tür denemelerle (raf ekleme, raf silme gibi) olayın kafada daha iyi canlanacağını söyledi.

Bu bölümdeki sınıflar tek dosyada birleştirilip Java ile çalıştırıldı; yukarıdaki çıktılar ve taşıma sonrası durum doğrulandı.

## 9. Sınıflar Arası İlişkiler ve Association

İkinci aradan sonra slaytlarla derse devam edildi (slaytlar: Nesneye Yönelik Programlama Hafta 3). Önceki derste kurucular ve aşırı yüklenmiş metotlar anlatılmıştı. Bu derste sınıflar ve nesneleri arasındaki ilişkilere geçildi: association, dependency, aggregation, composition ve inheritance. Bu derste association ve dependency işlendi.

Association Türkçede sahiplik olarak çevrilir. Slayttaki ifade: "The essence of association is ownership (SAHİPLİK)." (ekrandan, 02:15:00). Sabahki örnekte de bu görüldü: `Raf` sınıfı kitaplara sahipti.

UML'de bir sınıfın özellikleri arasında ilkel bir tip değil de başka bir sınıfın tipi yer alıyorsa iki sınıf arasında association vardır. İlişkiye bir ad verilir ve düz çizgili okla gösterilir. Okun yönü kimin kime sahip olduğunu gösterir: A'dan B'ye bir association oku varsa A, B'ye sahiptir. Bu, A'nın bir örneğinin B'nin bir örneğine doğrudan mesaj gönderebilmesi anlamına gelir. İlişki çift yönlü de olabilir; A'nın B'ye, B'nin de A'ya sahipliği olabilir. Bu karmaşık bir yapıdır ve her zaman değil ama bazen problemi zorlaştırır.

Slayttaki örnek:

```text
+----------+  1      gives      *  +-------+
| Customer | ----------------------> | Order |
+----------+                      +-------+
```

(ekrandan, 02:15:00).

## 10. Kardinalite ve Gizli Bilgi

### 10.1 Kardinalite

Kardinalite, bir sınıfın bir örneğinin diğer sınıftan kaç tane barındırabileceğini gösterir. İlişki çizgisinin üzerine ilişkinin adı ve uçlara `1`, `*`, `0..1` gibi değerler yazılır.

- `*`: sıfır ya da N tane. Yukarıdaki örnekte bir müşterinin N tane siparişi olabilir; N'nin içinde 0 da 350 de vardır.
- `1..*`: en az bir. "Bize en az bir sipariş vermeden müşteri sayılmaz" diye bir senaryo varsa bu yazılır.
- `1`: yalnız bir.
- Alt ve üst sınır birlikte yazılabilir, örneğin en az 1, en çok 11.

Uçlardaki değerlerin yeri önemlidir. Örnekte `1` ile `*` yer değiştirilirse "bir sipariş N tane müşteri tarafından verilmiş" anlamı çıkar: tek bir hamburger siparişine 30 müşteri sahipmiş gibi. Bu örnekte mantıksızdır, ama bazı durumlarda uygun olabilir. Mantığı iyi kurmak gerekir.

Hoca alt ve üst sınır için futbol takımı örneğini verdi. Sahada bir takımdan en çok 11 kişi olur. Kırmızı kartlarla oyuncu sayısı düşebilir; futbol kurallarına göre takımda 7 kişinin altına düşülürse maç oynanamıyorsa kardinalite `7..11` yazılmalıdır.

Sahip olmak, kod düzeyinde genellikle sahip olunan nesnelerin bir dizi ya da liste halinde sahip olan sınıfın içinde bulunması demektir.

### 10.2 Gizli bilgi (hidden information)

İlişkinin hangi özellikle gerçeklendiğini UML diyagramında göstermek zorunlu değildir; buna gizli bilgi (hidden information) denir. İstenirse açıkça da gösterilebilir (ekrandan, 02:20:00):

```text
+----------+  1      gives      *  +-------+
| Customer | ----------------------> | Order |
+----------+                      +-------+

+-------------------+  1           *  +-------+
| Customer          | -----------------> | Order |
+-------------------+                 +-------+
| - orders[] : Order |
+-------------------+
```

İkinci gösterimde `Customer`'ın `orders` adlı, `private`, her elemanı `Order` olan bir dizisi olduğu açıkça yazılmıştır. Bir sınıfın özellikleri arasında başka bir sınıf görülüyorsa iki sınıf arasında association vardır. Hoca, aynı kavramı sabahki örnekte `Raf` sınıfının özelliği olarak kitapların listesini kullanırken uyguladığımızı hatırlattı.

Slayttaki diğer gösterimlerde de (bir A nesnesinin iki B nesnesine sahip olması, aggregation ve composition için elmas sembolleri gibi) bilgi saklanabilir ya da açıkça gösterilebilir. Association'da özellik, dependency'de metot içindeki kullanım gösterilmeyebilir; aggregation, composition ve kalıtım için de aynısı geçerlidir.

<!-- BELİRSİZ: Kardinalite ve gizli bilgi seçenekleri slaytının tamamı ile aggregation/composition elmaslı gösterimin olduğu slayt karelerde görünmüyor; yalnız anlatımdan aktarıldı. -->

## 11. Dependency

Dependency, bağımlılık ilişkisidir. Association'da sahip olunan sınıfın adı özellikler alanında görülür. Dependency'de ise bağımlı olunan sınıfın adı metotlar alanında, bir metodun parametresi ya da dönüş tipi olarak görülür. Genellikle kalıcı bir sahiplik olmadan, geçici kullanımlar ve parametre aktarımı için kullanılır.

UML'de dependency kesik çizgili okla gösterilir; association'daki ok ise düz çizgilidir. Hocanın gösterdiği örnekte A sınıfının özellikleri gizlenmişti, metotlar alanında `private` bir metodun parametresi olarak B sınıfı geçiyordu. Bu durumda ilişki dependency'dir.

<!-- BELİRSİZ: A ve B sınıflı dependency örneği slaytındaki metot imzası karede görünmüyor. -->

UML sınıf kutusu üç bölüme ayrılır: en üstte sınıfın adı, ortada özellikler, en altta metotlar.

## 12. Tek Yönlü Association: Person ve Car

### 12.1 UML diyagramı

Slayttaki diyagram `nyp02` paketindeki üç sınıfı gösterir (ekrandan, 02:25:00):

```text
Paket: nyp02

+-----------------------------+
| Person                      |
+-----------------------------+
| - name : String             |
| - car : Car                 |
+-----------------------------+
| + Person( name : String )   |
| + getName( ) : String       |
| + getCar( ) : Car           |
| + setCar( Car )             |
| + introduceSelf( ) : String |
+-----------------------------+

+--------------------+      +------------------------+
| MainProgram01      |      | Car                    |
+--------------------+      +------------------------+
|                    |      | - plate : String       |
+--------------------+      +------------------------+
| + main( String[] ) |      | + Car( String )        |
+--------------------+      | + getPlate( ) : String |
                            +------------------------+
```

İlişkiler tablo olarak:

| Kaynak | Hedef | Çizgi | Ad / kardinalite | Anlamı |
|---|---|---|---|---|
| Person | Car | düz ok | owns; Person ucunda `1`, Car ucunda `0..1` | Bir kişi 0 ya da 1 arabaya sahiptir |
| MainProgram01 | Person | kesik ok | — | Dependency |
| MainProgram01 | Car | kesik ok | — | Dependency |

`MainProgram01`'in hiç özelliği yoktur, ama `main` metodu vardır. `main` görüldüğünde programın akışının bu sınıftan başlayacağı anlaşılır. Kutunun sol üstündeki `nyp02` paket adıdır.

### 12.2 Diyagramın okunması

`Person` sınıfının `String` tipinde bir adı ve `Car` tipinde bir arabası vardır. `Car` başka bir sınıf olduğu için bu bir association'dır ve düz okla gösterilir. Bir kişinin 0 ya da 1 arabası olabilir. Hoca gerçek hayatta birden çok arabası olanlar olabileceğini, ama örnek için böyle bir sınır konduğunu belirtti. Okun yönü `Person`'dan `Car`'a doğrudur; yani `Person`, `Car`'a sahiptir. Ok ters olsaydı `Car`, `Person`'a sahip olurdu. Özellikler alanındaki `- car : Car` satırı yazılmasa da ilişki oktan anlaşılırdı (gizli bilgi).

`Person`'ın kurucusu kişinin adını alır; yani varsayılan kurucu yoktur, kişiyi oluşturmak için adını vermek zorunludur. `getName` vardır, ama `setName` yoktur.

**Soru (hocanın sorusu):** `setName` neden yok? **Cevap:** Varsayılan kurucu olsaydı adı sonradan atamak için `setName` gerekirdi. Burada ad kurucuda zorunlu olarak verildiği için gerek yoktur; ad sonradan `getName` ile okunur. Kişinin adı değişebiliyorsa (örneğin mahkeme kararıyla) `setName` yine gerekebilir, ama bu örnekte kullanılmamış.

`getCar` kişinin arabasını (varsa) döndürür, `setCar` kişiye bir araba verir. `introduceSelf` kişiyi tanıtan bir `String` döndürür: "benim adım şu, şu plakalı arabam var" gibi.

`Car` sınıfının `private`, `String` tipinde bir plakası vardır. Kurucusu bir `String` alır; UML'de parametrenin adı yazılmadan yalnız tipi yazılabilir. `getPlate` plakayı döndürür.

`MainProgram01` ile `Person` ve `Car` arasındaki kesik oklar dependency gösterir: bu sınıflar `MainProgram01`'in özellikleri arasında değil, metodunun içinde kullanılır.

**Soru:** Dependency'nin nasıl kullanıldığı diyagramda yazmıyor, göremiyorum. **Cevap:** Bu bilgi gösterilmeyebilir de gösterilebilir de. Okun biçimi ve yönünden anlaşılır.

### 12.3 Kod

Slayttaki `Person` sınıfı (ekrandan, 02:30:00):

```java
package nyp02;
public class Person {
    private String name;
    private Car car;

    public Person( String name ) {
        this.name = name;
    }
    public String getName( ) { return name; }
    public Car getCar( ) { return car; }
    public void setCar( Car car ) { this.car = car; }

    public String introduceSelf( ) {
        String intro;
        intro = "Hello, my name is " + getName();
        if( car != null )
            intro += "and I have a car with license plate "
                + car.getPlate()+ ".";
        return intro;
    }
}
```

`introduceSelf` içinde ad için `this.name` de yazılabilirdi, çünkü aynı sınıfın içindeyiz; ama getter'ı kullanmak daha iyidir. `car` atanmamışsa (setter hiç çağrılmamışsa) değeri `null`'dur ve kişinin arabası yoktur. `null` değilse plaka da eklenir. Metot ekrana bir şey yazmaz, yalnız bir `String` döndürür; yazdırma `main` içinde `System.out.println` ile yapılır.

> **Ders sonrası not:** Karede slayttaki ikinci `String` parçası `"and I have..."` boşluksuz başlıyor görünüyor; öyleyse çıktıda ad ile "and" bitişik yazılır. `" and I have a car with license plate "` biçiminde başına boşluk konmalıdır.

`MainProgram01`'in `main` metodunda bir kişi ve bir araba oluşturulur, araba kişiye `setCar` ile atanır, kişinin `introduceSelf` sonucu yazdırılır. İkinci bir kişi oluşturulup yalnız kendini tanıtır; ona araba atanmadığı için arabadan söz edilmez.

Hoca örneğin bilerek basit tutulduğunu belirtti. Gerçek hayatta bir araba bir kişinin üzerine kayıtlıysa aynı arabanın başka birine `setCar` ile atanamaması gerekir. Bu tür mantık kuralları şimdilik bir kenara bırakıldı.

## 13. Sıralama Diyagramı

Association'ın akışı bir sıralama (sequence) diyagramıyla gösterildi. Her nesnenin bir yaşam çizgisi vardır; bir metot çağrıldığında o nesnenin etkinlik kutusu başlar.

Önce tek bir `introduceSelf` çağrısının akışı anlatıldı: metot çağrılınca kişinin etkinliği başlar. İçinde aynı sınıfın `getName` metodu çağrıldığı için kişinin kendi içinde iç içe bir etkinlik görünür. Sonra kişinin arabası olup olmadığı kontrol edilir. `null` değilse arabanın `getPlate` metodu çağrılır, arabanın etkinliği başlar ve plaka geri döner. `null` ise akış arabaya gitmeden devam eder. Sonunda `intro` metni geri döner.

Ardından `main`'in tamamını gösteren diyagram anlatıldı (ekrandan, 02:35:00). Mesajlar sırasıyla şöyledir:

```text
Nesneler: :MainProgram | oktay:Person | rover:Car | aziz:Person

1. (dış)        -> :MainProgram   main( String[] )
2. :MainProgram -> oktay:Person   new("Oktay Sinanoğlu")      (dönüş)
3. :MainProgram -> rover:Car      new("34 OS 1934")           (dönüş)
4. :MainProgram -> oktay:Person   setCar( rover )             (dönüş)
5. :MainProgram -> oktay:Person   introduceSelf( )
   5.1 oktay:Person -> oktay:Person   getName( )   (kendi metodunu çağırma)
   5.2 oktay:Person -> rover:Car      [rover != null] getPlate( )   (dönüş)
   5.3 oktay:Person -> :MainProgram   info (dönüş)
6. :MainProgram -> aziz:Person    new("Aziz Sancar")          (dönüş)
7. :MainProgram -> aziz:Person    introduceSelf( )
   7.1 aziz:Person -> aziz:Person     getName( )
   7.2 dönüş
8. :MainProgram -> (dış)          dönüş
```

`main` çağrılınca `MainProgram`'ın yaşam çizgisi başlar. `new` ve kurucu çağrıldığında kişi nesnesinin yaşam döngüsü başlar ve nesne oluşturulunca dönüş yapılır. Hoca, kurucunun bazı durumlarda nesneyi oluşturamayabileceğini, burada başarılı senaryonun gösterildiğini söyledi. Sonra plakası verilerek bir araba nesnesi oluşturulur. Araba `setCar` ile kişiye atanır. `introduceSelf` çağrısında kişi kendi `getName` metodunu çağırır, arabası varsa plakayı alır. Yeni bir nesne üretildiğinde diyagramda aşağıdan değil, yeni bir yaşam çizgisiyle devam edilir. İkinci kişi oluşturulur ve kendini tanıtır. Sonunda `main` bütün işleri bitirip kontrolü bir üst tarafa, işletim sistemine döndürür.

> **Ders sonrası not:** Sıralama diyagramında arabanın plakası `"34 OS 1934"` yazıyor; aynı slayt dizisindeki koddaki plaka `"06 OS 1934"`'tür (ekrandan, 02:45:00). Akış açısından fark yoktur.

## 14. Çift Yönlü Association

### 14.1 Soru iki yönden sorulabilir

Tek yönlü ilişkide bir insan bir arabaya sahipti. Aynı ilişki için iki ayrı soru sorulabilir: "Bu kişinin arabası hangisi?" (soru kişiye yöneltilir) ve "Bu araba kimin?" (soru arabaya yöneltilir). İkisi de aynı ilişkiyi gösterir, ama ilişkinin yönü önemlidir. İkinci soruyu cevaplayabilmek için araba nesnesinin içinde sahibinin bilgisi de tutulmalıdır.

### 14.2 UML diyagramı

`nyp03` paketinde ilişki çift yönlü yapıldı (ekrandan, 02:40:00):

```text
Paket: nyp03

+-----------------------------+   0..1        0..1   +-----------------------------------+
| Person                      | <------------------> | Car                               |
+-----------------------------+                      +-----------------------------------+
| - name : String             |                      | - plate : String                  |
| - car : Car                 |                      | - owner : Person                  |
+-----------------------------+                      +-----------------------------------+
| + Person( name : String )   |                      | + Car( String )                   |
| + getName( ) : String       |                      | + Car( plateNo : String, Person ) |
| + getCar( ) : Car           |                      | + getOwner( ) : Person            |
| + setCar( Car )             |                      | + setOwner( Person )              |
| + introduceSelf( ) : String |                      | + getPlate( ) : String            |
+-----------------------------+                      | + setPlate( String )              |
              ^                                      | + introduceSelf( ) : String       |
              :  (kesik ok, dependency)              +-----------------------------------+
+--------------------+                                             ^
| MainProgram03      | . . . . . . . . . . . . . . . . . . . . . . :
+--------------------+                    (kesik ok, dependency)
| + main( String[] ) |
+--------------------+
```

`Car` sınıfının içinde artık `Person` tipinde `owner` vardır. Okun iki ucunun da ok başlı olmasından ilişkinin çift yönlü olduğu anlaşılır. Okunuşu: bir kişinin hiç arabası olmayabilir ya da en çok bir arabası olabilir; bir arabanın da hiç sahibi olmayabilir (örneğin henüz bayide duran araba) ya da bir sahibi olabilir; birden çok kişi sahibi olamaz.

`Car`'ın artık iki kurucusu vardır: yalnız plaka alan ve hem plaka hem sahip alan. Ayrıca `getOwner`, `setOwner`, `getPlate`, `setPlate` ve `introduceSelf` metotları vardır.

**Soru:** Tek yönlü şemada `Person` ucunda `1` vardı; çift yönlüde neden `0..1` oldu? **Cevap:** Tek yönlü ilişkide yalnız kişiden arabaya bakılır. Ortada olmayan bir kişinin arabası olup olmaması umursanmaz; bir araba birine ait olacaksa o kişi var olmalıdır. Çift yönlüde ise iki tek yönlü ilişki varmış gibi okunur: kişiden arabaya "bir kişi 0 ya da 1 arabaya sahip olabilir", arabadan kişiye "bir arabanın hiç sahibi olmayabilir ya da bir sahibi olabilir". İki tek yönlü association tek bir sembolle gösterilmiş gibi düşünülür.

### 14.3 Kod ve tutarlılık sorunu

Slayttaki kod (ekrandan, 02:45:00):

```java
package nyp03;
public class Car {
    private String plate;
    private Person owner;

    public Car( String plate ) { this.plate = plate; }
    public Car( String plate, Person owner ) {
        this.plate = plate;
        this.owner = owner;
    }
    public void setOwner( Person owner ) { this.owner = owner; }
    public Person getOwner() { return owner; }
    public String getPlate( ) { return plate; }
    public void setPlate( String plate ) { this.plate = plate; }
    public String introduceSelf( ) {
        String intro;
        intro = "[CAR] My license plate is " + getPlate();
        if( owner != null )
            intro += " and my owner is " + owner.getName();
        return intro;
    }
}
```

```java
package nyp03;
public class MainProgram02 {
public static void main(String[] args) {
    Person oktay = new Person("Oktay Sinanoğlu");
    Car rover = new Car("06 OS 1934");
    oktay.setCar(rover);
    rover.setOwner(oktay);
    System.out.println( oktay.introduceSelf() );
    System.out.println( rover.introduceSelf() );

    Person aziz = new Person("Aziz Sancar");
    Car honda = new Car("47 AZ 1946");
    aziz.setCar(honda);
    honda.setOwner(aziz);
    System.out.println( aziz.introduceSelf() );
    System.out.println( honda.introduceSelf() );
  }
}
```

Slaytta kodun yanında büyük bir soru işareti vardır. Hoca bunun anlamını bir öğrencinin sorusu üzerine açıkladı.

**Soru:** Arabaya sahibini atadık (`setOwner`). Kişi de arabayla kendiliğinden eşleşmiş olacak mı? **Cevap:** Hayır, kendiliğinden olmaz. Kodda `oktay.setCar(rover)` ile kişiye araba verildikten sonra hemen `rover.setOwner(oktay)` ile arabaya sahibi de verilmelidir; ikisi art arda çalıştırılmalıdır. Ama bunun unutulma olasılığı çok yüksektir. Bu yüzden tutarlılık programcı tarafından sağlanmalıdır: örneğin kişinin `setCar` metodu çalıştığında arabanın `setOwner` metodu da kendiliğinden çalışsın, ya da tersine arabanın `setOwner` metodu çalışınca sahibin arabası da o araba olarak atansın. Aksi halde yapı çok karmaşık hale gelir. Slayttaki soru işaretinin anlamı budur.

Hoca, düzeltilmiş sürümde `Person`'ın `setCar` metodunda şöyle bir kontrol yapıldığını anlattı: araba atanırken arabanın sahibi bu kişiden farklıysa arabanın sahibi de bu kişi yapılır. Araba başka birinin olabilir; örneğin noterde satış yapılıyordur. Benzer biçimde arabanın `setOwner` metodu da sahibi atadıktan sonra, o kişinin arabası yoksa onun arabasını bu araba yapar. Çift yönlü ilişki böylece setter'ların içinde kurulmalıdır.

<!-- BELİRSİZ: Düzeltilmiş setCar/setOwner kodunun bulunduğu slayt karelerde görünmüyor; yapı yalnız anlatımdan aktarıldı. -->

> **Ek bilgi (derste anlatılmadı):** Böyle karşılıklı setter'larda her iki metot da koşulsuz olarak diğerini çağırırsa sonsuz özyineleme oluşur. Bu yüzden derste anlatılan "sahibi zaten bu kişi değilse" gibi bir koşul gereklidir; çağrı zinciri ancak iki taraf da tutarlı olduğunda durur.

**Soru:** `this` tam olarak neye karşılık gelir? **Cevap:** `this` o anda üzerinde çalışılan nesnenin kendisidir. Örneğin `car.getOwner()` bir `Person` döndürür; `Person` sınıfının bir metodunun içinde `this` dendiğinde ise o metodu çağıran kişi nesnesi kastedilir.

Kurucularda da dikkat gerekir. Yalnız plaka alan kurucuda sorun yoktur; sahip sonradan `setOwner` ile atanır. Ama sahibi de alan kurucuda, nesne oluşturulurken sahibin arabası da bu araba yapılmalıdır. Bunun için kurucunun içinde doğrudan `this.owner = owner;` yazmak yerine `setOwner` çağrılırsa, `setOwner` içindeki karşı tarafı atayan satır sayesinde iki taraf birlikte atanmış olur.

> **Hocanın vurgusu:** Çift yönlü association çok fazla şeyin kontrol edilmesini gerektiren karmaşık bir yapıdır; gerçek metotlar bu örnekteki kadar basit olmayabilir. Bu yüzden genellikle kullanılmaz. Önce UML diyagramı düzeltilerek ilişki tek yönlüye indirgenmeye çalışılır, bulunan çözüm öyle gerçeklenir.

Hoca derse bu noktada son verdi. Sonraki derste aggregation ve composition'a, ardından kalıtıma (inheritance) geçileceğini söyledi.

Slayttaki `Car` ve `MainProgram02` kodu, Person sınıfıyla birlikte Java ile çalıştırıldı. Çıktının ilk iki satırı şöyledir (`Person`'daki boşluk düzeltilmiş haliyle):

```text
Hello, my name is Oktay Sinanoğlu and I have a car with license plate 06 OS 1934.
[CAR] My license plate is 06 OS 1934 and my owner is Oktay Sinanoğlu
```

## Örnek Sorular

**1. (derste sözlü, 00:50:45)** `ArrayList`'ten indis vererek silindiğinde neden silinen nesne döndürülür? Bunu nasıl kullanırız?

> **Çözüm:** `remove(int index)` silinen elemanı döndürür; böylece silinen kitabın bilgileri kaybolmaz ve nesne başka bir rafa eklenebilir (`Kitap tmp = raf.kitapSil(7); digerRaf.kitapEkle(tmp);`). `remove(Object)` ise yalnız silmenin başarılı olup olmadığını `boolean` olarak bildirir.

**2. (derste sözlü, 00:52:43)** `ArrayList`'in bir boyut sınırı var mı?

> **Çözüm:** Yoktur; boyutu dinamiktir ve bellek izin verdiği kadar büyür. Kurucuya bir başlangıç kapasitesi verilebilir (`new ArrayList<>(17)`), ama bu üst sınır değildir.

**3. (derste sözlü, 00:53:36)** Aynı sınıfta birden çok kurucu hangi durumlarda kullanılır?

> **Çözüm:** Nesnenin bilgileri farklı anlarda belli oluyorsa. Kitapların yalnız adı, yazarı ve ISBN'i biliniyorsa üç parametreli kurucu kullanılır, raf ve sıra rafa konunca setter ile verilir. Kitap doğrudan rafına konacaksa beş parametreli kurucu, hiçbir bilgi yoksa varsayılan kurucu kullanılır.

**4. (derste sözlü, 00:55:35)** Kurucu parametrelerine varsayılan değer verilebilir mi (çağrıda sıra verilmezse 1 olsun)?

> **Çözüm (derste verilmedi):** Derste hoca `static` ile yapılacağını söyledi; bu doğru değildir. Java parametreye varsayılan değeri desteklemez. Aşırı yüklemeyle yapılır, örneğin `public Kitap(String a, String y, String i, int r) { this(a, y, i, r, 1); }`, ya da alana ilk değer verilir: `private int sira = 1;`.

**5. (derste sözlü, 01:43:48)** İki `String` doğrudan `==` ile karşılaştırılabilir mi?

> **Çözüm:** Hoca eşitlikle karşılaştırmanın her zaman doğru sonuç vermeyebileceğini, karşılaştırma metodunun kullanılması gerektiğini söyledi: `s1.compareTo(s2) == 0` (ya da `s1.equals(s2)`).

**6. (derste sözlü, 01:44:18)** `ArrayList` yerine klasik dizi kullanırsak for-each döngüsü kullanılabilir mi?

> **Çözüm (derste verilmedi):** Evet, dönüştürme gerekmeden doğrudan kullanılabilir: `for (Raf r : raflar) { ... }`. (Derste hoca "cast ederek" kullanılabileceğini söyledi.)

**7. (derste sözlü, 02:26:24)** `Person` sınıfında `setName` metodu neden yok?

> **Çözüm:** Kurucu adı zorunlu parametre olarak aldığı için ad nesne oluşturulurken atanır; sonradan atamaya gerek kalmaz. Ad sonradan değişebiliyorsa `setName` eklenebilir.

**8. (derste sözlü, 02:41:09)** Tek yönlü şemada `Person` ucunda `1` yazarken çift yönlü şemada neden `0..1` yazıyor?

> **Çözüm:** Tek yönlüde yalnız kişiden arabaya bakılır; var olmayan bir kişinin arabası umursanmaz. Çift yönlüde ilişki arabadan kişiye de okunur ve bir arabanın hiç sahibi olmayabilir; bu yüzden o uçta `0..1` yazılır.

**9. (ekrandan, 02:45:00)** Slayttaki çift yönlü `Car`–`Person` kodunun yanındaki soru işareti hangi sorunu gösteriyor?

> **Çözüm:** İki tarafın bağlantısı ayrı ayrı kurulmak zorundadır (`oktay.setCar(rover); rover.setOwner(oktay);`). Biri unutulursa ilişki tutarsız kalır. Çözüm, setter'ların birbirini koşullu olarak çağırmasıdır: örneğin `setCar` içinde arabanın sahibi bu kişi değilse `car.setOwner(this)` çağrılır, `setOwner` içinde sahibin arabası bu araba değilse `owner.setCar(this)` çağrılır.

## Dersin Toparlaması

Dersin ilk iki saatinde kitap, raf ve kitaplık sınıflarıyla nesnelerin birbirini nasıl içerdiği canlı kodla gösterildi. `Kitap` sınıfında `private` özellikler, getter ve setter, `this` anahtar sözcüğü ve aşırı yüklenmiş kurucular görüldü. `Raf` sınıfında `ArrayList` ile bir kitap listesi tutuldu ve `add`, iki farklı `remove`, `indexOf` gibi hazır metotlar kullanıldı. `Kitaplik` sınıfında raflar klasik diziyle tutuldu; dizi ve her elemanı ayrı ayrı ilklendirildi, iç içe döngü ve for-each ile arama yapıldı. `main` metodunda nesneler oluşturulup bir kitabın raftan rafa taşınması denendi; nesnelerin `new` ile ilklendirilmesinin ve yalnız bir özelliği değiştirmenin yetmeyip kitabın yeni rafa eklenmesinin gerektiği görüldü.

Son bölümde bu sahiplik yapısının UML karşılığı anlatıldı. Association, bir sınıfın başka bir sınıfı özellik olarak tutmasıdır ve düz okla gösterilir; kardinalite ve okun yönü ilişkinin anlamını belirler. Dependency, başka bir sınıfın yalnız metotlarda geçici olarak kullanılmasıdır ve kesik okla gösterilir. `Person` ile `Car` örneğinde tek yönlü ilişki, sıralama diyagramı ve çift yönlü ilişkinin getirdiği tutarlılık sorunu incelendi. Sonraki derste aggregation, composition ve kalıtıma geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
