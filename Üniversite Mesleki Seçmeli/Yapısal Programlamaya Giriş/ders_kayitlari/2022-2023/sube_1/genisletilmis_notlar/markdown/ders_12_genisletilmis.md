# Ders 12 Genişletilmiş Notu: Rastgele Sayı Üretimi, Dağılımlar ve Monte Carlo ile Pi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Çember üzerinde nokta birleştirme deneyi
- 2. Deneyden sayı üretecine
- 3. Sözde rastgelelik ve m'nin büyüklüğü
- 4. Seed: her seferinde farklı yerden başlamak
- 5. Doğrusal eşlenik üreteç
- 6. Neden rastgele sayıya ihtiyaç var ve aralığa indirgeme
- 7. Deste karıştırma
- 8. Uniform ve normal dağılım
- 9. Uniform üreteçten normal benzeri sayı üretmek
- 10. Robotun rastgele yürüyüşü ve if'siz çözüm
- 11. Monte Carlo yöntemiyle pi
- Örnek Sorular
- Dersin Toparlaması

Ders Zoom üzerinden yürütüldü. Hoca beyaz tahta paylaşarak akış diyagramları ve şekiller çizdi, bir yerde de hazır çizimlerin bulunduğu bir belgeyi ekranda gösterdi. Derste C kodu yazılmadı; algoritmalar akış diyagramı olarak verildi. Öğrencilere birkaç kez düşünme süresi verildi, cevaplar sohbetten ve sözlü olarak toplandı.

## 1. Çember üzerinde nokta birleştirme deneyi

Hoca konuya doğrudan rastgele sayı üretimiyle değil, ilk bakışta ilgisiz görünen bir çizim deneyiyle girdi. Tahtaya çizilen akış diyagramı şöyledir (ekrandan, 00:10:00):

```text
START
  oku: m, s
  i = 1
  j = 1'den m'ye kadar (birer artarak):
      yi = (i * s) mod m
      birlestir(yi, i)
      i = yi
STOP
```

Burada `birlestir` bir fonksiyondur; hoca fonksiyonların ayrıntısının sonraki haftalarda işleneceğini, şimdilik ne yaptığının bilinmesinin yeteceğini söyledi. Bir çemberin üzerinde eşit aralıklı m nokta olduğunu düşünelim. Noktalar 1, 2, 3, ..., m diye numaralanır ve her birinin koordinatı bilinir: $(x_1, y_1)$, $(x_2, y_2)$, ..., $(x_m, y_m)$. `birlestir(a, b)` çağrısı a numaralı noktayla b numaralı nokta arasına bir çizgi çeker. Örneğin `birlestir(2, 5)` 2. ve 5. noktaları birleştirir.

Kodun akışında i başlangıçta 1'dir; yeni yi hesaplanır, i ile yi birleştirilir ve i = yi yapılır. Böylece bir sonraki çizgi, bir öncekinin bittiği noktadan başlar: 2 ile 5'ten sonra belki 5 ile 3, sonra 3 ile 17, sonra 17 ile 6 gibi. Sonuçta çemberin içinde birbirine bağlı çizgilerden oluşan bir şekil ortaya çıkar.

Hoca ardından m ve s'nin farklı değerleri için bu kodla elde edilmiş çizimleri ekranda gösterdi (ekrandan, 00:15:00). Tablodaki başlıklar şunlardı:

| m | s değerleri |
|---|---|
| 337 | 10, 12, 14, 15, 19, 20, 22 |
| 53 | 2, 3, 35, 41, 51 |

m = 337 için çizimler çemberi yoğun ve simetrik desenlerle dolduruyordu; m = 53 için daha seyrek, kafes ya da yelpaze biçimli desenler çıkıyordu. Hoca bunların herkesin deneyip görebileceği ilginç şekiller olduğunu, yapılması gereken tek şeyin hangi noktadan hangi noktaya çizgi çekileceğini hesaplamak olduğunu söyledi. Ama asıl ilgilenilecek olan şekiller değil, arkasındaki fikirdi.

## 2. Deneyden sayı üretecine

### 2.1 Bütün noktalara uğramak

Hoca m'yi örneğin 300 seçtiğimizi düşündürdü. s'nin bazı değerlerinde 300 noktanın hepsine uğranır, bazılarında ise yalnız bir kısmına. Tahtaya örnek olarak 300 ile 12 → 150, 300 ile 17 → 290, 300 ile 19 → 300 yazdı (ekrandan, 00:20:00), ancak bu sayıları "tamamen sallıyorum" diyerek temsili olarak verdi. Önemli olan, m ile s'nin uyum içinde olduğu özel çiftler için m noktanın m'sine de erişilebilmesidir. Hoca bunların "özel sayılar" olduğunu ve daha sonra konuşulacağını belirtti.

### 2.2 Her sayı bir öncekine bağlıdır

Mekanizmayı kod düzeyinde yeniden düşünelim: i = 1'den başlanır, $y_i = (i \cdot s) \bmod m$ hesaplanır, i = yi yapılır. Hoca şu soruyu sordu: üretilen sayılar 3, 7, 19, 42, 3 olduysa sıradaki sayı nedir? Bir öğrenci 7 ve 19'un tekrarlanacağını söyledi. Doğru cevap 7'dir, ardından 19 gelir. Çünkü her sayı yalnızca bir öncekinden üretilir; başka hiçbir şeye bağlı değildir. Aynı değer bir kez daha gelirse ondan sonraki her şey aynen tekrar eder.

Buna göre bir dizinin tekrar etme uzunluğuna bakılabilir. Hocanın örneğinde 3, 7, 19, 42 dörtlüsü tekrar ettiğinde uzunluk 4'tür: birinci ile beşinci, ikinci ile altıncı üretilen sayı aynıdır. Uzunluk m ise birinci ile (m+1)'inci, ikinci ile (m+2)'nci sayı aynıdır. Uyumlu (m, s) çiftinde, m uzunluğundaki bu dizinin içinde hiçbir sayı tekrar etmez. Öğrenciler de bunu "tekrar etmiyor" diye cevapladı. Yani kurulan mekanizma 1'den m'ye kadar olan sayıları karışık bir sırada üretir.

### 2.3 Tahmin olasılığı

Dizinin bir turunda her sayı tam bir kez geçtiği için her sayının dizide bulunma olasılığı aynıdır. Hoca bunun tersini bir örnekle anlattı: üretilen sayıların %50'si 3 olsaydı, her seferinde "3" diyen biri mekanizmanın ürettiği sayıyı %50 olasılıkla doğru tahmin ederdi. Bütün sayılar birer kez geçiyorsa bir sayıyı tutturma olasılığı $1/m$'dir. Öğrenciler de sözlü olarak "bir bölü m" cevabını verdi. m ne kadar büyükse tahmin olasılığı o kadar küçüktür. Böylece elimizde, ürettiği sayı önceden pek tahmin edilemeyen bir sayı üretme mekanizması olur. Bu mekanizmanın adı rastgele sayı üretimidir.

> **Ders sonrası not:** `yi = (i * s) mod m` biçimindeki üreteçte değerler 0..m-1 aralığındadır ve 0'a düşülürse dizi 0'da kalır; bu yüzden en fazla m-1 farklı değer görülür. Örneğin m = 337 (asal) için s = 10, 15, 19, 20, 22 değerleri 336 farklı noktaya, s = 12 ve 14 ise 168 noktaya uğrar; m = 53 için gösterilen bütün s değerleri 52 noktaya uğrar (python ile sayıldı). Hocanın "m noktanın hepsi" ifadesi bu anlamda yaklaşık olarak anlaşılmalıdır.

## 3. Sözde rastgelelik ve m'nin büyüklüğü

Birine "aklından bir sayı tut" denebilir, ama bilgisayar aklından nasıl sayı tutacak? Hocaya göre bunun yolu az önceki süreçtir. Ancak bu süreçte bir sayıdan sonra ne geleceği aslında bellidir: üreteç 7, 9, 3, ... üretip yeniden 7'ye geldiğinde, 7'den sonra ne geleceği bilinir. Bunun pratikte önemli olup olmadığı m'nin büyüklüğüne bağlıdır. Kullanıcı m'yi bilmez; m yeterince büyükse sayılar kullanıcıya rastgele geliyormuş gibi görünür.

m küçük olduğunda durum farklıdır. Hoca m = 6 için şu diziyi yazdı (ekrandan, 00:35:00):

```text
6 1 4 3 5 2 6 1 4 3 ...
```

Bilgisayarda bir tavla oyunu yazıldığını düşünelim. Zar atma fonksiyonu bir rastgele sayı üretecidir. m = 6 olursa kullanıcı zarları attıkça 6, 1, 4, 3, 5, 2 ve yeniden 6, 1, 4 geldiğini görür ve bir süre sonra örüntüyü fark eder: şundan sonra hep şu geliyor. O andan itibaren zar simülasyonu gerçekçi olmaktan çıkar.

> **Hocanın vurgusu:** Bilgisayarlarda gerçek rastgele sayı üretmek mümkün değildir. Yalnız kullanıcıya rastgeleymiş illüzyonu verilebilir; buna sözde rastgelelik denir. Bu illüzyon tamamen m'nin büyüklüğüyle ilgilidir.

m'nin örneğin 600.000.000 olduğunu düşünelim (ekrandan, 00:35:00). Böyle bir durumda kullanıcının örüntüyü fark etmesi, "şu sayıdan sonra şu gelir" diye bir çetele tutması pratikte mümkün değildir. Tahmin edilebilirlik $1/m$'ye indiğinde en aza çekilmiş olur. Hoca öğrencilerden gerçek rastgeleliğin (bilgisayarda değil, genel olarak) nasıl üretilebileceği üzerine düşünmelerini ve araştırmalarını istedi.

Ayrıca kullanıcı arka plandaki büyük sayıyı görmez. Üreteç büyük bir sayı üretir; bunun mod 6'sı alınarak zar değeri gösterilir.

## 4. Seed: her seferinde farklı yerden başlamak

### 4.1 Sabit başlangıç sorunu

Akış diyagramında i = 1 yapılmıştı; yani her şey hep 1'den başlar. Başlangıç başka bir sayı da olabilir, örneğin 32; uygun m ve s değerleri buna göre değişebilir ama bu çok önemli değildir. Asıl sorun başlangıcın sabit olmasıdır. Hoca tahtada sözde rastgele sayılar (17, 42, 56, 37, ...) ve bunlardan mod 6 ile elde edilen zar değerleri (5, 1, 4, 3, 1, 2, ...) yazdı (ekrandan, 00:45:00). Diziler çok uzun olduğu için örüntü fark edilmez. Ama program her çalıştırıldığında ilk zar hep 5, ikinci hep 1, üçüncü hep 4 gelir. Çünkü aynı yerden başladığımız sürece aynı sekansı üretiriz. Bu da rastgelelik illüzyonunu yine bozar.

### 4.2 Çözüm: farklı başlangıç noktası

Çözüm, her çalıştırmada dizinin farklı bir yerinden başlamaktır. m = 6 örneğinde 6'dan başlanırsa 6, 1, 4, 3, 5, 2; 4'ten başlanırsa 4, 3, 5, ...; 5'ten başlanırsa 5, 2, ... görülür (ekrandan, 00:45:00). Farklı yerlerden başladıkça farklı diziler görülür ve illüzyon sürer.

i'nin başlangıç değerine $i_0$ denir; bu değere seed ya da çekirdek değeri denir. Her programlama dili kendi yolunu kullanabilir. Hoca C'nin seed için 1 Ocak 1970'ten bu yana geçen saniye sayısını kullandığını söyledi (tahtada "1.1.1970" ve "kaç saniye", ekrandan, 00:45:00). Seed zamana bağlandığı için program farklı anlarda çalıştırıldığında her seferinde farklı başlangıç değeri elde edilir.

> **Ders sonrası not:** C'de `rand()` seed'i kendiliğinden zamana bağlamaz; hocanın kastettiği büyük olasılıkla, programcının genellikle program başında yaptığı `srand(time(NULL))` çağrısıdır. `time(NULL)` 1 Ocak 1970'ten beri geçen saniyeyi döndürür. `srand` çağrılmazsa `rand()` her çalıştırmada aynı diziyi üretir.

**Soru:** (sohbetten) İlk zar 2 geldiyse, aynı zar ikinci kez atıldığında yine 2 gelebilir mi? **Cevap:** Gelebilir. Üretecin içindeki büyük sayı art arda tekrar etmez, ama zar bu sayının kendisi değil, ondan elde edilen bir simülasyondur (mod 6). Bu yüzden zar değeri art arda aynı gelebilir; örneğin 5'ten sonra yine 1, 1'den sonra yine 1 gelebilir.

## 5. Doğrusal eşlenik üreteç

Hoca bilgisayarlarda gerçekten kullanılan bir mekanizmayı yazdı; bu, az önceki yapıya çok benzer (ekrandan, 00:50:00):

$$R[n] = (a \cdot R[n-1] + c) \bmod m$$

Burada $R[n]$ n'inci rastgele sayı, $R[n-1]$ bir önceki sayıdır. Tahtadaki parametreler:

- $a = 1366$
- $c = 150889$
- $m = 714025$

Hoca bunun yaklaşık 714 binlik bir çevrim verdiğini, bunun yakalanma ihtimalinin düşük olduğunu, farklı parametrelerle çok daha uzun çevrimler kurulabileceğini söyledi.

> **Ders sonrası not:** Altyazıda c değeri "889" gibi duyuluyor; tahtada 150889 yazıyor (ekrandan, 00:50:00). Bu parametrelerle üretecin periyodu tam 714025'tir, yani 0..714024 arasındaki her değer bir turda bir kez geçer (python ile doğrulandı).

> **Ek bilgi (derste anlatılmadı):** Bu tür üretece doğrusal eşlenik üreteç (linear congruential generator, LCG) denir. c ≠ 0 olduğunda tam periyot (m) için bilinen koşullar şunlardır: c ile m aralarında asal olmalı, a-1 m'nin bütün asal çarpanlarına bölünmeli, m 4'e bölünüyorsa a-1 de 4'e bölünmelidir. Burada $m = 5^2 \cdot 13^4$ ve $a - 1 = 1365 = 3 \cdot 5 \cdot 7 \cdot 13$ olduğu için koşullar sağlanır.

## 6. Neden rastgele sayıya ihtiyaç var ve aralığa indirgeme

Aradan sonra hoca rastgele sayıların neden gerektiğini anlattı. Bilgisayarlar deterministik, yani belirlenimci yapılardır: bir önceki durum bir sonrakini belirler. Stokastik yapılar değildirler. Gerçek dünya ise böyle görünmez. Olasılık içeren süreçleri bilgisayar gibi deterministik bir yapıda simüle etmek için rastgele sayı üreteçleri kullanılır: oyunlarda, çeşitli simülasyonlarda, olası durumların olması gereken her yerde.

Üreteçler genelde 1 ile m arasında, m çok büyük olmak üzere sayılar üretir. Bunu örneğin bir zar için 1 ile 6 arasına çekmek gerekir. Tahtadaki formül (ekrandan, 01:05:00):

$$K = (R \bmod n) + 1, \qquad m \gg n$$

$R \bmod n$ ifadesi 0 ile n-1 arasında bir sayı verir; 1 eklenince K, 1 ile n arasında olur.

Hoca bunun genellemesini öğrencilere bıraktı: sayıyı 1..n yerine x..y aralığına (örneğin 49..98) çekmek mümkün müdür, nasıl yapılır? Çok zor olmadığını, önce bu durumu öncekine benzetmeyi düşünebileceklerini söyledi. (Çözüm Örnek Sorular bölümündedir.)

## 7. Deste karıştırma

### 7.1 Saf yöntem ve sorunu

Poker gibi kâğıt oyunlarında her oyunun başında destenin karıştırılması gerekir; deste hep aynı sırada gelirse oyunun anlamı kalmaz. Deste 52 kâğıttan oluşur, yani 1'den 52'ye kadar sayılar karıştırılmak istenir.

İlk akla gelen yol: 1 ile 52 arasında bir sayı üretilir (42), sonra bir tane daha (30), bir tane daha (13). Bir sonraki yine 42 gelirse "42 vardı" denir ve yeniden üretilir (28). Bu, 52 farklı sayı elde edilene kadar sürer. Yöntem çalışır, ama sona doğru üretilmemiş sayılara ulaşmak giderek zorlaşır. Hoca rastgele fonksiyonu çağırma sayısının, üretilen sayının sırasına göre bir grafiğini çizdi (ekrandan, 01:10:00): başlarda her sayı için bir çağrı yeterken sona doğru eğri dikleşir, son sayılar için belki 50 civarında çağrı gerekir.

### 7.2 Yer değiştirerek karıştırma

Hoca daha hızlı bir yol gösterdi (ekrandan, 01:20:00). Dizi önce sıralı tutulur: 1, 2, 3, ..., 51, 52. Sonra 1 ile 52 arasında iki rastgele sayı üretilir, örneğin 13 ve 17; bunlar i ve j olarak alınır ve dizinin i'inci ve j'inci elemanlarının içerikleri değiştirilir. Sonra yeni iki sayı üretilir, örneğin 12 ve 41, onların içerikleri de değiştirilir. Bu işlem bir süre (örneğin 50 kez) tekrarlandığında dizi epey karışmış olur.

Bu yöntemde her yer değiştirme için yapılan rastgele sayı çağrısı sayısı zamanla artmaz; grafikte yatay bir çizgi olarak gösterildi. Her adım aynı sabit sürede biter.

> **Ek bilgi (derste anlatılmadı):** Rastgele iki indisi yer değiştirmek pratikte iyi karıştırır, ama kaç adım gerektiği belirsizdir. Bilinen düzgün yöntem Fisher-Yates karıştırmasıdır: son elemandan başa doğru giderek her k için 1..k arasından rastgele bir j seçilir ve k'inci ile j'inci eleman değiştirilir. Tam n-1 yer değiştirmeyle her sıralama eşit olasılıklı olur.

## 8. Uniform ve normal dağılım

### 8.1 Uniform dağılım

Zar atmak ya da kartları rastgele dizmek uniform süreçlerdir: her değerin gelme olasılığı eşittir. Zarda 6'nın ve 3'ün gelme olasılığının aynı olması istenir.

### 8.2 Gerçek dünyada normal dağılım

Gerçek dünyadaki stokastik süreçler çoğu zaman böyle değildir. Hoca bir sınıftaki öğrencilerin bir dersten aldıkları notları düşündürdü: notlar 0-10, 10-20, ..., 90-100 aralıklarına bölünürse her aralıkta aynı sayıda öğrenci mi olur? Öğrenciler hayır dedi; bir öğrenci parabol gibi, ortası yüksek bir şekil, başka biri ortalamaya yığılma olacağını söyledi. Hoca bunun öğrenci dilindeki karşılığının çan eğrisi olduğunu ekledi.

Çan eğrisinin ortası ortalamadır ($\mu$), yayılımı da varyans/standart sapma ($\sigma$) ile ölçülür (ekrandan, 01:20:00). Ortalamaya her iki taraftan yığılma vardır, yani eğri simetriktir. Matematikte bu Gauss dağılımıdır (Gaussian distribution); hocaya göre daha genel ve etkileyici adı normal dağılımdır, çünkü normalde dağılımlar böyle olur. Ortalama yer değiştirebilir, standart sapma değişebilir: dar ve sivri (küçük varyanslı) ya da geniş ve yayvan (büyük varyanslı) dağılımlar olabilir. Bunların hepsi bu iki parametreyle ayarlanır.

İkinci örnek: duvara kırmızı bir nokta çizilir ve ucu boyalı oklar binlerce kez o noktaya atılır. Duvarda noktanın çevresinde çok yoğun, dışa doğru giderek seyrekleşen izler görülür. Bu da normal dağılımdır.

### 8.3 Grafiğin anlamı: ayrık bir örnek

Hoca grafiğin anlamını ayrık bir örnekle açıkladı (ekrandan, 01:20:00). 1'den 7'ye kadar sayılar üretilsin; bir sayının dizide bulunma olasılığı çubuğun yüksekliğiyle orantılıdır. Hocanın seçtiği oranlar:

| Değer | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|
| Oran | %5 | %10 | %20 | %30 | %20 | %10 | %5 |
| 1000 örnekte yaklaşık adet | 50 | 100 | 200 | 300 | 200 | 100 | 50 |

Oranların toplamı %100'dür; 1000 sayı üretildiğinde yaklaşık 300 tanesi 4, 200'er tanesi 3 ve 5, 100'er tanesi 2 ve 6, 50'şer tanesi 1 ve 7 olur (toplam 1000). Yedi yüzlü bir zarda istenen bu değildir; zarın uniform olması gerekir. Hoca tahtada normal dağılımı kırmızıyla, uniform dağılımı maviyle gösterdi.

## 9. Uniform üreteçten normal benzeri sayı üretmek

### 9.1 Yöntem

Öğrenci notlarını ya da bir fizik motorundaki olasılıklı süreçleri simüle etmek için normal dağılımdan sayı üretmek gerekebilir. Bunun için ayrı bir mekanizma gerekmez; uniform üreteç kullanılır. Amaç, 1 ile N arasında, N/2 civarındaki değerlerin sık, 1 ve N'e yakın değerlerin seyrek geldiği sayılar üretmektir. Tahtadaki yöntem (ekrandan, 01:35:00):

```text
a = uni(1, N)
b = uni(1, N)
c = (a + b) / 2   --> normal
```

Yani iki uniform sayı üretilir, ortalamaları alınır ve sonuç c olarak verilir. Hoca bunun garip bir iddia gibi göründüğünü kabul etti ve öğrencilere neden doğru olduğunu düşünmeleri için yaklaşık 5 dakika verdi.

### 9.2 Açıklama

Hoca 1 ile 100 arasında düşünmeyi önerdi (ekrandan, 01:35:00):

- c = 1 olması için a ve b ne olmalı? Öğrenciler ikisinin de 1 olması gerektiğini söyledi. Başka bir yol yoktur.
- c = 100 için de yalnız a = b = 100 vardır.
- c = 50 için ise çok sayıda farklı (a, b) çifti vardır.

Uçlarda yalnız birer olasılık varken ortaya yaklaştıkça olasılık sayısı çok artar. Bu yüzden c'nin değerleri sayılıp çizildiğinde ortada yığılan bir şekil görülür. Hoca bunu öğrencilerin kendilerinin de kolayca deneyebileceğini söyledi.

> **Ders sonrası not:** Hoca iki uniform sayının ortalamasının normal dağılım verdiğini söyledi. Tam olarak bu ortalama üçgen biçimli bir dağılımdır: 1..100 için a + b = 2 ve a + b = 200 toplamlarını birer çift, a + b = 101 toplamını 100 çift verir ve sayı ortadan uçlara doğrusal olarak azalır (python ile sayıldı). Daha çok uniform sayının ortalaması alındıkça dağılım normal dağılıma yaklaşır (merkezi limit teoremi). Hocanın "herhangi bir dağılımdan üretilenlerin ortalaması Gauss'a yakın olur" sözü de bu teoremle ilgilidir.

Hoca bilgisayarlarda tek dağılımın normal dağılım olmadığını, Bernoulli ve Poisson gibi birçok dağılım bulunduğunu, bunların hepsinin temelde uniform dağılımdan türetildiğini söyledi. Rastgele görünen sayı üreteçleri temelde uniform üretir ve uniform üreteç diğer bütün dağılımlara kaynak olarak kullanılabilir.

## 10. Robotun rastgele yürüyüşü ve if'siz çözüm

### 10.1 Dört yönlü yürüyüş

Bir evin içinde bir robot olsun. Robot dört yöne gidebilir: 1, 2, 3, 4 numaralı yönler. Başlangıç pozisyonu $(x_0, y_0)$'dır; her adımda bu dört yönden biri eşit olasılıkla (uniform) seçilir ve robot bir adım atar. Engel gibi ayrıntılar da eklenebilir ama hoca yalnız rastgele gezinmeye odaklandı.

Akış diyagramı (ekrandan, 01:45:00): kullanıcıdan x, y ve adım sayısı N okunur; i = 1..N döngüsünde `r = random(1, 4)` ile 1 ile 4 arasında uniform bir sayı üretilir. Sonra iç içe kararlar gelir:

```text
r == 1 ise  x = x + 1
değilse r == 2 ise  y = y + 1
değilse r == 3 ise  x = x - 1
değilse (r == 4)  y = y - 1
```

Hoca önce yön değişkenine y adını verdiğini, bunun robotun y koordinatıyla karıştığını fark edip değişkenin adını r yaptı. Dört yönde her seferinde yalnız x ya da yalnız y değişir.

### 10.2 Sekiz yön

Robot çapraz yönlere de gidebilirse sekiz hareket olur. Hoca bunu tahtada bir 3×3 tabloyla gösterdi (ekrandan, 01:50:00); x sağa, y yukarı doğru artar:

| Yön | Yeni konum | dx | dy |
|---|---|---|---|
| 1 | (x+1, y) | 1 | 0 |
| 2 | (x+1, y+1) | 1 | 1 |
| 3 | (x, y+1) | 0 | 1 |
| 4 | (x-1, y+1) | -1 | 1 |
| 5 | (x-1, y) | -1 | 0 |
| 6 | (x-1, y-1) | -1 | -1 |
| 7 | (x, y-1) | 0 | -1 |
| 8 | (x+1, y-1) | 1 | -1 |

Bu durumda if zinciri sekiz dallı olur. Robotun tekerleklerine bağlı olarak 16, 48 ya da daha fazla yönü olabilir. Hoca sordu: if'li yapıyı kullanmadan bu yazılabilir mi? Amaç ölçeklenebilir bir koddur; aksi halde kodun satır sayısı hareket sayısına bağlı olarak artar.

### 10.3 if'siz çözümler

Aradan sonra cevaplar sohbetten toplandı.

Birinci çözüm (öğrencilerden): x ve y için ayrı ayrı 1, 2, 3'ten biri üretilir ve 2 çıkarılır. Sonuç -1, 0 ya da 1 olur ve bu değerler x'e ve y'ye eklenir. Böylece 8 değil 9 durum oluşur; dokuzuncusu (0, 0), yani hareketsiz kalmadır. Hoca bu durumun ayrıca çıkarılabileceğini, ama kalmasının da büyük sorun olmadığını söyledi.

İkinci çözüm (hocadan): 2 satır ve 8 sütundan oluşan bir tablo tanımlanır; birinci satır her yön için Δx'i, ikinci satır Δy'yi tutar (yukarıdaki tablonun dx ve dy sütunları). Sonra `r = random(1, 8)` üretilir ve

$$x = x + dx[r], \qquad y = y + dy[r]$$

yapılır. Yön sayısı ne olursa olsun kodun kendisi değişmez, yalnız tablo büyür.

Aşağıdaki C kodu derste yazılmadı; ikinci çözümden ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve çalıştırıldı (C dizileri 0'dan başladığı için 0. eleman boş bırakıldı):

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main(void) {
    /* indis 1..8 yonler; 0. eleman kullanilmiyor */
    int dx[9] = {0, 1, 1, 0, -1, -1, -1, 0, 1};
    int dy[9] = {0, 0, 1, 1, 1, 0, -1, -1, -1};
    int x, y, n, i, r;
    srand(time(NULL));
    printf("x0 y0 N: ");
    if (scanf("%d %d %d", &x, &y, &n) != 3) return 1;
    for (i = 1; i <= n; i++) {
        r = rand() % 8 + 1;          /* 1..8 */
        x = x + dx[r];
        y = y + dy[r];
        printf("%d: yon %d -> (%d, %d)\n", i, r, x, y);
    }
    return 0;
}
```

## 11. Monte Carlo yöntemiyle pi

Dersin son örneğinde hoca bir akış diyagramı çizdi ve çıktısının ne olacağını sordu (ekrandan, 02:20:00):

```text
START
  oku: N
  S = 0
  i = 1'den N'e kadar:
      x = rand(0, 1)
      y = rand(0, 1)
      x*x + y*y < 1 ise:  S = S + 1
  yaz: S / N
STOP
```

`rand(0, 1)` burada 0 ya da 1 değil, 0 ile 1 aralığında bir gerçel sayı demektir: 0.23, 0.92, 0.99 gibi. Hoca ipucu olarak x ve y'yi iki boyutlu uzayda bir noktanın koordinatları gibi düşünmeyi önerdi ve 5 dakika düşünme süresi verdi; N'nin örneğin 1 milyon olduğunu söyledi.

Öğrencilerin cevabı $\pi/4$ oldu. Sohbetten gelen açıklama: üretilen noktalar birim karenin içindedir; $x^2 + y^2 < 1$ koşulu noktanın merkezi (0, 0) olan, yarıçapı 1 olan çemberin birinci bölgedeki çeyreğinin içinde kaldığını sınar. Bu çeyrek dairenin alanı $\pi \cdot 1^2 / 4 = \pi/4$, birim karenin alanı 1'dir. Noktalar kareye uniform dağıldığı için çeyrek dairenin içine düşenlerin oranı alanların oranına yaklaşır:

$$\frac{S}{N} \approx \frac{\pi}{4} \quad\Rightarrow\quad \pi \approx 4 \cdot \frac{S}{N}$$

Hoca bütün cevapların doğru olduğunu söyledi. N ne kadar büyütülürse sonuç $\pi/4$'e o kadar yakın olur. $\pi$ irrasyonel olduğu için tam değeri bilgisayarda (ya da kâğıtta) saklanamaz, ama yaklaşık değeri için birçok yöntem vardır. Dilenen kadar yaklaşmaya izin veren yöntemler daha güzeldir: burada N artırılarak, dersin ilk haftalarında görülen seri açılımında ise daha çok terim kullanılarak $\pi$'ye istenen kadar yaklaşılabilir.

Aşağıdaki C kodu derste yazılmadı; akış diyagramından ajan tarafından yazıldı, `gcc -Wall` ile derlendi ve N = 1.000.000 ile çalıştırıldı; bir çalıştırmada $S/N = 0.7852$, $4S/N = 3.1408$ çıktı (seed zamana bağlı olduğu için her çalıştırmada biraz farklıdır):

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main(void) {
    long n, i, s = 0;
    double x, y;
    srand(time(NULL));
    printf("N: ");
    if (scanf("%ld", &n) != 1 || n <= 0) return 1;
    for (i = 1; i <= n; i++) {
        x = (double)rand() / RAND_MAX;   /* 0-1 araliginda */
        y = (double)rand() / RAND_MAX;
        if (x * x + y * y < 1)
            s = s + 1;
    }
    printf("S/N = %f\n", (double)s / n);
    printf("4*S/N = %f\n", 4.0 * s / n);
    return 0;
}
```

> **Ek bilgi (derste anlatılmadı):** Rastgele örneklemeyle bir büyüklüğü yaklaşık hesaplama yöntemlerine genel olarak Monte Carlo yöntemleri denir. Bu örnekte hata yaklaşık $1/\sqrt{N}$ ile azalır; bir basamak daha doğruluk için N'yi yaklaşık 100 kat artırmak gerekir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Bir üreteç her sayıyı yalnızca bir önceki sayıdan üretiyor. Üretilen sayılar 3, 7, 19, 42, 3 ise sıradaki sayı nedir?

> **Çözüm (derste verildi):** 7, ardından 19. Her sayı yalnız bir öncekine bağlı olduğu için 3 yeniden geldiğinde dizi oradan aynen tekrar eder.

**Soru 2** (derste sözlü, 00:26:33): 1..m arasındaki sayıları bir turda her biri bir kez geçecek biçimde üreten bir mekanizmanın ürettiği sayıyı tahmin etme olasılığı nedir?

> **Çözüm (derste verildi):** $1/m$. m büyüdükçe tahmin olasılığı küçülür.

**Soru 3** (derste sözlü, 00:43:48, sohbetten): İlk zar 2 geldiyse, ikinci atışta zarın yine 2 gelmesi mümkün müdür?

> **Çözüm (derste verildi):** Mümkündür. Üretecin büyük sayısı art arda tekrar etmez, ama zar onun mod 6 alınmış halidir; zar değerleri art arda aynı olabilir.

**Soru 4** (derste sözlü, 01:04:56): 1..m aralığında üretilen R sayısını x..y aralığına (örneğin 49..98) nasıl çekeriz?

> **Çözüm (derste verilmedi):** Aralıkta $y - x + 1$ değer vardır. $K = x + (R \bmod (y - x + 1))$ kullanılır; $R \bmod (y-x+1)$ 0..y-x arasında olduğu için K, x..y arasında olur. 49..98 için $K = 49 + (R \bmod 50)$. x = 1, y = n alınınca derste verilen $(R \bmod n) + 1$ formülü çıkar.

**Soru 5** (ekrandan, 01:35:00): $a = uni(1, N)$, $b = uni(1, N)$ ve $c = (a+b)/2$ ise c'nin değerleri neden ortada yığılır? c = 1, c = 100 ve c = 50 için (1..100 aralığında) a ve b ne olabilir?

> **Çözüm (derste verildi):** c = 1 için yalnız a = b = 1, c = 100 için yalnız a = b = 100 vardır; c = 50 için çok sayıda (a, b) çifti vardır (a + b = 100 olan 99 çift). Ortadaki değerlere çok daha fazla çiftle ulaşıldığı için dağılım ortada yığılır. (Tam şekli üçgendir; bkz. 9.2'deki ders sonrası not.)

**Soru 6** (ekrandan, 01:50:00): Sekiz yöne gidebilen bir robotun rastgele yürüyüşünü, yön sayısına göre büyüyen if zinciri kullanmadan nasıl yazarsınız?

> **Çözüm (derste verildi):** (1) x ve y için ayrı ayrı `random(1, 3) - 2` üretip eklemek (-1, 0, 1; hareketsiz (0, 0) durumu da çıkar). (2) dx ve dy tabloları tutup `r = random(1, 8)`, `x = x + dx[r]`, `y = y + dy[r]` yapmak. C kodu 10.3'tedir.

**Soru 7** (ekrandan, 02:20:00): N kez 0 ile 1 arasında x ve y üretilip $x^2 + y^2 < 1$ olduğunda S bir artırılıyor. Sonunda yazdırılan $S/N$ neye yaklaşır?

> **Çözüm (derste verildi):** $\pi/4$. (x, y) birim karede rastgele bir noktadır; koşul noktanın birim çeyrek dairenin içinde olduğunu sınar ve oran, alanların oranı olan $\pi/4$'e yaklaşır. $4S/N \approx \pi$; N büyüdükçe yaklaşım iyileşir.

## Dersin Toparlaması

Bu derste bilgisayarların rastgele sayıyı nasıl ürettiği adım adım kuruldu. Çember üzerinde nokta birleştirme deneyindeki `yi = (i * s) mod m` yinelemesinin aslında bir sayı üreteci olduğu, uygun (m, s) seçildiğinde uzun ve tekrarsız bir dizi verdiği gösterildi. Her sayı bir öncekinden üretildiği için bu süreç deterministiktir; bilgisayar gerçek rastgelelik değil, sözde rastgelelik üretir. İllüzyonun sürmesi için m büyük olmalı ve seed her çalıştırmada değişmelidir (C'de zamana bağlanır). Gerçekte kullanılan doğrusal eşlenik üreteç $R[n] = (a R[n-1] + c) \bmod m$ ile örneklendi.

Ardından üretilen sayıların kullanımı ele alındı: $(R \bmod n) + 1$ ile aralığa indirgeme, yer değiştirmeyle sabit maliyetli deste karıştırma, uniform ile normal dağılım farkı ve iki uniform sayının ortalamasıyla ortada yığılan bir dağılım elde etme. Robotun rastgele yürüyüşünde if zinciri yerine dx/dy tablosu kullanmanın kodu ölçeklenebilir yaptığı görüldü. Son olarak birim karede rastgele noktalarla $\pi$'nin yaklaşık hesaplandığı Monte Carlo örneği çözüldü; hoca bunu ilk haftalardaki seri açılımıyla $\pi$ hesabına bağladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
