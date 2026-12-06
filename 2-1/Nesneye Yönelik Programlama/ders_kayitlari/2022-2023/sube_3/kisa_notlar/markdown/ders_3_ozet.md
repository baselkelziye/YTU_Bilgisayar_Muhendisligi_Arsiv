# Ders 3 Çalışma Özeti

## Genel Konular

- Eclipse'te proje, paket ve sınıf düzeni
  - Kaynak kodlar projenin `src` klasörüne konur. Sınıflar ortak amaçlarına göre paketlere toplanır; örnekte `hafta3` adlı bir paket kullanıldı (ekrandan, 00:05:00).
  - Her kaynak dosyanın başında içinde bulunduğu paket `package hafta3;` satırıyla belirtilir. Sınıf tanımı için `class` anahtar sözcüğü zorunludur.
  - Bir sınıf `public`, paket düzeyi, `protected` ya da `private` erişimli olabilir; ayrıntılar sonraki haftalara bırakıldı.
- Kitap sınıfı: özellikler, getter/setter ve kurucular
  - `Kitap` sınıfının beş özelliği vardır: `kitapAdi`, `yazarAdi`, `ISBN` (üçü `String`) ile `rafNo` ve `sira` (ikisi `int`). Hepsi `private` tanımlandı (ekrandan, 00:15:00).
  - `private` özelliklere başka sınıflardan doğrudan erişilemez. Okuma için getter (`getKitapAdi()`), yazma için setter (`setKitapAdi(String)`) yazılır.
  - Setter'da parametre adı özellik adıyla aynı olduğunda nesnenin özelliğini parametreden ayırmak için `this` kullanılır: `this.kitapAdi = kitapAdi;`.
  - Eclipse'in `Source > Generate Getters and Setters` ve `Generate Constructor using Fields` araçları bu kodu kendiliğinden üretir.
  - Üç kurucu yazıldı: parametresiz (varsayılan) kurucu, ad-yazar-ISBN alan kurucu ve beş özelliğin hepsini alan kurucu (ekrandan, 00:30:00). Aynı adlı, farklı parametreli kurucular yan yana bulunabilir.
  - `main` metodu olmayan bir sınıf tek başına çalıştırılamaz.
- Raf sınıfı: `ArrayList` ile kitap listesi
  - `Raf` sınıfının temel özelliği içindeki kitaplardır: `ArrayList<Kitap> kitaplar` (`java.util.ArrayList` içe aktarılır) (ekrandan, 00:40:00).
  - Liste bir nesnedir; kullanılmadan önce kurucuda `new ArrayList<>()` ile oluşturulmalıdır.
  - `kitapEkle(Kitap)` metodu `add`, `kitapSil(Kitap)` metodu `remove(Object)` kullanır ve `boolean` döndürür. `kitapSil(int sira)` metodu `remove(int index)` kullanır ve silinen `Kitap` nesnesini döndürür (ekrandan, 00:50:00).
- Kitaplık sınıfı: klasik dizi ile raflar
  - `Kitaplik` sınıfında raflar klasik dizi olarak tutuldu: `Raf raflar[];`. Kurucu raf sayısını parametre alır, diziyi `new Raf[rafSayisi]` ile oluşturur ve döngüde her elemanı `new Raf()` ile ayrıca kurar (ekrandan, 01:25:00).
  - `kitapEkle` kitabın `getRafNo()` değerine göre ilgili rafın `kitapEkle` metodunu çağırır.
  - `kitapSil` kitabın listedeki indisini `indexOf` ile bulur, indisli silmeyi çağırır ve silinen kitabı döndürür.
  - `kitapAra(String)` iç içe iki döngüyle (dış `for` raflar dizisinde, iç `for-each` raftaki listede) arar; adı `compareTo` ile karşılaştırır, bulamazsa `null` döndürür (ekrandan, 01:35:00).
  - `rafGoster(int)` bir raftaki kitapları `System.out.println` ve `\t` ile tablo gibi yazar (ekrandan, 01:40:00).
- Ana sınıf ve deneme
  - `public static void main(String[] args)` metodu programın başladığı yerdir. `AnaSinif` içinde 5 raflı bir kitaplık ve üç kitap, üç farklı kurucuyla oluşturuldu (ekrandan, 01:55:00).
  - Bir kitap raftan silinip raf numarası değiştirilerek başka rafa eklendi. Yalnız raf numarasını değiştirmek yetmez, kitap yeni rafa ayrıca eklenmelidir.
- Sınıflar arası ilişkiler: association (sahiplik)
  - Bir sınıfın özellikleri arasında başka bir sınıf tipi varsa iki sınıf arasında association vardır. UML'de düz çizgili okla gösterilir (ekrandan, 02:15:00).
  - Kardinalite: `1`, `*` (sıfır ya da daha çok), `1..*` (en az bir), `0..1`, `7..11` gibi alt ve üst sınırlar yazılabilir.
  - Hidden information: ilişkinin hangi özellikle gerçeklendiği UML'de gösterilmeyebilir ya da `- orders[] : Order` gibi açıkça yazılabilir (ekrandan, 02:20:00).
- Dependency (bağımlılık)
  - Başka sınıf özelliklerde değil, metotlarda (parametre ya da dönüş tipi olarak) geçiyorsa ilişki dependency'dir. UML'de kesik çizgili okla gösterilir. Kalıcı sahiplik değil, geçici kullanımdır.
- Tek yönlü ve çift yönlü association örneği (Person–Car)
  - Tek yönlü: `Person` sınıfında `- car : Car` vardır; bir kişinin `0..1` arabası olur. `MainProgram01` ile `Person` ve `Car` arasında dependency vardır (ekrandan, 02:25:00).
  - `introduceSelf()` kişinin adını ve arabası varsa plakasını içeren bir `String` döndürür (ekrandan, 02:30:00).
  - Sıralama (sequence) diyagramında nesnelerin yaşam çizgileri, `new`, `setCar`, `introduceSelf`, kendi metodunu çağırma (`getName`) ve koşullu çağrı `[rover != null] getPlate()` gösterildi (ekrandan, 02:35:00).
  - Çift yönlü: `Car` sınıfına `- owner : Person` eklenir; iki uçta da `0..1` vardır (ekrandan, 02:40:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Özellikler genellikle `private` tanımlanır, erişim getter/setter ile yapılır.
  - Böylece sınıfın verisine dışarıdan kontrolsüz erişim engellenir. Constructor bir özelliği zaten alıyorsa setter'a gerek kalmayabilir (`Person` sınıfında `setName` olmaması örneği).
- `new` ile ilklendirilmemiş nesne kullanılırsa `NullPointerException` alınır.
  - Hem kitap nesneleri hem raf dizisinin her elemanı hem de rafın içindeki `ArrayList` ayrıca kurulmalıdır.
- `remove(int)` ile silme silinen nesneyi geri verir.
  - Silinen kitabın bilgisi kaybolmaz; başka bir rafa taşınabilir. `remove(Object)` ise yalnız başarılı olup olmadığını (`boolean`) söyler.
- `length` ile `size()` farkı
  - Dizinin boyu `raflar.length` (parantezsiz, bir alan), `ArrayList`'in boyu `kitaplar.size()` (parantezli, bir metot).
- Çift yönlü association karmaşıktır.
  - `oktay.setCar(rover)` çağrılınca `rover.setOwner(oktay)` kendiliğinden çalışmaz; ikisinin tutarlı kalması setter'ların içinde programcı tarafından sağlanmalıdır. Bu yüzden genellikle tasarım tek yönlü ilişkiye indirgenmeye çalışılır.
- İsimlendirme alışkanlıkları
  - Metot ve değişken adları küçük harfle başlar, sonraki kelimeler büyük harfle (camelCase). Kısaltmalar (`ISBN`) büyük yazılabilir. Getter `get`, setter `set` ile başlar.

## Kısa Tekrar Notları

- `this.x = x;` nesnenin `x` özelliğini aynı adlı parametreden ayırır.
- Kurucunun adı sınıfın adıyla aynıdır, dönüş tipi yoktur; parametresiz kurucuya varsayılan kurucu denir.
- `ArrayList<Kitap>`: `add`, `remove(Object)` → `boolean`, `remove(int)` → silinen eleman, `indexOf`, `size()`.
- Klasik dizi: `Raf raflar[] = new Raf[n];` sonra her eleman için `raflar[i] = new Raf();`.
- `for (Kitap k : liste)` biçimindeki for-each döngüsü bir koleksiyonun her elemanını sırayla dolaşır.
- `String` karşılaştırmada `==` yerine `compareTo(...) == 0` (ya da `equals`) kullanılır.
- `System.out.println` yazdırır ve satır atlar; `+` işleci `String` birleştirir; `\t` sekme koyar.
- Association: başka sınıf özellik olarak var (düz ok). Dependency: başka sınıf yalnız metot parametresi/dönüşünde (kesik ok).
- Kardinalite `0..1`, `1`, `*`, `1..*`, `7..11` gibi yazılır; okun yönü kimin kime sahip olduğunu gösterir.
- Çift yönlü ilişkide iki tarafın bağlantısı setter'larda birlikte kurulmalıdır.

## Detaylı Açıklamalar

- Kitap-raf-kitaplık örneği, nesnelerin birbirini içermesini gösteren üç katmanlı bir tasarımdır. `Kitap` en alttaki veri nesnesidir. `Raf`, `ArrayList<Kitap>` ile birden çok kitabı tutar. `Kitaplik` ise `Raf` dizisiyle birden çok rafı tutar. Kitaplığa kitap eklemek isteyen kod rafın ayrıntısını bilmez; `kitaplik.kitapEkle(ktp)` çağrısı kitabın raf numarasına göre doğru rafın `kitapEkle` metodunu çağırır. Bu, karmaşıklığın katmanlar arasında soyutlanmasıdır.

  ```java
  public class Kitaplik {
      Raf raflar[];

      public Kitaplik(int rafSayisi) {
          raflar = new Raf[rafSayisi];
          for(int i = 0; i < rafSayisi; i++)
              raflar[i] = new Raf();
      }

      public void kitapEkle(Kitap ktp) {
          raflar[ktp.getRafNo()].kitapEkle(ktp);
      }

      public Kitap kitapSil(Kitap kitap) {
          return raflar[kitap.getRafNo()].kitapSil(raflar[kitap.getRafNo()].kitaplar.indexOf(kitap));
      }

      public Kitap kitapAra(String kitapismi) {
          for(int i = 0; i < raflar.length; i++)
              for (Kitap ktp_temp : raflar[i].kitaplar)
                  if(ktp_temp.getKitapAdi().compareTo(kitapismi) == 0)
                      return ktp_temp;
          return null;
      }
  }
  ```

  (ekrandan, 01:45:00). `kitapSil` içinde `kitaplar` listesine başka sınıftan erişebilmek için `Raf` sınıfındaki `kitaplar` alanı derste `private`'tan `public`'e çevrildi.

- Kitabın `sira` özelliği ile kitabın `ArrayList` içindeki indisi aynı şey değildir. `sira`, programı kullanan kişi için anlamlı bir bilgidir; indis ise listenin iç düzenidir ve programcı için anlamlıdır. Bu yüzden silmede kitabın indisi `indexOf` ile ayrıca bulunur.

- Birden çok kurucunun kullanım senaryosu derste bir kütüphaneye gelen koli örneğiyle anlatıldı. Kitaplar henüz raflara yerleşmeden sisteme girilecekse ad-yazar-ISBN alan kurucu kullanılır, raf ve sıra sonradan setter ile verilir. Kitap doğrudan rafına yerleştirilecekse beş parametreli kurucu kullanılır. Kitapların bilgisi bile henüz yoksa boş nesneler varsayılan kurucuyla oluşturulup sonradan doldurulabilir.

- Deneme programı ve çıktısı (kod ekrandan 01:55:00 ve 02:00:00; çıktı Java ile çalıştırılarak doğrulandı):

  ```text
  1. rafta bulunan kitaplar aşağıki gibidir...
  Kitap Adı                 Yazar          ISBN
  Pera Palas'ta Gece Yarısı Charles King   978-605-105-148-2
  Ali Emiri'nin İzinde      Serhat Tayşi   978-975-263-956-0
  ```

  İkinci kitap birinci raftan silinip raf numarası 2 yapıldıktan ve `kitaplik.kitapEkle(...)` ile yeniden eklendikten sonra birinci rafta yalnız ilk kitap kalır, ikinci rafta iki kitap görünür. Var olmayan bir kitap adıyla `kitapAra` `null` döndürür. Boş bir raf için yalnız başlık satırları yazılır.

- Association'da okun yönü sahipliği gösterir: `Person`'dan `Car`'a giden ok "kişi arabaya sahiptir" demektir. Çift yönlü ilişki iki tek yönlü ilişkinin tek bir çift uçlu okla gösterilmesi gibi okunur: "bir kişinin 0 ya da 1 arabası olur" ve "bir arabanın 0 ya da 1 sahibi olur". Tek yönlü şemada `Person` ucunda `1` yazmasının nedeni, var olmayan bir kişinin arabasıyla ilgilenilmemesidir.

- Ders sonrası notlar:
  - Hoca `boolean` için "1 ya da 0 döndüren tip" dedi; Java'da `boolean` yalnız `true` ve `false` alır, sayıya dönüştürülemez.
  - Hoca kurucu parametresine varsayılan değer verme sorusuna `static` ile yapılacağını söyledi. Java'da metot ya da kurucu parametresine varsayılan değer verilemez. Benzer etki aşırı yükleme (overloading) ya da alan ilk değeriyle (`private int sira = 1;`) sağlanır. `static` ise bir alanın bütün nesnelerce paylaşıldığı anlamına gelir.
  - Hoca for-each'in klasik dizide "cast ederek" kullanılabileceğini söyledi; Java'da for-each dizilerde de doğrudan çalışır (`for (Raf r : raflar)`).
  - Hoca dizinin `length` alanına "static attribute" dedi; `length` her dizi nesnesine ait, değiştirilemez (`final`) bir alandır, `static` değildir.
  - `ArrayList`'in başlangıç kapasitesi (`new ArrayList<>(17)`) bir üst sınır değildir; liste dolunca kendiliğinden büyür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
