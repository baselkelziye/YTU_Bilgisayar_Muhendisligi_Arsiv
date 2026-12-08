# Ders 5 Lab Genişletilmiş Notu: Öğrenci Numarasından Minterm Fonksiyonu ve Numaraya Göre Seçilen Kapılarla Gerçekleme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar sorusunun yapısı
- 2. Minterm kümesinin öğrenci numarasından bulunması
- 3. Minterm ifadesi ve doğruluk tablosu
- 4. Kapı türünün seçilmesi ve gerçekleme
- 5. Simülasyon programında doğrulama
- Örnek Sorular
- Dersin Toparlaması

## 1. Laboratuvar sorusunun yapısı

Bu kayıt bir laboratuvar oturumudur. Oturumun büyük bölümü öğrencilerin soruyu çözmesi ve çözümlerini ayrı odalarda tek tek göstermesiyle geçer; ana odada konuşulan akademik içerik, sorunun nasıl çözüleceğine dair açıklamalar ve öğrenci sorularına verilen cevaplardır. Soru öğrencilere PDF olarak gönderilmiştir ve kayıtta ekranda görünmez. Bu yüzden aşağıdaki kurallar yalnız sözlü anlatımdan kurulmuştur. <!-- BELİRSİZ: Soru metni (PDF) kayıtta görünmüyor; kayıtta yalnız Zoom ad etiketleri ve kamera kapalı simgesi var. -->

Soru, önceki laboratuvardaki soruya yakın bir sorudur. Farkı ikinci kısımdadır: kullanılacak kapı türleri bu soruda değişmiştir. Bu nedenle başka birinden alınmış eski bir çözüm bu soruya uymaz.

> **Hocanın vurgusu:** Bu soru tek bir sorudur. Önceki grupta bazı öğrenciler soruyu iki ayrı soru sanmıştır; oysa tek bir sorunun öğrenci numarasına göre belirlenen aşamaları vardır. Birinci aşamada fonksiyon bulunur, ikinci aşamada bu fonksiyon numaraya göre seçilen elemanlarla gerçeklenir.

Öğrenciden beklenen adımlar sözlü olarak şöyle sıralanır:

- Numaranın basamaklarından, sorudaki aşamaları izleyerek minterm numaralarını bulmak ve hangi basamağın modunun alındığını kağıda düzgünce yazmak.
- Fonksiyonun minterm ifadesini yazmak.
- Bu ifadenin $x, y, z$ girişlerine göre doğruluk tablosunu kağıda çizmek.
- Son basamağın dörde göre modunu alarak hangi kapı türünün kullanılacağını yazmak.
- Devreyi bir simülasyon programında kurmak ve çalışır halde göstermek.

## 2. Minterm kümesinin öğrenci numarasından bulunması

### 2.1 Sekize göre mod alma

Birinci kısımda numaranın belirli basamaklarının sekize göre modu alınır. Her mod sonucu $0$ ile $7$ arasındadır ve fonksiyonun $1$ olduğu bir doğruluk tablosu satırını, yani bir minterm numarasını verir. Bir öğrencinin sorusuna verilen cevaba göre soru metninin ilk kısmında her yerde mod 8 kullanılır ve hangi basamağın modunun alınacağı metinde tek tek yazılıdır. <!-- BELİRSİZ: Hangi basamakların ve kaç basamağın kullanıldığı ekranda görünmüyor. -->

> **Ek bilgi (derste anlatılmadı):** Üç girişli bir fonksiyonun doğruluk tablosunda $2^3 = 8$ satır vardır ve satırlar $x y z$ sırasıyla okunan ikilik değerle $0$'dan $7$'ye numaralanır. Bir sayının sekize göre modu her zaman bu aralığa düştüğü için, mod 8 her basamağı geçerli bir minterm numarasına çevirir.

### 2.2 Aynı mintermin tekrar çıkması

İki basamağın modu aynı çıkarsa fonksiyonun satırları farklı olsun diye bir düzeltme yapılır. Sözlü cevaplara göre kural şudur:

- İlk çıkan değer değiştirilmez; sonradan çıkan (çakışan) değer $1$ artırılır.
- Artırılmış değer yine daha önce çıkmış bir değere eşitse bir kez daha $1$ artırılır.
- Soru metnindeki örnekte de aynı durum gösterilmiştir: bir değer $2$ çıkmış, sonradan yine $2$ çıktığı için ikincisi değiştirilmiştir. <!-- BELİRSİZ: Altyazıda bu örneğin yeni değeri "10'a" diye bozuk geçiyor; kural gereği büyük olasılıkla 3'tür, ama PDF görünmediği için doğrulanamadı. -->

### 2.3 Artırma sonucunun 8 olması

Bir öğrencinin numarasında iki tane $7$ çıkar; ikincisini $1$ artırınca $8$ olur, ama minterm numarası en fazla $7$ olabilir. Oturumu yürüten kişi önce bu öğrenciye $7$'yi kullanabileceğini söyler; ardından başka bir öğrencinin "$8$ olan değeri başa, sıfıra yuvarlayabilir miyim" sorusuna değeri $1$ yapabileceğini söyler ve bunu herkese genelleştirir: artırma sonucu $8$'e gelenler bu değeri $1$'e çevirebilir.

> **Ders sonrası not:** Sözlü cevaplar birbirini tam tutmuyor (önce "7 kullanabilirsin", sonra "1 yapabilirsin"). Son verilen genel kural, $8$ çıkan değerin $1$'e çevrilmesidir. $1$ de daha önce çıkmışsa, büyük olasılıkla aynı artırma kuralı ondan sonra da uygulanır; bu durum derste konuşulmadı.

## 3. Minterm ifadesi ve doğruluk tablosu

Bulunan minterm numaralarıyla fonksiyon çarpımların toplamı biçiminde yazılır:

$$F(x,y,z) = \sum m(\dots)$$

Ardından bu ifadenin $x, y, z$ girişlerine göre doğruluk tablosu kağıda çizilir. Doğruluk tablosunda listedeki minterm numaralarına karşılık gelen satırların çıkışı $1$, diğer satırların çıkışı $0$'dır. Bu tablo hem minterm kümesinin doğru yorumlandığını gösterir hem de simülasyonda kurulan devrenin karşılaştırılacağı referanstır.

## 4. Kapı türünün seçilmesi ve gerçekleme

İkinci kısımda fonksiyonun hangi elemanlarla gerçekleneceği belirlenir. Bunun için numaranın son basamağının dörde göre modu alınır ve soru metnindeki "kullanılacak eleman" tablosundan karşılık gelen kapı türü bulunur. Öğrenci kağıda "son basamağım şu, dörde göre modu şu, bu yüzden şu kapıyı kullanacağım" diye yazar. <!-- BELİRSİZ: Mod 4 sonucuna karşılık gelen kapı türleri kayıtta görünmüyor. -->

**Soru:** Açılan PDF'te yalnız sekize göre mod alma var; dörde göre mod nerede? **Cevap:** Sekize göre mod, sorunun ilk kısmındaki fonksiyon içindir ve orada her yerde mod 8 kullanılır. Dörde göre mod, aşağıdaki "kullanılacak eleman" kısmındaki tabloda yer alır ve kapı türünü seçmek içindir.

> **Hocanın vurgusu:** Mod 8 ile minterm bulma ve mod 4 ile kapı seçme ayrı adımlardır, karıştırılmamalıdır.

## 5. Simülasyon programında doğrulama

Son devre bir simülasyon programında kurulur ve çalışır halde gösterilir. Gösterim sırasında önce kağıttaki işlemlere (mod alma, minterm ifadesi, doğruluk tablosu, kapı seçimi), sonra programa bakılır.

**Soru:** Teklif edilen elemanlarla ifade edilmiş devreyi programda çizip ekran görüntüsünü mü almalıyım? **Cevap:** İşlemler ve doğruluk tablosu elle yapılır; devre ise elle çizilmez. Fonksiyonun son hali programda kurulur ve program çalışır durumda gösterilir. Programın ekran görüntüsü istenmez; kağıda yazılan işlemlerin görüntüsü istenir. Program canlı çalıştırılır ve girişler değiştirilerek denenir.

Derste anılan simülatörlerden biri "Digital" adlı programdır. Java ile çalışır: indirilen zip dosyasının içindeki `.jar` dosyasına çift tıklanınca açılır, ayrıca kurulum gerekmez. Bu yüzden diğer programı kendi işletim sisteminde çalıştıramayan bir öğrenciye bu program önerilir. <!-- BELİRSİZ: Altyazıda geçen diğer program adı bozuk yazılmış; büyük olasılıkla Logisim. -->

> **Ek bilgi (derste anlatılmadı):** Devreyi doğrulamanın sistematik yolu, üç girişin sekiz kombinasyonunu sırayla denemek ve her birinde çıkışı doğruluk tablosundaki değerle karşılaştırmaktır. Tek bir uyuşmayan satır, minterm kümesinde ya da kapı dönüşümünde bir hata olduğunu gösterir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:48): Numaranın ilgili basamakları sırasıyla $1$, $0$ ve $9$'dur. Bunlardan elde edilen minterm numaraları nelerdir? Birinci değer değişir mi?

> **Çözüm (derste verildi):** $1 \bmod 8 = 1$, $0 \bmod 8 = 0$, $9 \bmod 8 = 1$. Üçüncü değer birinci değerle çakıştığı için yalnız üçüncü değer $1$ artırılır ve $2$ olur; birinci değer değiştirilmez. Mintermler $1, 0, 2$'dir. Artırılan değer yine çakışsaydı bir kez daha $1$ artırılacaktı. (Sonuç python ile kontrol edildi.)

**Soru 2** (derste sözlü, 00:22:00): Numaradan iki tane $7$ çıkıyor. İkincisi $1$ artırılınca $8$ olur; bu nasıl kullanılır?

> **Çözüm (derste verildi):** Minterm numarası en fazla $7$ olabildiği için $8$ geçerli değildir. Oturumu yürüten kişinin son verdiği genel kurala göre artırma sonucu $8$ olan değer $1$'e çevrilir.

## Dersin Toparlaması

Bu laboratuvarda minterm gösterimi, doğruluk tablosu ve belirli kapı türleriyle gerçekleme konuları tek bir öğrenciye özgü soru üzerinden uygulanır. Fonksiyonun mintermleri numaranın basamaklarının sekize göre modundan bulunur; çakışan değerler sonradan çıkan değer artırılarak ayrıştırılır. Fonksiyon $\sum m$ biçiminde yazılıp doğruluk tablosu çizildikten sonra, son basamağın dörde göre moduna göre seçilen kapı türüyle devre tasarlanır.

Doğrulama adımı, devrenin bir simülatörde kurulup girişleri değiştirilerek çıkışının doğruluk tablosuyla karşılaştırılmasıdır. Sorunun önceki laboratuvardakinden farkı, ikinci kısımda kullanılacak kapı türlerinin değişmiş olmasıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
