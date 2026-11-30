# Ders 2 Genişletilmiş Notu: Dekoder, DEMUX, Enkoder, Toplayıcılar, Karşılaştırıcı, Tri-State Buffer ve Flip-Flop'lar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dekoderin çalışması ve minterm gösterimi
- 2. Aktif 0 çıkışlı 3x8 dekoder
- 3. Dekoder ağacı: 2x4 dekoderlerden 4x16 dekoder
- 4. Dekoderle tam toplayıcı gerçekleme
- 5. Demultiplexer (DEMUX)
- 6. Enkoder
- 7. Öncelik enkoderi
- 8. Yarım toplayıcı ve tam toplayıcı
- 9. Yarım toplayıcılarla tam toplayıcı
- 10. Çok bitli bloklar: bus, çok bitli MUX, ripple-carry toplayıcı
- 11. Toplayıcı/çıkarıcı birimi
- 12. Eşitlik karşılaştırıcısı
- 13. Üç durumlu tampon (tri-state buffer)
- 14. Ardışıl devreler, latch ve flip-flop
- 15. Flip-flop çeşitleri ve başlangıç değeri
- 16. Senkron ve asenkron clear
- Örnek Sorular

Bu ders lojik devreler dersinin tekrarına devam eder. Hoca bu tekrarın aynı zamanda bilgisayar donanımında sık kullanılacak blokların hazırlığı olduğunu söyler: dekoder ve enkoderler ileride RAM/ROM adres çözümlemede, toplayıcılar ve karşılaştırıcılar dersin sonunda kurulacak tek çevrimli bilgisayarın (single cycle computer) ALU'sunda kullanılacaktır. Anlatım İngilizce slaytlar ve beyaz tahta üzerinde el çizimiyle yürür.

## 1. Dekoderin çalışması ve minterm gösterimi

Bir çipin ya da tasarlanan bir lojik bloğun çalışmasını sağlayan bir giriş vardır: enable. Bazı kaynaklarda buna chip select (CS) denir. Enable 0 ise $w_1$, $w_0$ ne olursa olsun bütün çıkışlar 0 olur. Enable 1 iken dekoder girişteki ikili sayının ondalık karşılığı olan çıkışı 1 yapar: $w_1 w_0 = 00$ ise $y_0$, $11$ ise $y_3$ aktif olur.

2x4 dekoderin 4 çıkışı olduğu için 4 fonksiyon yazılır. Her çıkışın tabloda yalnız bir satırda 1 olduğu için en kolay yol doğrudan mintermi yazmaktır (ekrandan, 00:10:00):

$$y_0 = \bar w_1 \bar w_0,\quad y_1 = \bar w_1 w_0,\quad y_2 = w_1 \bar w_0,\quad y_3 = w_1 w_0$$

Enable da işin içine katılınca her ifade $En$ ile çarpılır: $y_0 = En\,\bar w_1 \bar w_0$ gibi. Bu fonksiyonlar kapılarla çizilince iki NOT ve dört tane AND kapısından oluşan devre ortaya çıkar.

### 1.1 Soyutlama ve hiyerarşik tasarım

Çıkan devre bir kutu içine alınır ve grafik sembolüyle gösterilir. Artık bu kutuya "2x4 dekoder" denir; içinde hangi kapıların olduğu, ne kadar akım aktığı ile uğraşılmaz. Buna soyutlama (abstraction) denir. Soyut bloklar kullanılarak daha büyük blokların kurulmasına da hiyerarşik tasarım denir; örneğin 2x4 dekoderlerle 4x16 dekoder kurmak (bölüm 3).

## 2. Aktif 0 çıkışlı 3x8 dekoder

Soru: aktif 0 çıkışlı 3x8 dekoder tasarlayınız (ekrandan, 00:15:00). Girişler $C, B, A$ ($C$ en anlamlı), çıkışlar $Y_0 \dots Y_7$'dir. Aktif 0 çıkışlı olduğu çıkış uçlarındaki küçük daireyle ya da adın üstüne çizilen çizgiyle gösterilir.

Doğruluk tablosu normal dekoderin tersidir: seçilen çıkış 0, diğerleri 1 olur. $CBA = 000$ ise $Y_0 = 0$, diğerleri 1; $001$ ise $Y_1 = 0$, diğerleri 1; $111$ ise yalnız $Y_7 = 0$. Tablo bir matris gibi düşünülürse köşegen 0'lardan oluşur.

**Soru:** $Y_0$'ı $A, B, C$ cinsinden yazmak için minterm kullanmak faydalı olur mu? **Cevap:** Olmaz; her çıkışta yedi tane 1 olduğu için çok uzun bir ifade çıkar. Bu yüzden aktif 0 çıkışlı yapılarda makstermler kullanılır. Her çıkışta yalnız bir 0 olduğu için çarpım oluşmaz, tek bir toplam terimi kalır:

$$Y_0 = A + B + C,\quad Y_1 = \bar A + B + C,\quad \dots,\quad Y_7 = \bar A + \bar B + \bar C$$

> **Ders sonrası not:** Hoca $Y_7$'yi söylerken son terimi "C" diye okudu; hepsi 1 olan satırın makstermi $\bar A + \bar B + \bar C$'dir.

## 3. Dekoder ağacı: 2x4 dekoderlerden 4x16 dekoder

Soru: 2x4 dekoderler kullanarak 4x16 dekoder tasarlayınız; tasarlanan dekoderi işleterek fonksiyonel doğruluğunu test ediniz (ekrandan, 00:20:00). Hoca bu tür bir sorunun "bu devre doğru çalışıyor mu, hata nerede" biçiminde de gelebileceğini söyler.

Slayttaki yapıda beş tane 2x4 dekoder vardır. Birinci katmandaki dekoderin girişlerine $w_3, w_2$ bağlıdır ve onun dört çıkışı ikinci katmandaki dört dekoderin enable uçlarına gider. İkinci katmandaki dört dekoderin girişleri ortak olarak $w_1, w_0$'a bağlıdır ve çıkışları sırasıyla $y_0..y_3$, $y_4..y_7$, $y_8..y_{11}$, $y_{12}..y_{15}$'tir.

Test 1: $w_3 w_2 w_1 w_0 = 0011$. Sayının ondalık karşılığı 3 olduğu için $y_3$'ün aktif olması beklenir. Birinci katmandaki dekoderin enable'ı verilmiş ve girişleri $00$'dır, bu yüzden yalnız $y_0$ çıkışı 1 olur. Bu çıkış ilk alt dekoderin enable'ına gider; diğer üç alt dekoderin enable'ına 0 gittiği için onlar pasifleşir. İlk alt dekoderin girişi $w_1 w_0 = 11$ olduğu için onun 3 numaralı çıkışı, yani $y_3$ seçilir.

Test 2: önce $0000$ verilir; üst dekoder ilk alt dekoderi, o da $y_0$'ı seçer. Sonra en anlamlı bit 1 yapılarak $1000$ verilir. Üst dekoderin girişi $10$ olur, ondalık karşılığı 2'dir; üçüncü alt dekoder açılır. Onun girişi $00$ olduğu için ilk çıkışı, yani $y_8$ seçilir. En anlamlı bitteki tek bir değişim seçimi 0'dan 8'e götürür.

## 4. Dekoderle tam toplayıcı gerçekleme

Soru: tam toplayıcıyı (FA) 3x8 dekoder ile gerçekleştiriniz (ekrandan, 00:25:00).

Tam toplayıcının girişleri $A$, $B$ ve elde girişi $C_{in}$, çıkışları toplam $S$ ve elde $C_{out}$'tur. Doğruluk tablosu derste öğrencilerle birlikte dolduruldu; iki tane 1 ya da üç tane 1 geldiğinde elde oluşur (ekrandan, 00:35:00):

| Satır | $A$ | $B$ | $C_{in}$ | $C_{out}$ | $S$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 |
| 1 | 0 | 0 | 1 | 0 | 1 |
| 2 | 0 | 1 | 0 | 0 | 1 |
| 3 | 0 | 1 | 1 | 1 | 0 |
| 4 | 1 | 0 | 0 | 0 | 1 |
| 5 | 1 | 0 | 1 | 1 | 0 |
| 6 | 1 | 1 | 0 | 1 | 0 |
| 7 | 1 | 1 | 1 | 1 | 1 |

**Soru:** $S$ sütunu nasıl dolduruldu? **Cevap:** $S$ toplamın kendisidir, elde değildir. 0 ile 0 toplanır ve elde 0 ise $S = 0$; 0 ile 0 toplanır ama elde 1 ise $S = 1$; 1 ile 0 toplanır, elde yoksa $S = 1$ ve elde oluşmaz.

Sonuçta iki fonksiyon elde edilecektir: $S = f_1(A, B, C_{in})$ ve $C_{out} = f_2(A, B, C_{in})$. 3x8 dekoder hazır bir blok olarak kullanılır. Doğruluk tablosundaki değişkenler dekoderin girişlerine en anlamlıdan başlayarak yukarıdan aşağı bağlanır: $A$ en anlamlı girişe, sonra $B$, sonra $C_{in}$. Tablo ters sırayla kurulduysa bağlantı da ters sırayla yapılır.

Aktif 1 çıkışlı dekoderin $Y_0$ çıkışı $\bar A \bar B \bar C_{in}$, $Y_1$ çıkışı $\bar A \bar B C_{in}$ verir; yani dekoder bütün mintermleri hazır sağlar. Bir fonksiyon mintermlerin toplamı olduğu için tek yapılacak şey ilgili çıkışları bir OR kapısına bağlamaktır:

$$C_{out} = \sum m(3,5,6,7) = \bar A B C_{in} + A \bar B C_{in} + A B \bar C_{in} + A B C_{in}$$

$$S = \sum m(1,2,4,7)$$

$Y_3, Y_5, Y_6, Y_7$'den çekilen kablolar bir OR kapısına girer ve $C_{out}$ elde edilir; $Y_1, Y_2, Y_4, Y_7$'den çekilen kablolar başka bir OR kapısına girer ve $S$ elde edilir (ekrandan, 00:35:00).

**Soru:** Normalde bunu Karnaugh haritasıyla yapmaz mıyız? Daha sadeleşebilir gibi duruyor. **Cevap:** Evet, daha iyi bir biçimde sadeleştirilebilir. Burada hazır dekoder kullanıldığı ve mintermler zaten elde olduğu için tasarım daha kolaydır.

### 4.1 Aktif 0 çıkışlı dekoderle

Aynı tasarım aktif 0 çıkışlı bir dekoderle istenseydi bölüm 2'deki mantık kullanılır: her çıkış ilgili makstermi verir. Fonksiyon makstermlerin çarpımı olarak yazılırsa fonksiyonun 0 olduğu satırlar seçilir ve çarpım olduğu için AND kapısı kullanılır:

- $C_{out}$'un 0 olduğu satırlar 0, 1, 2 ve 4'tür. $\bar Y_0, \bar Y_1, \bar Y_2, \bar Y_4$ bir AND kapısına girer.
- $S$'nin 0 olduğu satırlar 0, 3, 5 ve 6'dır. $\bar Y_0, \bar Y_3, \bar Y_5, \bar Y_6$ başka bir AND kapısına girer.

**Soru:** Geçen dönem bu konuyu görürken genelde yalnız dekoder kullanmamız isteniyordu. Bu soruların farkı ne? **Cevap:** Burada lojiğin derinliğinde değil, dekoderin hangi amaçla kullanılabileceğini ve çıkışlarının minterm ve maksterm cinsinden ifade edilebileceğini göstermek için örnek çözülüyor. Soru bir tane 3x8 dekoderle yapılmasını istediği için tasarımın dışına çıkılmaz. Hoca bu soruların Mano'nun kitabında olduğunu söyler. Aynı mantık, çıkışların OR ya da AND ile birleştirilmesi, bir sonraki derste programlanabilir lojik yapılarda (PLD, FPGA) görülecektir.

## 5. Demultiplexer (DEMUX)

DEMUX ya da demultiplexer, MUX'un tam tersi işleve sahip bir yapıdır (ekrandan, 00:40:00):

- 1 veri girişi, $n$ çıkış ve $\log_2 n$ seçim ucu vardır.
- Girişi seçim uçlarının gösterdiği çıkışa koyar, diğer çıkışlar 0 olur.
- 1'e $n$ (1-to-$n$) demultiplexer diye anılır.
- Dekoderle yakından ilgilidir: dekoderin enable ucu veri girişi, giriş uçları seçim uçları olarak kullanılırsa dekoder DEMUX olur.

MUX'u hatırlamak için: 4 girişli, 2 seçim uçlu MUX'a girişlerde $A, B, C, D$ varken $00$ verilirse çıkışa $A$ yansır. 1x4 DEMUX'ta ise girişten gelen $A$, $00$ verilince 0 numaralı çıkışa aktarılır, diğer çıkışlar 0 olur. Hoca bunu şöyle canlandırır: hattan sürekli değişen (örneğin $0, 1, 1, 0$ diye seri akan) bir bilgi gelir ve bu bilgi seçim ucuna göre istenen kanala yönlendirilir. Bir ALU'da toplayıcı, çıkarıcı, çarpıcı ve kaydırıcı gibi bloklar varsa veri seçime göre bunlardan birine gönderilebilir.

1x4 DEMUX'un fonksiyonları her çıkışın, seçim uçlarının ilgili mintermi ile veri girişinin çarpımıdır (ekrandan, 00:45:00):

$$Q_0 = \bar S_1 \bar S_0 A,\quad Q_1 = \bar S_1 S_0 A,\quad Q_2 = S_1 \bar S_0 A,\quad Q_3 = S_1 S_0 A$$

Bir öğrenci $Q_0$'ı "$\bar S_0 \bar S_1 I$" diye söyledi; hoca girişe $I$ dense de taşınan bilgi $A$ olduğu için çarpımın $A$ ile yazıldığını belirtti. Yapı dekodere çok benzer, tek fark çarpımda veri girişinin de bulunmasıdır. Devrede her çıkış için üç girişli bir AND kapısı kullanılır; seçim uçlarının tersleri de iki NOT kapısıyla elde edilir.

## 6. Enkoder

Enkoder, dekoderin tam tersidir; aralarındaki ilişki MUX ile DEMUX arasındaki ilişki gibidir. $2^n \times n$ enkoder diye anılır: $2^n$ giriş, $n$ çıkış. Dekoderde $n$ giriş, $2^n$ çıkış vardı ve çıkışlardan yalnız biri 1 oluyordu. Enkoder de girişlerinden yalnız birinin 1 olduğunu varsayar ve 1 olan girişin numarasını ikili sayı olarak verir: $w_1 = 1$ ise çıkış $01$, $w_2 = 1$ ise $10$. Hoca enkoder ve dekoderlerin ileride RAM ve ROM'da adrese ulaşma ve adres çözme ile ilgili kısımlarda sık kullanılacağını söyler.

4x2 enkoderin doğruluk tablosu (ekrandan, 00:50:00):

| $w_3$ | $w_2$ | $w_1$ | $w_0$ | $y_1$ | $y_0$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 1 | 0 | 0 |
| 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 1 | 0 | 0 | 1 | 0 |
| 1 | 0 | 0 | 0 | 1 | 1 |

$y_0$ minterm cinsinden yazılırsa $y_0 = \bar w_3 \bar w_2 w_1 \bar w_0 + w_3 \bar w_2 \bar w_1 \bar w_0$ gibi karmaşık bir ifade çıkar (ekrandan, 00:55:00). Slayttaki devre ise çok daha basittir; bir hile olmalıdır.

Bir öğrenci $w_0$'a göre çıkışın hiç değişmediğini, onun doğrudan atılabileceğini ve Karnaugh haritasıyla sadeleştirilebileceğini söyledi. Hoca ikinci yolu izledi: 4 girişle $2^4 = 16$ satır olması gerekirken tabloda yalnız 4 satır verilmiştir. Kalan 12 satır don't care'dir ve istenildiği gibi kullanılabilir.

Satırları $w_3 w_2$, sütunları $w_1 w_0$ olan bir Karnaugh haritası kurulur ($y_0$ için) (ekrandan, 01:00:00):

| $w_3 w_2$ \ $w_1 w_0$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | X | 0 | X | 1 |
| 01 | 0 | X | X | X |
| 11 | X | X | X | X |
| 10 | 1 | X | X | X |

Sekizli iki grup alınır: $w_1 = 1$ olan iki sütun (mor grup) ve $w_3 = 1$ olan iki satır (kırmızı grup). Sekizli grupta 4 değişkenden 3'ü atılır. Mor grupta $w_1$ hep 1'dir, kırmızı grupta $w_3$ hep 1'dir. Sonuç:

$$y_0 = w_1 + w_3$$

Aynı yol $y_1$ için izlenince $y_1 = w_2 + w_3$ bulunur. Slayttaki devrede de $w_1$ ile $w_3$ bir OR kapısından $y_0$'ı, $w_2$ ile $w_3$ bir OR kapısından $y_1$'i verir. Bir öğrencinin fark ettiği gibi iki çıkışta da $w_0$ kullanılmaz; bu uç boşta kalır. Bu, sadeleştirmenin sonucudur; mintermlerle yazılsaydı $w_0$ kullanılacaktı.

**Soru:** Gruplarken köşegenden alamıyorduk diye hatırlıyorum; sağ üstteki ve sol üstteki 1'leri gruplayınca ortak bir şey yazamıyoruz gibi. **Cevap:** Hoca o an bununla ilgili bir mantık kuramadığını, öğrencinin doğruluk tablosuyla karşılaştırıp bakabileceğini söyleyip kendi yoluyla devam etti.

> **Ek bilgi (derste anlatılmadı):** Karnaugh haritasında gruplar yalnız yatay ya da dikey komşu kutulardan (kenarlardan sarmalanarak) oluşur; çapraz komşu kutular aynı gruba alınamaz. Haritanın sol ve sağ kenarı birbirine komşu sayılır, bu yüzden aynı satırdaki en sol ve en sağ kutular birlikte gruplanabilir.

## 7. Öncelik enkoderi

Öncelik enkoderi (priority encoder) çoğunlukla mikroişlemcilerde ya da diğer donanım birimlerinde birden fazla kesme oluştuğunda öncelikli olanı seçmek için kullanılır. Standart enkoderde girişlerden yalnız birinin 1 olması gerekiyordu. Öncelik enkoderinde böyle bir şart yoktur; istenen sayıda giriş 1 olabilir, ama en yüksek öncelikli olana bakılır.

4x2 öncelik enkoderinin doğruluk tablosu ("-" don't care) (ekrandan, 01:05:00):

| $w_3$ | $w_2$ | $w_1$ | $w_0$ | $y_1$ | $y_0$ | $z$ |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | - | - | 0 |
| 0 | 0 | 0 | 1 | 0 | 0 | 1 |
| 0 | 0 | 1 | - | 0 | 1 | 1 |
| 0 | 1 | - | - | 1 | 0 | 1 |
| 1 | - | - | - | 1 | 1 | 1 |

$z$ çıkışı, girişlerin düzgün verildiğini ve çıkışın anlamlı olduğunu gösterir. Hiçbir giriş 1 değilse hiçbiri seçilemez ve $z = 0$ olur. İkinci satır standart enkoder gibi çalışır. Öncelik kısmı son üç satırdadır: örneğin $w_2 = 1$ ise $w_1$ ve $w_0$ ne olursa olsun onlar ezilir ve sanki 0'mış gibi görülür; çıkış $10$ olur. Mikroişlemcide timer ve başka kesme kaynakları aynı anda kesme ürettiğinde en öncelikli olan bu yolla seçilir.

## 8. Yarım toplayıcı ve tam toplayıcı

Aranın ardından hoca şimdiye kadar yapılanları özetler: lojik devrelerde görülen bloklar kapılarla gerçekleştirildi ve soyut bloklardan daha büyük bloklar kuruldu (hiyerarşik tasarım). Bundan sonra aritmetik işlemlere yönelik bloklar tasarlanacaktır; bunlar dersin sonunda kurulacak tek çevrimli bilgisayardaki ALU'nun temellerini oluşturur.

### 8.1 Yarım toplayıcı

Yarım toplayıcı (half adder, HA) giriş olarak $A$ ve $B$ bitlerini alır, çıkış olarak toplam $S$ ve elde $C_{out}$ üretir. Sorunu elde girişinin olmamasıdır: 4 bitlik sayılar toplanırken bir bit dilimindeki elde bir sonrakine aktarılmak istenir. Birinin çıkışı diğerinin girişine girecekse tam toplayıcı gerekir.

Doğruluk tablosu: $0+0 = 0$, $0+1 = 1$, $1+0 = 1$, $1+1$ için $S = 0$, $C_{out} = 1$.

> **Ders sonrası not:** Hoca tabloyu yazarken önce $1+1$ için $S = 1$ dedi, hemen ardından düzeltip $S = 0$, elde 1 olması gerektiğini söyledi.

$C_{out}$ yalnız son satırda 1 olduğu için $C_{out} = AB$. $S$ ikinci ve üçüncü satırların mintermlerinin toplamıdır (ekrandan, 01:30:00):

$$S = \bar A B + A \bar B = A \oplus B$$

Yarım toplayıcı bir AND ve bir XOR kapısıyla kurulur ve "HA" adlı bir blokla gösterilir. Hoca blok çizerken uçların adlarının kutunun içine yazılması gerektiğini, böylece neyin nereye bağlanacağının görüleceğini hatırlatır.

### 8.2 Tam toplayıcı

Tam toplayıcının (full adder, FA) tek farkı girişte $C_{in}$'in de bulunmasıdır. Doğruluk tablosu bölüm 4'tekiyle aynıdır. $C_{out}$, 1 olan satırların mintermleriyle yazılır ve sadeleştirilir (ekrandan, 01:30:00):

$$C_{out} = \bar A B C_{in} + A \bar B C_{in} + A B \bar C_{in} + A B C_{in}$$

Bir öğrencinin önerisiyle son iki terimden $AB$ paranteze alınır: $AB(\bar C_{in} + C_{in}) = AB$. İlk iki terimden $C_{in}$ paranteze alınır: $C_{in}(\bar A B + A \bar B) = C_{in}(A \oplus B)$. Bir şeyin tersiyle kendisinin toplamı her zaman 1 olduğu için:

$$C_{out} = C_{in}(A \oplus B) + AB$$

$S$ için de 1 olan satırlar yazılır:

$$S = \bar A \bar B C_{in} + \bar A B \bar C_{in} + A \bar B \bar C_{in} + A B C_{in}$$

Öğrencilerle birlikte paranteze alma denendi: ikinci ve üçüncü terimlerden $\bar C_{in}(A \oplus B)$ çıkar, ama birinci ve dördüncü terimlerden $C_{in}(\bar A \bar B + AB)$ kalır ve kafadan ilerlerken karışıklık oldu. Hoca böyle durumlarda en iyisinin Karnaugh haritasına dönmek olduğunu söyledi. 8 kutulu haritaya $S$'nin 1'leri konunca 1'ler satranç tahtası gibi çapraz dizilir; bu dizilim XOR'u gösterir:

$$S = A \oplus B \oplus C_{in}$$

Slayttaki devre bu sonuçları doğrular: $A$ ile $B$ XOR'lanır, sonuç $C_{in}$ ile bir daha XOR'lanınca $S$ elde edilir; alt kolda $A \oplus B$ ile $C_{in}$ AND'lenir, $A$ ile $B$ AND'lenir ve ikisi OR'lanınca $C_{out}$ elde edilir. Artık "FA" denince bu iç yapı düşünülmez, blok kutu olarak kullanılır.

> **Ek bilgi (derste anlatılmadı):** $\bar A \bar B + AB$ ifadesi XNOR'dur, yani $\overline{A \oplus B}$. Buna göre $S = C_{in}\,\overline{(A \oplus B)} + \bar C_{in}(A \oplus B) = (A \oplus B) \oplus C_{in}$ olur; derste yarım kalan cebirsel sadeleştirme bu adımla tamamlanır.

**Soru:** Haritada sağdan başlayıp çapraz giden dizilim XOR ise soldan başlayıp çapraz giden dizilim için de XOR diyebilir miyiz? **Cevap:** Hoca "diyebilirsin" dedi, ama buna tekrar bakması gerekebileceğini ve yanlış söylediyse sonraki derste düzelteceğini ekledi.

> **Ders sonrası not:** Hoca soldan başlayan çapraz dizilim için de XOR denebileceğini söyledi; büyük olasılıkla doğrusu şudur: üç değişkenli haritada iki satranç tahtası dizilimi vardır. Biri tek sayıda 1 içeren satırları (XOR, $A \oplus B \oplus C$), diğeri çift sayıda 1 içeren satırları gösterir ve bu ikincisi XOR'un tersidir (XNOR, $\overline{A \oplus B \oplus C}$).

## 9. Yarım toplayıcılarla tam toplayıcı

Soru: yarım toplayıcılar ve gerekli lojik kapılar kullanarak tam toplayıcı gerçekleyiniz (ekrandan, 01:40:00).

Tek bir yarım toplayıcıyla yapılamaz. Tam toplayıcı üç biti birlikte toplar; kafamızda $0 + 0 + 1$ gibi üç bitin toplamını düşünürüz. Bu yüzden ilk yarım toplayıcının $S$ çıkışı ikinci bir yarım toplayıcıya girer ve $C_{in}$ de bu ikinci toplayıcının diğer girişine bağlanır. İkinci toplayıcının $S$ çıkışı tam toplayıcının gerçek $S$ çıkışıdır. İki toplayıcı da elde ile ilgili bilgi üretir; bunlar bir OR kapısıyla birleştirilince $C_{out}$ elde edilir.

Doğrulama (tahtadaki örnek): $A = 0$, $B = 1$, $C_{in} = 1$.

- İlk HA: $0 + 1$ → $S = 1$, $C = 0$.
- İkinci HA: $1 + 1$ → $S = 0$, $C = 1$.
- OR: $0 + 1$ → $C_{out} = 1$.
- Sonuç $S = 0$, $C_{out} = 1$; doğruluk tablosundaki 3 numaralı satırla aynıdır.

### 9.1 Yalnız yarım toplayıcılarla

Soru: lojik kapı kullanma yolu kapatılırsa, yalnız yarım toplayıcılarla tam toplayıcı nasıl kurulur? Bir öğrenci iki $C_{out}$'un bir yarım toplayıcıyla toplanmasını önerdi. Hoca da tek sorunlu kısmın çıkıştaki OR kapısı olduğunu, onun yerine üçüncü bir yarım toplayıcı konursa işin çözüleceğini söyledi. Bu üçüncü toplayıcının $C_{out}$ değil $S$ çıkışı kullanılmalıdır, çünkü toplam sonucunun oraya gelmesi gerekir.

> **Ek bilgi (derste anlatılmadı):** Bunun doğru çalışmasının sebebi, ilk iki yarım toplayıcının eldelerinin aynı anda 1 olamamasıdır. İki girişin ikisi birden 1 olmadıkça XOR ile OR aynı sonucu verir; bu yüzden üçüncü toplayıcının $S$ çıkışı ($C_1 \oplus C_2$), OR kapısının çıkışına ($C_1 + C_2$) eşittir. Sekiz giriş kombinasyonunun hepsi python ile denenip bu doğrulandı.

## 10. Çok bitli bloklar: bus, çok bitli MUX, ripple-carry toplayıcı

Şimdiye kadar hep tek bitlik girdiler konuşuldu. Oysa bilgisayarların ve mikrodenetleyicilerin içindeki işlem birimleri 32 ya da 64 bitlik ALU'lardır; bu yüzden blokların çok bitli sürümleri gerekir.

### 10.1 Bus gösterimi

Bir kablo normal çizildiğinde bir bit taşır. Kablonun üstüne çapraz bir çizgi çekilip yanına 8 yazılırsa bu hattın 8 bit taşıdığı anlaşılır. Buna bus (yol) yapısı denir; 8 biti alt alta çizmemek ve karışıklığı önlemek için kullanılır.

### 10.2 8 bitlik 4x1 MUX

8 bitlik girişleri olan bir 4x1 MUX'ta çıkış da 8 bitlik olmalıdır. İç yapısı, 1 bitlik 4x1 MUX'tan bit sayısı kadar, yani 8 tane kullanılarak kurulur. Bütün MUX'ların seçim uçları ($S_0$, $S_1$) birbirine bağlanır. İlk MUX'a $W_0, W_1, W_2, W_3$'ün 0 numaralı bitleri, ikinci MUX'a 1 numaralı bitleri girer ve böyle devam eder; her MUX bir bit dilimini (bit slice) işler. Örneğin $S_1 S_0 = 11$ verilirse bütün MUX'lar kendi 3 numaralı girişini seçer; böylece $W_3$'ün her biti çıkışa yansır ve çıkış kabloları bir araya getirilince 8 bitlik sonuç oluşur. Bu MUX'lar paralel çalışan işler gibidir ve burada soyutlamanın işe yaradığı görülür.

### 10.3 Ripple-carry toplayıcı

16 bitlik işaretsiz bir toplayıcının girişleri 16 bitlik $A$ ve $B$ ile 1 bitlik $C_{in}$, çıkışları 16 bitlik toplam ve 1 bitlik $C_{out}$'tur.

> **Hocanın vurgusu:** $C_{in}$ ve $C_{out}$ birer bittir. "Giriş 16 bitse elde de 16 bittir" düşüncesi yanlıştır.

Slayta göre 16 bitlik ripple-carry toplayıcı 16 tane 1 bitlik tam toplayıcıdan oluşur; her birinin $C_{out}$'u bir sonrakinin $C_{in}$'ine bağlanır (kaskat bağlantı). En baştaki $C_{in}$ 0'dır, en sondaki $C_{15}$ taşma (overflow) işaretidir. Slaytta "elde bir tam toplayıcıdan diğerine dalga gibi yayıldığı için ripple-carry denir; kritik yol 16 tam toplayıcıdır" yazar (ekrandan, 01:55:00).

Örnek (4 bit olarak düşünülerek): $A = 1110$, $B = 0001$, $C_{in} = 0$. İlk dilimde $A_0 = 0$, $B_0 = 1$ → $S = 1$, elde yok. İkinci dilimde $A_1 = 1$, $B_1 = 0$ → $S = 1$, elde yok. Böyle devam edilir. (ara adım eklendi) Kalan dilimler de $1 + 0$ olduğu için sonuç $1111$, elde 0'dır.

**Soru:** Bu tasarımda can sıkıcı bir nokta var; ne olabilir? Öğrenciler negatif sayıları, taşmayı, çıkarmayı önerdi. **Cevap:** Asıl sorun zamandır. Bütün bitler aynı anda verilir ve bütün tam toplayıcılar paralel çalışmaya başlar. Ama ilk bloğun çalışması sonrasında $C_0$ bir kapı gecikmesinden sonra değişebilir; $C_0$ değişince $C_1$ de bir kapı gecikmesi sonra değişebilir ve bu değişimler çıkışları da değiştirir. Sonuca bir anda ulaşılamaz; bütün elde zincirinin kararlı hale gelmesi beklenir. Zaman sorunu yoksa bu toplayıcı gayet iyi bir tasarımdır.

### 10.4 16 bitlik toplayıcılarla 32 bitlik toplayıcı

Soru: 16 bitlik tam toplayıcı kullanarak 32 bitlik tam toplayıcı tasarlayınız. Bir öğrencinin önerdiği gibi ilk toplayıcının $C_{out}$'u ikincinin $C_{in}$'ine verilir; yapı ripple-carry'ye benzer. 32 bitlik $X$ ve $Y$ önce ayrıştırılır: en düşük anlamlı 16 bit ilk toplayıcıya, en yüksek anlamlı 16 bit ikinci toplayıcıya gider. En baştaki $C_{in}$'e 0 verilebilir. İki toplayıcının 16 bitlik sonuçları (alt ve üst kısım) bir araya getirilince 32 bitlik toplam yolu oluşur; dışarıdan bakınca girişleri 32 bitlik $X$, $Y$ ve 1 bitlik $C_{in}$, çıkışları 32 bitlik $S$ ve 1 bitlik $C_{out}$ olan bir blok elde edilir.

## 11. Toplayıcı/çıkarıcı birimi

ALU'nun temellerine bir adım daha: $n$ bitlik bir toplayıcı istenildiğinde toplama, istenildiğinde çıkarma için nasıl kullanılır? (ekrandan, 02:00:00)

Fark almak, ikinci sayının negatifini eklemektir. İkiye tümleyen gösteriminde $-B = \bar B + 1$'dir (önceki derste söylendi): bire tümleyen alınır ve 1 eklenir.

Bire tümleyen için XOR kullanılır. XOR aynı girişlerde 0, farklı girişlerde 1 verir. **Soru:** XOR ile bir bitin tersi nasıl alınır? Bir öğrencinin cevabı: XOR'un bir girişine 1 verilirse diğer girişin tersi elde edilir. 0 girerse 1, 1 girerse 0 çıkar. Diğer girişe 0 verilirse giriş aynen geçer.

Bu yüzden devrede $y_{n-1} \dots y_0$ bitlerinin her biri, ortak bir Add/Sub kontrol hattıyla XOR'lanır. Aynı kontrol hattı toplayıcının $c_0$ elde girişine de bağlanır:

- Kontrol 0: $y$ bitleri aynen geçer, $c_0 = 0$ → $X + Y$.
- Kontrol 1: $y$ bitleri terslenir (bire tümleyen), $c_0 = 1$ ile 1 eklenir (ikiye tümleyen) → $X - Y$.

Böylece tek bir kontrol bitiyle aynı yapı hem toplayıcı hem çıkarıcı olur; iki ayrı devre için ayrı maliyet ödenmez.

## 12. Eşitlik karşılaştırıcısı

$n$ bitlik iki giriş $A$ ve $B$ için "eşit mi", "büyük mü" gibi sorgular yapılır; çıkış tek bittir. Hoca daha kolay anlaşıldığı için eşitliği ele alır.

**Soru:** İki sayının eşitliği nasıl kontrol edilir? **Cevap:** XOR ile. 4 bitlik karşılaştırıcıda her bit, diğer sayının aynı numaralı bitiyle XOR'lanır (ekrandan, 02:20:00). Bitler aynıysa XOR 0 verir. Sayılar eşitse bütün XOR çıkışları 0 olur; bu durumda 1 üretecek bir kapı gerekir. OR'un tablosu $00 \to 0$, diğerleri $\to 1$'dir; tersi alınınca yalnız $00$ durumunda 1 verir. Bu yüzden XOR çıkışları bir NOR kapısına bağlanır (ya da OR'un çıkışına NOT konur).

Örnek: $A = 1010$, $B = 1011$. Bit 0'da bitler farklıdır, XOR çıkışı 1 olur; diğer bitler aynı olduğu için 0 verir. NOR'a bir tane 1 girdiği için çıkış 0'dır: sayılar eşit değildir.

Büyüktür karşılaştırması derste çözülmedi; hoca bunun evde denenmesini, en yüksek anlamlı bitlerden başlayarak bir önceliklendirme yapılabileceğini söyledi (bkz. Örnek Sorular).

## 13. Üç durumlu tampon (tri-state buffer)

Tri-state buffer (üç durumlu tampon) çiplerin içindeki enable'a benzer (ekrandan, 02:25:00):

| $e$ | $x$ | $f$ |
|---|---|---|
| 0 | 0 | Z |
| 0 | 1 | Z |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Enable verildiğinde giriş neyse çıkışa aynısı yansır. Enable verilmezse giriş ne olursa olsun çıkış Z olur. Hi-Z yüksek empedans demektir. Empedans dirence benzer düşünülebilir: bir hattın direnci çok yüksek ya da sonsuzsa o hattan akım akmaz, bu da açık devre demektir. Eşdeğer devrede $e = 0$ açık anahtar, $e = 1$ kapalı anahtardır.

**Soru:** Toplayıcı, çıkarıcı, çarpıcı gibi farklı blokların sonuçları tek bir çıkış kablosuna aktarılacaksa, iki bloğun çıkışı doğrudan birleştirilirse sorun olur mu? **Cevap:** Olur. Biri 0, diğeri 1 verirse birinden diğerine akım akar. Aynı hatta iki çıkış olmamalıdır; kullanılan blok seçilmelidir. Her bloğun çıkışına bir tri-state buffer konur, kullanılacak olanın enable'ına 1, diğerlerine 0 verilir. Böylece diğer bloklar hattan yalıtılır ve çıkışlar gönül rahatlığıyla bağlanabilir. Tri-state buffer giriş ile çıkış arasında istendiğinde açılıp kapanan bir anahtar gibidir.

Tri-state buffer'ın türleri de vardır:

- Normal: $e = 1$ ise çıkış $x$.
- Çıkışı terslenmiş: $e = 1$ ise çıkış $\bar x$.
- Aktif 0 enable'lı: etkin etmek için $e = 0$ verilir; $e = 1$ ise açık devre olur.
- Aktif 0 enable'lı ve çıkışı terslenmiş: $e = 0$ iken çıkış $\bar x$.

## 14. Ardışıl devreler, latch ve flip-flop

Şimdiye kadarki bloklar kombinasyonel devrelerdi: girişler doğrudan çıkışa yansıyordu. Ardışıl (sequential) lojik bloklarında bunlara ek olarak hafıza elemanları da bulunur ("memory property"). Ardışıl devre hem kombinasyonel bir devreden hem de bir geri beslemeden oluşur. Örneğin seri toplayıcıda bir önceki bitin eldesini hafızada tutmak gerekir; bir sayıcıda da elde biti flip-flopta tutulabilir.

Tipik senkron ardışıl devrenin ana bileşenleri (ekrandan, 02:30:00): girişleri ve çıkışları olan bir kombinasyonel lojik bloğu ve durum tutan elemanlar (flip-floplar). Flip-flopların çıkışı şimdiki durum $S(t)$ olarak kombinasyonel lojiğe geri döner; kombinasyonel lojik de sonraki durumu $S(t+1)$ üretip flip-floplara verir. Flip-floplar ve latch'ler mutlaka bir clock ile çalışır. Slayttaki tanıma göre senkron, devreleri adım adım birlikte tutmak için bir saat kullanmak demektir.

**Soru:** Latch ile flip-flop arasındaki fark neydi? **Cevap (bir öğrenciyle birlikte):** Tetiklenme şekilleri. Latch seviye tetiklemelidir: clock yüksek kaldığı sürece çalışır ve girişteki değişimleri çıkışa yansıtır. Flip-flop kenar tetiklemelidir: yükselen ya da düşen kenarda çalışır. Hoca latch'lerin flip-floplara göre daha ucuz olduğunu, flip-flopların ise tasarım aşamasında daha kolay kullanıldığını söyler.

D latch ile D flip-flop zaman diyagramıyla karşılaştırıldı. Latch'te giriş clock 1 olmadan önce değişmeye başlasa da clock 1 olduğu aralıktaki bütün değişimler çıkışa yansır; clock 0'a inince giriş değişse de çıkış etkilenmez. Flip-flopun sembolünde clock ucunda bir çentik (üçgen) bulunur. Flip-flop genellikle yükselen kenarda (bazen düşen kenarda) girişi yakalar ve kısa bir süre sonra çıkışa yansıtır; bir değişimi daha görmek için yeniden bir yükselen kenar gerekir.

## 15. Flip-flop çeşitleri ve başlangıç değeri

Tahtadaki üç flip-flop ve fonksiyon tabloları ($q$: eski durum, $Q$: yeni durum) (ekrandan, 02:40:00):

**D flip-flop:** Bir clock ucu, $Q$ çıkışı ve bazılarında $\bar Q$ çıkışı vardır.

| CLK | $Q$ |
|---|---|
| yükselen kenar | $D$ |
| diğer | $q$ (eski durum) |

Bir hafıza elemanı olduğu için kenar gelmedikçe önceki değerini korur.

**T flip-flop:**

| CLK | $T$ | $Q$ |
|---|---|---|
| yükselen kenar | 0 | $q$ |
| yükselen kenar | 1 | $\bar q$ |
| diğer | X | $q$ |

**Soru:** $q$ önceki durum mu demek? **Cevap:** Evet, eski durumdur; büyük $Q$ ise şimdiki (yeni) değerdir. Öğrenci $\bar q$'nun ne olduğunu da sordu; hocanın cevabı altyazıdan net anlaşılmıyor.

> **Ders sonrası not:** Hoca $\bar Q$'nun "girişin değerini aldığını" söyledi; büyük olasılıkla doğrusu şudur: tablodaki $\bar q$ eski durumun tersidir. T = 1 iken flip-flop durumunu tersine çevirir (toggle). Sembolün $\bar Q$ çıkışı ise her an $Q$'nun tersidir.

**JK flip-flop:**

| CLK | $J$ | $K$ | $Q$ |
|---|---|---|---|
| yükselen kenar | 0 | 0 | $q$ (korur) |
| yükselen kenar | 0 | 1 | 0 |
| yükselen kenar | 1 | 0 | 1 |
| yükselen kenar | 1 | 1 | $\bar q$ (tersler) |
| diğer | X | X | $q$ |

Bunların dışında SR flip-flop gibi başka türler de vardır.

### 15.1 Preset ve clear ile başlangıç değeri

Flip-flop çalışmaya başladığında içindeki $q$ değerinin ne olduğu önemlidir; bu yüzden ilklendirme için set ve reset uçları vardır. Tahtadaki JK flip-flopta bu uçlar aktif 0'dır ($\bar S$, $\bar R$). Hoca başlangıç değerini atamak için üç adımlık bir sıra yazdı (ekrandan, 02:40:00):

- İlk durumu 0 yapmak için: $\bar S \bar R = 00$, sonra $10$, sonra $11$.
- İlk durumu 1 yapmak için: $\bar S \bar R = 00$, sonra $01$, sonra $11$.

Hoca bunu şöyle yorumladı: aktif 0 oldukları için ilk adımda set ve reset aktif hale getirilir, ikinci adımda reset (ya da set) uygulanır, üçüncü adımda ayarlama bitirilir. Anlatım sırasında tahtada bir yanlışlık yapıp düzeltti. Slaytta set yerine preset, reset yerine clear adları kullanılır; anlamları aynıdır.

<!-- BELİRSİZ: Başlangıç değeri atama sırasının anlatımı altyazıda karışık (02:38-02:40); tahtadaki değerler yukarıya aktarıldı. -->

> **Ders sonrası not:** Büyük olasılıkla standart kullanım şudur: aktif 0 preset/clear uçlarında sıfırlamak için yalnız $\bar R = 0$, $\bar S = 1$ verilir ($\bar S \bar R = 10$), sonra ikisi de 1'e çekilir (etkisiz). Birlemek için $\bar S \bar R = 01$, sonra $11$ verilir. $\bar S \bar R = 00$ (ikisi birden etkin) çoğu flip-flopta yasak ya da tanımsız durumdur; ilk adımda kullanılmaması gerekir.

## 16. Senkron ve asenkron clear

**Soru:** Senkron devre ya da senkron sayısal tasarım ne demektir? Öğrenciler "girişlerin anında yansıtıldığı tasarım" ve "hafızasız" dedi. **Cevap:** Bilgisayarın bir clock frekansı vardır. Bu clock bozulmadan bütün modüllere aynen dağıtılırsa senkron bir devre tasarlanmış olur. İşlem birimindeki herkes aynı saate göre çalışır; bir blok uzun, bir blok kısa çalışabilir, ama örneğin her biri bir saat çevriminde iş yapıyorsa bir çevrim sonra hepsi sonucu üretmiş olur. Asenkron tasarımda ise sistemin saati değil, başka bir saat kullanılıyor olabilir.

Slayttaki örnek: senkron clear'li D flip-flop (ekrandan, 02:45:00). Clear ve $D$ bir AND kapısından geçip flip-flopun $D$ girişine bağlanır; slayttaki iki madde şudur:

- Asenkron aktif 0 clear: $Q$ hemen 0'a iner.
- Senkron aktif 0 clear: $Q$ saatin yükselen kenarında 0'a iner.

Ders sonundaki bir soru üzerine hoca zaman diyagramını adım adım açıkladı. Başlangıçta flip-flopun içindeki değer $q = 1$, $D = 1$, $CLK = 0$, $Clear = 1$'dir. Flip-flop olduğu için giriş yalnız yükselen kenarlarda çıkışa aktarılır; yalnız $Q$ ile ilgileniliyorsa kenarlar arasındaki anlara bakmak anlamlı değildir. İlk yükselen kenarda $D = 1$, $Clear = 1$ olduğu için AND çıkışı 1'dir; $Q$ zaten 1 olduğu için 1 kalır. Sonraki yükselen kenarda $D$ hâlâ 1, ama $Clear = 0$ olmuştur; AND çıkışı 0 olur ve bu kenarla birlikte belirli bir kapı gecikmesi sonra $Q$ 0'a düşer. Asenkron clear'de ise $Q$, clear 0'a düştüğü anda saati beklemeden sıfırlanırdı.

> **Hocanın vurgusu:** Asenkron tasarımlardan olabildiğince kaçınılmalı, senkron tasarım yapılmalıdır; bütün bloklara aynı clock verilerek benzer çalışma sürelerinde çıkış üretmeleri sağlanmalıdır.

> **Ek bilgi (derste anlatılmadı):** Asenkron clear/preset genellikle flip-flopun iç yapısına doğrudan etki eden ayrı uçlarla yapılır ve saatten bağımsızdır. Senkron clear ise slayttaki gibi $D$ girişinin önüne konan bir kapıyla yapılır, bu yüzden etkisi ancak bir sonraki saat kenarında görülür.

Hoca son olarak T flip-flop ile seri toplayıcı tasarımı sorusunun bir sonraki derse kaldığını söyledi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Aktif 0 çıkışlı 3x8 dekoder tasarlayınız; $Y_0$'ı $A, B, C$ cinsinden yazınız.

> **Çözüm (derste verildi):** Seçilen çıkış 0, diğerleri 1'dir. Her çıkışta tek bir 0 olduğu için maksterm kullanılır: $Y_0 = A + B + C$, $Y_1 = \bar A + B + C$, ..., $Y_7 = \bar A + \bar B + \bar C$.

**Soru 2** (ekrandan, 00:20:00): 2x4 dekoderler kullanarak 4x16 dekoder tasarlayınız. Tasarlanan dekoderi işleterek fonksiyonel doğruluğunu test ediniz.

> **Çözüm (derste verildi):** Beş tane 2x4 dekoder: üst dekoder $w_3 w_2$ ile dört alt dekoderden birinin enable'ını açar, alt dekoderler ortak $w_1 w_0$ ile çıkış seçer. $0011$ → üst dekoder 0, alt dekoder 3 → $y_3$. $1000$ → üst dekoder 2, alt dekoder 0 → $y_8$.

**Soru 3** (ekrandan, 00:25:00): FA'yı 3x8 dekoder ile gerçekleştiriniz. (Derste sözlü ek soru, 00:34:25: aynı tasarım aktif 0 çıkışlı dekoderle nasıl olur?)

> **Çözüm (derste verildi):** Aktif 1 çıkışlı dekoderle $C_{out} = Y_3 + Y_5 + Y_6 + Y_7$, $S = Y_1 + Y_2 + Y_4 + Y_7$ (iki OR kapısı). Aktif 0 çıkışlı dekoderle $C_{out}$ = AND($\bar Y_0, \bar Y_1, \bar Y_2, \bar Y_4$), $S$ = AND($\bar Y_0, \bar Y_3, \bar Y_5, \bar Y_6$).

**Soru 4** (ekrandan, 00:50:00): 4x2 enkoderin doğruluk tablosundan $y_0$ ve $y_1$ fonksiyonlarını en sade biçimde bulunuz.

> **Çözüm (derste verildi):** Tanımsız 12 satır don't care alınıp Karnaugh haritasıyla $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$ bulunur; $w_0$ kullanılmaz.

**Soru 5** (ekrandan, 01:40:00): HA'lar kullanarak ve gerekli lojik kapıları kullanarak FA gerçekleyiniz. (Derste sözlü ek soru, 01:40:09: yalnız HA'lar kullanılırsa?)

> **Çözüm (derste verildi):** İki HA ve bir OR: $S = (A \oplus B) \oplus C_{in}$, $C_{out} = AB + (A \oplus B)C_{in}$. Yalnız HA ile OR kapısının yerine üçüncü bir HA konur ve onun $S$ çıkışı $C_{out}$ olarak alınır.

**Soru 6** (derste sözlü, 01:56:30): 16 bitlik tam toplayıcı kullanarak 32 bitlik tam toplayıcı tasarlayınız.

> **Çözüm (derste verildi):** İki 16 bitlik toplayıcı; alt 16 bit ilkine, üst 16 bit ikincisine; ilkinin $C_{out}$'u ikincinin $C_{in}$'ine; en baştaki $C_{in}$ 0.

**Soru 7** (ekrandan, 02:00:00): $n$ bitlik bir toplayıcıyı istenildiğinde toplama, istenildiğinde çıkarma yapacak biçimde kullanınız ($A - B = ?$).

> **Çözüm (derste verildi):** $A - B = A + \bar B + 1$. $B$'nin bitleri Add/Sub kontrolüyle XOR'lanır, aynı kontrol $c_0$'a verilir. Kontrol 0 → toplama, 1 → çıkarma.

**Soru 8** (ekrandan, 02:20:00): 4 bitlik eşitlik karşılaştırıcısında $A = 1010$, $B = 1011$ için çıkış nedir?

> **Çözüm (derste verildi):** Bit bit XOR: yalnız bit 0'da 1 çıkar. NOR'a bir tane 1 girdiği için çıkış 0'dır; $A \ne B$.

**Soru 9** (derste sözlü, 02:21:51): 4 bitlik "A büyüktür B" karşılaştırıcısı nasıl kurulur? (Hoca evde denenmesini istedi.)

> **Çözüm (derste verilmedi):** En anlamlı bitten başlanır. Bit eşitliği $e_i = \overline{A_i \oplus B_i}$ olsun. $A > B$ ancak ilk farklı bitte $A_i = 1$, $B_i = 0$ ise doğrudur: $G = A_3 \bar B_3 + e_3 A_2 \bar B_2 + e_3 e_2 A_1 \bar B_1 + e_3 e_2 e_1 A_0 \bar B_0$. Örneğin $A = 1011$, $B = 1001$ için $e_3 = e_2 = 1$ ve $A_1 \bar B_1 = 1$ olduğundan $G = 1$ olur.

## Dersin Toparlaması

Bu derste lojik devrelerin kombinasyonel yapı taşları tamamlandı. Dekoderin çıkışlarının minterm (aktif 1) ya da maksterm (aktif 0) verdiği ve bu sayede bir dekoder ile OR ya da AND kapısıyla tam toplayıcı gibi her fonksiyonun kurulabileceği gösterildi. Dekoderlerden dekoder ağacı kuruldu, DEMUX ve enkoderin fonksiyonları çıkarıldı, öncelik enkoderinin kesme önceliği belirlemedeki rolü anlatıldı. Ardından ALU'nun temeli olan aritmetik bloklara geçildi: yarım ve tam toplayıcı, yarım toplayıcılardan tam toplayıcı, ripple-carry toplayıcı ve gecikme sorunu, 32 bitlik toplayıcı, tek kontrol bitiyle çalışan toplayıcı/çıkarıcı ve XOR-NOR eşitlik karşılaştırıcısı. Aynı hatta birden fazla çıkışı bağlamak için tri-state buffer tanıtıldı.

Dersin son kısmında ardışıl devrelere geçildi: latch ile flip-flop farkı, D, T ve JK flip-flopların tabloları, preset/clear ile başlangıç değeri ve senkron/asenkron clear. Bütün bu bloklar soyutlama ve hiyerarşik tasarımla daha büyük yapılarda kullanılacak; T flip-flop ile seri toplayıcı tasarımı bir sonraki derse kaldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
