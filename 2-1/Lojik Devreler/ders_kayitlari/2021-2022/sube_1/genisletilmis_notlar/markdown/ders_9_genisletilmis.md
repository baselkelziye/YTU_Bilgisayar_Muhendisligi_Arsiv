# Ders 9 Genişletilmiş Notu: JK Flip-Flop ile Senkron Devre Sentezi, Saklayıcılar, Sayıcılar ve Bellekler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. JK flip-flop ile sentez örneği: havuz platformu
- 2. Saklayıcılar (register)
- 3. Sayıcılar (counter)
- 4. Bellekler
- Örnek Sorular

## 1. JK Flip-Flop ile Sentez Örneği: Havuz Platformu

Dersin ilk bölümü, JK ve D flip-floplarla ilgili bir sentez sorusuna ayrıldı. Hoca soruyu tahtada (Microsoft Whiteboard üzerinde) bir çizimle anlattı (ekrandan, 00:10:00).

### 1.1 Problemin tanımı

Bir havuz ve havuzun yanında bir atlama platformu var. İnsanlar bir merdivenden sırayla çıkıp platforma geliyor. Platform en çok 3 kişi taşıyabiliyor. Dördüncü kişi çıktığında, yaylı bir sistem varmış gibi platform aşağı eğiliyor ve üstündekilerin hepsi havuza dökülüyor. Üstündekiler düştükten sonra platform eski hâline geliyor.

Tahtadaki tanımlar (ekrandan, 00:10:00):

- Giriş $P$ (merdivenden gelen kişiler, "people"):
  - $P=0$ ise platformdaki kişi sayısı değişmiyor.
  - $P=1$ ise platforma bir kişi daha çıkıyor.
- Çıkış $F$:
  - $F=0$ ise platform normal konumda.
  - $F=1$ ise platform düşme konumunda.

Arka arkaya üç tane 1 geldikten sonra bir 1 daha gelirse platform açılır, kişiler havuza düşer ve platform başa döner. Hoca bunun bir sentez problemi olduğunu, yani sözel tanımdan bir devre oluşturulacağını belirtti.

### 1.2 Durum diyagramı

Platformda 0, 1, 2 ya da 3 kişi bulunabilir. Bu yüzden dört durum vardır.

> **Hocanın vurgusu:** Bu tür sentez problemlerinde doğru sayıda durum oluşturmak çok önemlidir. Önce durum diyagramı doğru kurgulanmalıdır.

Oklar "giriş/çıkış", yani $P/F$ biçiminde etiketlenir. Her düğümden girişin bütün kombinasyonları için bir ok çıkmalıdır. Tek girişli bu problemde her durumdan $P=0$ ve $P=1$ için iki ok çıkar. İki bitlik bir giriş olsaydı 00, 01, 10 ve 11 için dört ok gerekirdi.

Diyagram şöyledir (ekrandan, 00:15:00 ve 00:25:00):

```text
Durum (kişi sayısı)   P=0 iken          P=1 iken
0                     0'da kalır, 0/0   1'e geçer, 1/0
1                     1'de kalır, 0/0   2'ye geçer, 1/0
2                     2'de kalır, 0/0   3'e geçer, 1/0
3                     3'te kalır, 0/0   0'a döner, 1/1
```

Çıkış yalnız bir yerde 1 olur: platformda 3 kişi varken bir kişi daha geldiğinde. Bu geçişte hem platform eğilir hem de 0 kişi durumuna dönülür.

### 1.3 Flip-flop sayısı ve durum kodlaması

**Soru:** Bu devre JK flip-floplarla gerçeklenecekse kaç flip-flop gerekir? **Cevap:** Bir öğrenci "iki" dedi; hoca doğruladı. Dört durum olduğu için iki flip-flop yeterlidir (tahtada "2FF (4 durum)" yazıyor, ekrandan 00:25:00).

Flip-flop çıkışları $Q_1$ ve $Q_0$'dır. Durumlar şöyle kodlanır: $00$ = 0 kişi, $01$ = 1 kişi, $10$ = 2 kişi, $11$ = 3 kişi. Şimdiki durum bitleri ve giriş birlikte üç değişkenlidir, bu yüzden tabloda $Q_1Q_0P$ sırasıyla $000$'dan $111$'e kadar sekiz satır vardır.

### 1.4 Durum tablosu

Tabloda soldaki $Q_1Q_0$ şimdiki durumu (küçük $y$), $Q_1^+Q_0^+$ bir sonraki durumu (büyük $Y$) gösterir. Satırlar şöyle okunur: $00$ durumunda kimse gelmezse $00$'da kalınır, bir kişi gelirse $01$'e geçilir. $01$ durumunda kimse gelmezse aynı yerde kalınır, bir kişi daha gelirse $10$'a geçilir. $10$'da $P=1$ ile $11$'e, $11$'de $P=1$ ile $00$'a dönülür. $F$ yalnız son satırda 1'dir (ekrandan, 00:20:00):

```text
Q1 Q0  P | Q1+ Q0+ | F
 0  0  0 |  0   0  | 0
 0  0  1 |  0   1  | 0
 0  1  0 |  0   1  | 0
 0  1  1 |  1   0  | 0
 1  0  0 |  1   0  | 0
 1  0  1 |  1   1  | 0
 1  1  0 |  1   1  | 0
 1  1  1 |  0   0  | 1
```

### 1.5 JK uyarma tablosu ile flip-flop girişleri

Tabloyu doldururken JK flip-flopun uyarma tablosu kullanılır. Bu tablo, şimdiki durum $y$ ve bir sonraki durum $Y$ ikilisi için $J$ ve $K$ değerlerini verir (ekrandan, 00:25:00):

```text
y Y  | J K
0 0  | 0 φ
0 1  | 1 φ
1 0  | φ 1
1 1  | φ 0
```

Hoca, $0\to0$ için $J=0$ ve $K$'nın önemsiz ($\phi$) olduğunu, $0\to1$ için $J$'nin mutlaka 1, $K$'nın $\phi$ olduğunu hatırlattı. Her flip-flop için ayrı ayrı bakılır: $J_1K_1$ için $Q_1\to Q_1^+$, $J_0K_0$ için $Q_0\to Q_0^+$ ikilisi okunur.

> **Hocanın vurgusu:** Burada doğru yerlere bakmak lazım. $J_1K_1$ doldurulurken yalnız $Q_1$ ile $Q_1^+$ sütunlarına, $J_0K_0$ doldurulurken yalnız $Q_0$ ile $Q_0^+$ sütunlarına bakılır.

Derste satırlar birer birer dolduruldu. Örneğin $Q_0$ için ikinci satırda $0\to1$ olduğundan $1\phi$ yazıldı; bir öğrenci bunu "1 ve $\phi$" diye söyledi. $Q_0$'ın $1\to0$ olduğu satır sorulduğunda bir öğrenci "$\phi1$" cevabını verdi ve hoca doğruladı. Tamamlanmış tablo şöyledir (ekrandan, 00:25:00):

```text
Q1 Q0  P | J1 K1 | J0 K0
 0  0  0 | 0  φ  | 0  φ
 0  0  1 | 0  φ  | 1  φ
 0  1  0 | 0  φ  | φ  0
 0  1  1 | 1  φ  | φ  1
 1  0  0 | φ  0  | 0  φ
 1  0  1 | φ  0  | 1  φ
 1  1  0 | φ  0  | φ  0
 1  1  1 | φ  1  | φ  1
```

### 1.6 Karnaugh haritaları

Her flip-flop girişi için üç değişkenli bir Karnaugh haritası kurulur. Satırlar $P$ (0, 1), sütunlar $Q_1Q_0$ (00, 01, 11, 10) olarak düzenlenir.

> **Hocanın vurgusu:** Değerleri haritada uygun yerlere taşımak çok önemlidir. Sütunların Gray sırasıyla (00, 01, 11, 10) yazıldığına dikkat edilmelidir.

$J_1$ haritası: $Q_1=0$ sütunlarında (00 ve 01) değerler tablodan alınır. 00 sütununda iki satır da 0, 01 sütununda $P=0$ için 0, $P=1$ için 1'dir. $Q_1=1$ sütunlarının hepsi $\phi$'dir.

```text
J1:      Q1Q0=00  01  11  10
P=0          0     0   φ   φ
P=1          0     1   φ   φ
```

Tek 1, sağındaki $\phi$ ile ikili komşuluk oluşturur. Bu komşulukta $P=1$ ve $Q_0=1$ sabit kalır, $Q_1$ değişir. Sonuç $J_1=Q_0P$'dir (ekrandan, 00:30:00).

**Soru:** $J_1$'i neden $Q_0P$ yaptım, neden yalnız bu iki gözü aldım ve öteki $\phi$'leri neden 0 kabul ettim? **Cevap:** Bir öğrenci, yalnız 1'in yanındaki $\phi$'yi 1 almanın en büyük işe yarar komşuluğu verdiğini, öteki $\phi$'ler 1 alınırsa fonksiyonun daha fazla indirgenemeyeceğini (fazladan terim gerekeceğini) söyledi. Hoca da bunu onayladı: o $\phi$'ler de 1 alınsaydı ayrıca bir komşuluk daha alıp ek bir terim yazmak gerekecekti. Bu yüzden onlar 0 kabul edilir. Komşuluk belirlendikten sonra değişmeyen değişkenler okunur: $P$ ve $Q_0$.

$K_1$ haritası: bu kez $Q_1=1$ sütunları doldurulur, $Q_1=0$ sütunlarının hepsi $\phi$'dir. Tek 1, her şeyin 1 olduğu $Q_1Q_0P=111$ gözündedir (ekrandan, 00:30:00):

```text
K1:      Q1Q0=00  01  11  10
P=0          φ     φ   0   0
P=1          φ     φ   1   0
```

**Soru:** $K_1$ için ne yaparız? **Cevap:** Bir öğrenci, 1'in yanındaki $\phi$'yi 1 yaparak ikili komşuluk kurulacağını ve $P\cdot Q_0$ çıkacağını söyledi. Hoca doğruladı: $K_1=PQ_0$. Demek ki $J_1$ ile $K_1$ aynıdır, ikisi de $Q_0$ ile $P$'nin VE işlemidir.

Hoca $J_0$ ve $K_0$'ın da birbirine eşit olduğunu ve yalnız $P$ girişinden oluştuğunu söyledi; haritalarını öğrencilere bıraktı. Sonuç tahtada yazılıdır (ekrandan, 00:30:00):

$$J_1 = K_1 = Q_0 P, \qquad J_0 = K_0 = P$$

### 1.7 Çıkış fonksiyonu

Hoca devreyi çizerken $F$ çıkışının unutulduğunu fark etti ve onun için de harita kurdu. $F$ sütununda yalnız bir yerde ($Q_1Q_0P=111$) 1 vardır, diğer her yer 0'dır.

> **Hocanın vurgusu:** Dikkat edin, burada $\phi$ yok. $\phi$ olmayınca tek göz tek başına kalır.

Bu nedenle $F = Q_1 Q_0 P$ olur; $Q_1$, $Q_0$ ve $P$ ortak bir VE kapısıyla birleştirilerek $F$ elde edilir.

### 1.8 Devre

Devrede iki JK flip-flop vardır: üstteki daha ağırlıklı olan $JK_1$, alttaki $JK_0$. Saat girişleri ortaktır (CLK). Çıkışlar $Q_1$, $\overline{Q_1}$, $Q_0$, $\overline{Q_0}$'dır. Bağlantılar:

- $Q_0$ ile $P$ bir VE kapısına girer, çıkışı hem $J_1$'e hem $K_1$'e bağlanır.
- $P$ girişi doğrudan $J_0$ ve $K_0$'a bağlanır.
- $Q_1$, $Q_0$ ve $P$ üç girişli bir VE kapısına girer, çıkışı $F$'dir.

$F=1$ olduğunda platform aşağı eğilir. Hoca böylece sözel bir mantık probleminin lojik devre problemine dönüştürülüp çözüldüğünü belirtti.

> **Ek bilgi (derste anlatılmadı):** JK flip-flopta $J=K=1$ iken çıkış tersine döner (toggle), $J=K=0$ iken korunur. Bu yüzden $J_0=K_0=P$ olan alt flip-flop her $P=1$ geldiğinde tersine döner, $J_1=K_1=Q_0P$ olan üst flip-flop ise $Q_0=1$ iken bir kişi geldiğinde tersine döner. Bu, büyük olasılıkla girişi $P$ olan 2 bitlik bir yukarı sayıcının (modulo-4) yapısıyla aynıdır.

## 2. Saklayıcılar (Register)

### 2.1 Temel bellek birimlerinden büyük yapılara

Hoca bu bölümde kısa bir genel bilgi vereceğini, konuların bilgisayar donanımı ve mikroişlemciler derslerinde ayrıntılı işleneceğini söyledi. Flip-floplar temel hafıza birimidir. Temel hafıza birimi olarak flip-floplar ve tutucular (latch) vardır; tutucular derste ayrıca anlatılmadı, ama onlar da kapılarla yapılan benzer devre elemanlarıdır. Bunlar bir bitlik birimlerdir. Bir araya gelmeleriyle saklayıcılar (register), sayıcılar (counter) ve RAM, ROM gibi bellek elemanları oluşur (ekrandan, 00:35:00).

### 2.2 Saklayıcının tanımı

Saklayıcı (register), bit düzeyinde birimlerle ifade edilir: 4 bitlik, 8 bitlik, 16 bitlik gibi. Örneğin dört flip-flop yan yana konursa 4 bitlik bir saklama birimi elde edilir. Saklayıcı, tuttuğu veri üzerinde öteleme, sıfırlama ve birleme gibi yalın işlemler dışında bir işlem yapmaz; yalnız veriyi tutmaya yarar. Bu yüzden aritmetik ya da mantıksal işlemlerde işlenenlerin ve işlem sonuçlarının saklanmasında kullanılır. Daha çok mikroişlemcilerin içinde, işlem yapan birimin (aritmetik mantık biriminin) sonuçlarını tutar.

### 2.3 4 bitlik paralel saklayıcı

4 bitlik bir saklayıcı dört D flip-flopla ($D_3, D_2, D_1, D_0$) yapılır. Giriş 0, 1, 2, 3 bitleri paralel olarak flip-flopların D girişlerine verilir. Flip-flopların senkron çalışması için hepsi aynı saat hattına bağlanır. Sıfırlama (reset) uçları, varsa birleme uçları da ortak bağlanabilir. Çıkışlar (Ç3, Ç2, Ç1, Ç0) her flip-floptan ortak biçimde alınır. Böylece veri paralel girer ve paralel çıkar.

### 2.4 Ötelemeli saklayıcı (shift register)

Öteleme yapılacaksa çıkışlar doğrudan dışarı alınmaz; bir flip-flopun çıkışı bir sonrakinin girişine bağlanır, yani flip-floplar seri bağlanır. Böylece tuttuğu veriyi sağa ya da sola öteleyen saklayıcı oluşur. Buna ötelemeli kaydedici ya da ötelemeli saklayıcı (shift register) denir.

**Soru:** Ötelemeli saklayıcıyı normal saklayıcıdan nasıl ürettiğimizi anlayamadım. **Cevap:** Normal saklayıcıda her flip-flopun girişine ayrı bir bit verilir ve çıkıştan alınır. Ötelemeli saklayıcıda ise bilgi seri olarak, örneğin 4 saat çevriminde verilir. 1011 bilgisi yüklenmek istensin:

- 1. saat: ilk 1 verilir, ilk flip-flopta oluşur.
- 2. saat: sıradaki bit verilir; flip-flop bir saat gecikmeli olduğu için önceki 1 bir sonraki hücreye geçer. Diğer hücrelerin değeri henüz belirsizdir.
- 3. saat: 0 verilir; 0 ilk hücreye girer, önceki bitler birer hücre kayar.
- 4. saat: son 1 verilir; 0 ve önceki 1'ler birer hücre daha kayar.

Böylece 1011 bilgisi 4 saat çevriminde saklayıcıya ötelenmiş olur.

Hoca bunu bir komutla da örnekledi: saklayıcıdaki her göz bir flip-flop olsun ve "A saklayıcısını sağa bir birim ötele" komutu verilsin. En sağdaki (en anlamsız) bit dışarı çıkar, diğer bitler birer göz sağa kayar. En sola ne gireceği yapıya bağlıdır: halka şeklindeyse dışarı çıkan bit başa gelir, değilse başa 0 girer (sanki bir sıfır tamponu girmiş gibi). Tahtada $0110110$ benzeri bir sayının sağa ötelenmiş hâli gösterildi (ekrandan, 00:45:00).

### 2.5 Giriş ve çıkış türlerine göre saklayıcılar

- PIPO (paralel giriş, paralel çıkış): $G_0$'dan $G_m$'ye kadar bütün bitler aynı anda verilir ve bütün çıkışlar aynı anda görünür (ekrandan, 00:40:00).
- SIPO (seri giriş, paralel çıkış): veri tek bir girişten ($G_s$) girer, her saat çevriminde bir sonraki hücreye ötelenir; çıkışlar paralel okunur (ekrandan, 00:40:00).
- SISO (seri giriş, seri çıkış): paralel çıkış yoktur; her saat çevriminde bir bit girer, bir bit çıkar.
- PISO (paralel giriş, seri çıkış): bitler paralel yüklenir, tek bir çıkıştan sırayla alınır.

Bu dört türün her biri ayrı üretilebildiği gibi, hangi türde çalışacağı programlanabilen evrensel (universal) saklayıcılar da vardır.

## 3. Sayıcılar (Counter)

### 3.1 Tanım ve sınıflandırma

Sayıcılar da saklayıcılar gibi n bitlik bilgi tutar; derste 4 bitlik yapı kullanıldı, ama 8, 16, 32 bitlik yapılara genişletilebilir. Farkı, her saat çevriminde tuttukları değeri belirli bir sırayla değiştirmeleridir. Girişe bağlı değil, içindeki bilgiyi artırıp azaltmaya göre çalışırlar. Örneğin 4 bitlik yukarı sayıcı 0000'dan başlar ve 1111'e kadar sayar.

Sayıcılar şu ölçütlere göre adlandırılır:

- Bit sayısına göre: 4 bitlik, 8 bitlik sayıcı.
- Sayma moduna göre: yukarı, aşağı, tek sayılar, özel sayma.
- Çalışma moduna göre: tek modlu (yalnız yukarı ya da yalnız aşağı), çok modlu (yukarı/aşağı ya da özel tasarım arasında seçilebilir).
- Durum sayısına göre: modulo-N, örneğin 5 durumlu sayıcı.
- Geçiş fonksiyonlarının zamanlamasına göre.

Genel blok gösteriminde sayıcının n bitlik girişi ve n bitlik çıkışı, sıfırlama ve birleme uçları olabilir. Hatta küçük bir eğik çizgi ve yanına yazılan $n$, o hattın aslında n tane kablodan oluştuğunu gösterir; böylece çizim karmaşıklaşmaz (ekrandan, 00:50:00).

### 3.2 Bilinen sayıcı türleri

Tahtada şu örnekler yazıldı (ekrandan, 00:50:00):

- İkili (binary) sayıcı.
- Ondalık sayıcı: 0000'dan 1001'e, yani 0 ile 9 arasında sayar.
- Gray kod sayıcı: her adımda yalnız bir bit değişir. 4 bitlik örnek: $0000 \to 0001 \to 0011 \to 0010$. İkili sırada 0001'den 0010'a geçerken iki bit birden değişirdi; Gray kodda bunun yerine 0011'e geçilir, sonra yalnız en ağırlıksız bit değişerek 0010'a gelinir.
- Halka sayıcı: tek bir 1 her adımda bir basamak kaydırılır. 8 bitlik örnek: $00000001 \to 00000010 \to 00000100 \to \dots \to 10000000$, sonra başa döner. Kaç bit varsa o kadar durum oluşur.
- Modulo sayıcı: modulo-N sayıcı 0 ile $N-1$ arasında sayar, sonra 0'a döner. Modulo-8 sayıcı 0–7, modulo-12 sayıcı 0–11 arasında sayar.
- Ripple sayıcı: asenkron davranış gösteren sayıcı.

### 3.3 Örnek: 3 ile 14 arasında sayan devre

Elde 4 bitlik bir modulo-16 sayıcı var; bu aslında 0000'dan 1111'e sayan ikili sayıcıyla aynıdır. Amaç 3 ile 14 arasında sayan, 14'ten sonra 3'e dönen bir devre yapmak. Durum tablosunda şimdiki durum $Q_3Q_2Q_1Q_0$, bir sonraki durum $Q_3^+Q_2^+Q_1^+Q_0^+$'dır:

```text
Şimdiki (Q3Q2Q1Q0)   Sonraki
0011 (3)             0100 (4)
0100 (4)             0101 (5)
...                  ...
1110 (14)            0011 (3)
```

Çözüm (ekrandan, 00:55:00):

- Sayıcının paralel yükleme girişlerine $G_3G_2G_1G_0 = 0011$ bağlanır.
- Sayıcının içindeki saklayıcıya girişleri yüklemek için bir "yükle" girişi vardır.
- Yalnız 1110 durumunda 1, diğer bütün durumlarda 0 veren bir tetik fonksiyonu kurulur. Karnaugh haritasında tek bir 1 olacağı için bu fonksiyon $Q_3 Q_2 Q_1 \overline{Q_0}$'dır.
- $Q_0$ bir DEĞİL kapısından geçirilir; $Q_3$, $Q_2$, $Q_1$ ve $\overline{Q_0}$ dört girişli bir VE kapısına verilir; VE çıkışı "yükle" ucuna bağlanır.

Sayıcı 14'e (1110) ulaştığında VE çıkışı 1 olur ve yükleme yapılır. Sayıcı 14'ten 15'e geçeceğine girişlerdeki 3 değerini yükler, sayma 3'ten devam eder.

## 4. Bellekler

### 4.1 Bellek türleri

Derste RAM, ROM, PROM, EPROM, EEPROM ve CAM sayıldı (ekrandan, 01:00:00).

- RAM (Random Access Memory, rastgele erişimli bellek): her bellek gözüne sıralı olarak değil, adresi verilerek doğrudan erişilir; içerik yazılıp okunabilir.
- ROM (Read Only Memory, yalnız okunur bellek): gözlerdeki değerler bir kez yazılır, sonra yalnız okunur. Yine adres verilir ama içerik yalnız okunabilir. Normalde üretici bilgiyi bir kez oluşturur ve bir daha değiştirilmez.
- PROM (programlanabilir ROM): bilgiyi fabrikada değil, kullanıcının bir kez yazabildiği yapı.
- EPROM (Erasable Programmable ROM): hem silinebilir hem programlanabilir. RAM'e benzer ama çok daha yavaştır. Eski yapılarda çipin üstünde cam bir pencere bulunur; çip kapalı bir ortamda morötesi ışık altında 10–15 dakika bekletilince içi silinir, sonra yeniden yazılabilir.
- EEPROM (Electrically Erasable Programmable ROM): silme elektriksel olarak, bir "sil" ucu ile yapılır; pencereye gerek kalmamıştır.
- CAM (Content Addressable Memory, içerikle adreslenen ya da asosyatif bellek): bölüm 4.6'da.

### 4.2 Bellek boyutu: $2^k \times n$

Bellek, saklayıcıların Lego gibi üst üste konmasıyla düşünülebilir. Her bellek gözünün kendine ait bir adresi vardır. Örneğin 8 göz üst üste konursa adresler $000, 001, \dots, 111$ olur. Her gözün kaç bit olduğu ayrıca belirlenir. Gözler 8 bitlikse bu bellek $8 \times 8$'dir: 8 bitlik, 8 gözlü ("8 tane oda var"). Aynı 8 göz 2 bitlik olsaydı $8\times2$ olurdu ve her gözde örneğin $01$ gibi 2 bit saklanırdı.

Genel gösterim $2^k \times n$'dir: $2^k$ göz (oda) sayısını, $n$ her gözdeki bit sayısını verir. Örneğin $2^{10}$ gözlü bellek 1K gözlüdür (1024 oda). İkinin kuvvetleri tahtada yazıldı (ekrandan, 01:00:00): $2^0=1$, $2^1=2$, $2^3=8$, $2^7=128$, $2^8=256$, $2^9=512$, $2^{10}=1024=1\text{K}$. $1\text{M}\times8$ bir RAM, gözleri 8 bitlik ve 1M gözlü bir bellektir; ikili sistemde $1\text{M}=2^{20}$'dir.

> **Ders sonrası not:** Altyazıda 1 mega "10.048.576" diye geçiyor; doğrusu $2^{20} = 1\,048\,576$'dır. Bu büyük olasılıkla Whisper hatasıdır. Hoca $2^8$ için önce 128 dedi, sonra kendisi düzeltip $2^7=128$, $2^8=256$ yazdı.

### 4.3 RAM'in uçları

RAM'e erişmek için önce hangi göze ulaşılacağını gösteren adres gerekir. $2^k$ göz için k bitlik adres girişi gerekir; örneğin 8 bitlik adres $01101100$ gibi bir göz seçer (ekrandan, 01:05:00). Ayrıca okuma mı yazma mı yapılacağı belirtilmelidir. Bunun için tek bitlik bir Oku/$\overline{\text{Yaz}}$ ucu vardır: 1 verilirse okunur, 0 verilirse yazılır. Sıfırda etkin olanın üstü çizilir. Veri girişi ve çıkışı n bitliktir; n bitlik giriş ve çıkış aynı bacaklardan, iki yönlü olarak da verilebilir.

**Soru:** Oku/Yaz ucunda "Yaz"ın üstünde neden çizgi var? **Cevap:** Çipe tek bitlik bir giriş verildiğinde yalnız 0 ya da 1 verilebilir, yani iki durum anlatılabilir. Hangi değerin okuma, hangisinin yazma olduğu bilinmezse uç kullanılamaz. "Yaz"ın üstündeki çizgi, yazmanın 0'da etkin olduğunu, dolayısıyla okuma için 1, yazma için 0 gönderilmesi gerektiğini gösterir (ekrandan, 01:15:00).

### 4.4 Statik ve dinamik RAM

İki tür RAM yapısı vardır:

- Statik RAM: flip-floplar ya da tutucular kullanılır. Devreye elektrik verildiği sürece bilgi korunur. Daha pahalıdır, bu yüzden daha az kullanılır.
- Dinamik RAM (DRAM): kapasitör ve transistör kullanılır. Kapasitörün boşalmasını engellemek için bilgi belirli aralıklarla tazelenmelidir (refresh). Daha ucuz olduğu için PC'lerdeki RAM'ler daha çok DRAM yapısındadır.

### 4.5 RAM'in iç yapısı

En temel eleman hücredir. Hücrenin girişi, çıkışı, seçme (etkinleştirme) ucu ve Oku/Yaz ucu vardır. $2^k \times n$ bellekte her satırda (odada) n hücre bulunur; bellek bu temel saklama hücrelerinden oluşur.

Adres k bitlik bir kod çözücüye verilir. Kod çözücünün $2^k$ çıkışı vardır ve bunlardan yalnız biri etkin olur, yani yalnız bir satır seçilir. Seçilen satıra yazma ya da okuma bir denetim (kontrol) birimiyle yapılır. Denetim birimine Oku/$\overline{\text{Yaz}}$ bilgisi, n bitlik veri giriş/çıkışı ve birimi etkinleştiren bir enable ucu verilir (ekrandan, 01:10:00).

ROM'un en temel hâli de $2^k\times n$ yapısındadır. İçerik baştan bir kez yazıldığı için Oku/Yaz ucu bulunmayabilir: yalnız k bitlik adres verilir, n bitlik veri çıkışı alınır. Programlanabilir türlerle birlikte Oku/Yaz uçları ve iki yönlü veri giriş/çıkışı eklenir, EEPROM'da ayrıca bir "sil" ucu bulunur (ekrandan, 01:15:00).

### 4.6 İçerikle adreslenen bellek (CAM)

Asosyatif bellek ya da CAM, bir bellek gözüne erişmek için adres bilgisine ihtiyaç duymaz; içerikle erişilir. Standart bir ROM'da bir bilginin varlığını arayıp ona erişmek için saklandığı gözün adresini bilmek gerekir. Adres bilinmiyorsa gözler, yani her oda tek tek aranmalıdır; bu karmaşık bir işlemdir. Asosyatif bellekte erişilmek istenen verinin bir kısmı, etiket (tag) olarak adres bilgisiymiş gibi verilir. Maskeleme yapılarak olası gözler bulunur, sonra bu gözlerde arama yapılır ve "bulundu/bulunamadı" bilgisi döner. Belli bir bellek adresi yoktur; hem okuma hem yazma için kullanılabilir. Hoca bunun daha karmaşık bir teknoloji olduğunu ve ileride tekrar görüleceğini söyledi.

### 4.7 Programlanabilir ardışıl devreler

Son olarak hoca, kombinezonsal devrelerdeki programlanabilir yapılar gibi ardışıl devrelerde de programlanabilir yapılar bulunduğunu belirtti. Bunlarda JK, D gibi flip-floplar ile programlanabilir kombinezonsal kısımlar (PLA benzeri) bir arada bulunur ve genel amaçlı devreler oluşturulabilir.

## Örnek Sorular

### Soru 1: Havuz platformu (ekrandan, 00:10:00; çözüm 00:25:00 ve 00:30:00)

Bir atlama platformu en çok 3 kişi taşıyabiliyor; dördüncü kişi çıkınca platform eğilip herkesi havuza döküyor ve eski hâline geliyor. Giriş $P$: $P=0$ ise platformdaki kişi sayısı değişmiyor, $P=1$ ise bir kişi daha çıkıyor. Çıkış $F$: $F=0$ platform normal, $F=1$ düşme konumu. Devreyi JK flip-floplarla tasarlayın.

> **Çözüm (derste verildi):** 4 durum, 2 JK flip-flop ($Q_1Q_0$: 00, 01, 10, 11 = 0, 1, 2, 3 kişi). Durum tablosu ve uyarma tablosu bölüm 1.4 ve 1.5'tedir. Karnaugh haritalarından $J_1=K_1=Q_0P$, $J_0=K_0=P$, $F=Q_1Q_0P$ bulunur. Devre: ortak saatli iki JK flip-flop, $Q_0P$ için bir VE kapısı, $F$ için üç girişli bir VE kapısı.

### Soru 2: Kaç flip-flop gerekir? (derste sözlü, 00:14:16)

Platform problemi JK flip-floplarla gerçeklenecekse kaç flip-flop kullanılmalıdır?

> **Çözüm (derste verildi):** Dört durum olduğu için $\lceil \log_2 4 \rceil = 2$ flip-flop.

### Soru 3: $J_1$ neden $Q_0P$? (derste sözlü, 00:26:23)

$J_1$ haritasında neden yalnız 1 ile yanındaki $\phi$ alındı ve öteki $\phi$'ler neden 0 kabul edildi?

> **Çözüm (derste verildi):** $\phi$'ler istenildiği gibi 0 ya da 1 alınabilir. 1'in yanındaki $\phi$ 1 alınınca en büyük işe yarar komşuluk elde edilir. Öteki $\phi$'ler de 1 alınsaydı onları kapsamak için ek komşuluk ve ek terim gerekirdi; bu yüzden 0 alınır. Komşulukta değişmeyen değişkenler $P$ ve $Q_0$ olduğundan $J_1=Q_0P$.

### Soru 4: $K_1$ için ne yapılır? (derste sözlü, 00:28:42)

$K_1$ haritasında tek 1 ($Q_1Q_0P=111$) var. $K_1$ nasıl indirgenir?

> **Çözüm (derste verildi):** 1'in yanındaki $\phi$ ($Q_1Q_0P=011$) 1 alınarak ikili komşuluk kurulur: $K_1 = P\,Q_0$.

### Soru 5: $J_0$ ve $K_0$ haritaları (derste sözlü, 00:29:46)

Hoca $J_0$ ve $K_0$ haritalarının çıkarılmasını öğrencilere bıraktı.

> **Çözüm (derste verilmedi):** $J_0$ haritasında 1'ler $Q_1Q_0P=001$ ve $101$ gözlerinde, $\phi$'ler $Q_0=1$ olan bütün gözlerdedir. $P=1$ satırının tamamı (1'ler ve $\phi$'ler) dörtlü komşuluk oluşturur: $J_0=P$. $K_0$ haritasında 1'ler $011$ ve $111$ gözlerinde, $\phi$'ler $Q_0=0$ olan bütün gözlerdedir; yine $P=1$ satırı dörtlü komşuluktur: $K_0=P$. Tablo python ile kontrol edildi. Hocanın verdiği sonuç $J_0=K_0=P$ ile aynıdır.

### Soru 6: 3 ile 14 arasında sayan sayıcı (ekrandan, 00:55:00)

Paralel yüklemeli 4 bitlik bir modulo-16 sayıcı kullanarak 3 ile 14 arasında sayan, 14'ten sonra 3'e dönen devreyi tasarlayın.

> **Çözüm (derste verildi):** Paralel girişlere $G_3G_2G_1G_0=0011$ bağlanır. Tetik fonksiyonu $Q_3Q_2Q_1\overline{Q_0}$ (yalnız 1110 iken 1) dört girişli bir VE kapısıyla gerçeklenir ve çıkışı "yükle" ucuna bağlanır. Sayıcı 14'e gelince 15'e geçmek yerine 3'ü yükler.

### Soru 7: Ötelemeli saklayıcıya seri yükleme (derste sözlü, 00:41:57)

Ötelemeli saklayıcı normal saklayıcıdan nasıl elde edilir? 4 bitlik bir ötelemeli saklayıcıya 1011 bilgisi nasıl yüklenir?

> **Çözüm (derste verildi):** Flip-floplar seri bağlanır, her flip-flopun çıkışı bir sonrakinin girişine gider. Bitler her saat çevriminde birer birer verilir ve önceki bitler birer hücre kayar; 1011 bilgisi 4 saat çevriminde saklayıcıya yerleşir (bölüm 2.4).

### Soru 8: Oku/Yaz ucundaki üst çizgi (derste sözlü, 01:13:55)

Bellekte "Oku/$\overline{\text{Yaz}}$" ucunda "Yaz"ın üstündeki çizgi ne anlama gelir?

> **Çözüm (derste verildi):** Tek bitlik uç yalnız iki durumu anlatabilir. Üst çizgi yazmanın 0'da etkin olduğunu gösterir: okuma için 1, yazma için 0 verilir.

### Soru 9: Negatif sayının gösterimi (derste sözlü, 01:15:39)

Hoca, sınavda sorulan bir soruyu tekrar çözdü: $-77$ sayısını ikili olarak yazın; onaltılı ve sekizli karşılıklarını bulun.

> **Çözüm (derste verildi):** Önce $77$ ikili yazılır: $77 = 01001101_2$ (8 bit). Birlerin tümleyeni $10110010$'dır; 1 eklenince ikiye tümleyen $10110011_2$ bulunur. Bu, $-77$'nin 8 bitlik karşılığıdır. Dörtlü gruplanınca $1011\ 0011 = \text{B3}_{16}$, sağdan üçlü gruplanınca $10\ 110\ 011 = 263_8$ olur. Sonuçlar python ile kontrol edildi ($256-77=179=\text{B3}_{16}=263_8$). <!-- BELİRSİZ: Altyazıda 77'nin ikili yazılışı ve sekizli sonuç Whisper tarafından bozulmuş ("0,1,0,1,1,0,1", "3, 6, 2, 268'lik"); hoca 10110011 ve B3 değerlerini açıkça söylüyor, yukarıdaki değerler hesapla doğrulandı. Bu an için kare yok. -->

> **Hocanın vurgusu:** İndirgeme sorularında $\phi$'lerin (eksik terimlerin) haritada doğru yerlere konması ve istenildiği gibi 0 ya da 1 alınabileceğinin anlaşılması gerekir. $\phi$'lerin hepsini 0 ya da hepsini 1 almak konunun özünü kaçırmaktır. Belirli giriş sayılı kapılarla gerçekleme istendiğinde de kapı giriş sayısına uyulmalıdır. <!-- BELİRSİZ: Hocanın andığı sınav sorusundaki kapı türü altyazıda bozuk ("iki girişli TV yağ"); büyük olasılıkla iki girişli VEDEĞİL ya da VEYADEĞİL kapısıdır. -->

## Dersin Toparlaması

Ders, bir sentez probleminin JK flip-floplarla baştan sona çözülmesiyle başladı: sözel tanımdan durum diyagramı, durum tablosu, JK uyarma tablosuyla flip-flop girişleri, $\phi$'lerin bilinçli kullanıldığı Karnaugh haritaları ve son olarak devre. Havuz platformu örneğinde dört durum iki flip-flopla kodlandı ve $J_1=K_1=Q_0P$, $J_0=K_0=P$, $F=Q_1Q_0P$ sonucuna ulaşıldı.

İkinci bölümde flip-flopların bir araya gelmesiyle oluşan büyük yapılara genel bir bakış yapıldı. Saklayıcılar (paralel ve ötelemeli; PIPO, SIPO, SISO, PISO, evrensel), sayıcılar (ikili, ondalık, Gray kod, halka, modulo-N, ripple; paralel yüklemeyle özel aralıkta sayma) ve bellekler (RAM, ROM, PROM, EPROM, EEPROM, CAM; $2^k\times n$ yapısı, statik/dinamik RAM, kod çözücü ve denetim birimi) anlatıldı. Hoca, dönemin son dersi olan bu konuların bilgisayar donanımı ve mikroişlemciler derslerinde ayrıntılı işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
