# Ders 10 Genişletilmiş Notu: 8254 Sayıcı Modları, Counter Latch ve Read-Back Komutu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. 8254 sayıcı entegresinin tekrarı
- 2. Kontrol kelimesi biçimi
- 3. Mod 0 ve Mod 1 tekrarı
- 4. Mod 2: darbe üreteci ve örneği
- 5. Mod 3: kare dalga üreteci ve örneği
- 6. Mod 4 ve Mod 5
- 7. Sayıcı değerini okumak: Counter Latch ve Read-Back komutları
- 8. Proteus uygulaması: iki sayıcıyı ardışık bağlayarak düşük frekans elde etmek
- Örnek Sorular

## 1. 8254 sayıcı entegresinin tekrarı

Önceki derste sayıcılara giriş yapılmış ve altı moddan (Mod 0–Mod 5) üçü incelenmişti. Bu derste kalan modlar (Mod 3, 4, 5) işlenir, Mod 2 ile ilgili örnek tamamlanır ve sayıcının okunmasıyla ilgili komutlar anlatılır.

8254, programlanabilen bir sayıcı devresidir. Geriye doğru sayar ve sayım bitince seçilen moda göre farklı bir davranış gösterir. Şimdiye kadar 8086'ya bağlanan bütün entegrelerde olduğu gibi bu entegrenin de bir adres uzayına yerleştirilmesi gerekir; böylece içine program (kontrol bilgisi ve sayım değerleri) yazılabilir ve gerekirse içinden veri okunabilir.

İç yapısında, öteki giriş-çıkış entegrelerinde olduğu gibi bir kontrol kelimesi yazmacı (control word register) ve üç bağımsız sayıcı bulunur. Her sayıcının üç ucu vardır:

- **CLK:** Sayıcıyı süren saat girişi. Bütün sayıcılar saatin düşen kenarında işlem yapar.
- **GATE:** Kontrol ucu. Moda göre sayımı duraklatmak ya da sayımı başlatmak (tetiklemek) için kullanılır.
- **OUT:** Sayımın sonucunu 1 ya da 0 olarak yansıtan çıkış ucu. Bir kesme üretmek ya da bir LED yakmak gibi işler için bu uç kullanılır.

A1 A0 uçları, diğer entegrelerde olduğu gibi entegre içindeki birimi seçer: 00, 01, 10 sırasıyla sayıcı 0, 1, 2'yi; 11 kontrol kelimesi yazmacını seçer. Entegrenin veri yolu (D0–D7) 8 bittir. 8086'nın veri mimarisi 16 bit olduğundan 16 bitlik bir sayım değeri sayıcıya iki parça hâlinde (önce LSB, sonra MSB) yazılır. Bu, AX yazmacının AL ve AH diye ikiye ayrılmasına benzer.

## 2. Kontrol kelimesi biçimi

Kontrol kelimesi A1 A0 = 11, $\overline{CS}$ = 0, $\overline{RD}$ = 1, $\overline{WR}$ = 0 iken yazılır (ekrandan, 00:10:00). Bit dağılımı şöyledir:

| D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
|---|---|---|---|---|---|---|---|
| SC1 | SC0 | RW1 | RW0 | M2 | M1 | M0 | BCD |

| SC1 SC0 | Anlamı |
|---|---|
| 00 | Sayıcı 0'ı seç |
| 01 | Sayıcı 1'i seç |
| 10 | Sayıcı 2'yi seç |
| 11 | Read-Back komutu |

| RW1 RW0 | Anlamı |
|---|---|
| 00 | Counter Latch komutu |
| 01 | Yalnız en anlamsız baytı (LSB) oku/yaz |
| 10 | Yalnız en anlamlı baytı (MSB) oku/yaz |
| 11 | Önce LSB, sonra MSB oku/yaz |

| M2 M1 M0 | Mod |
|---|---|
| 000 | Mod 0 |
| 001 | Mod 1 |
| X10 | Mod 2 |
| X11 | Mod 3 |
| 100 | Mod 4 |
| 101 | Mod 5 |

| BCD | Anlamı |
|---|---|
| 0 | İkili (binary) 16 bit sayıcı |
| 1 | BCD sayıcı (4 onluk basamak) |

RW = 01 seçildiğinde 16 bitin yalnız alt baytı (AL'ye karşılık gelen kısım), 10 seçildiğinde yalnız üst baytı (AH'ye karşılık gelen kısım) kullanılır. 11 seçildiğinde sayıcı bir sıralama izler: önce LSB'yi alır, ikinci yazma çevriminde MSB'yi alır ve 16 bitlik değeri kendi içinde oluşturur. RW = 00 durumu bu derste ayrıca anlatılır (Bölüm 7).

En sağdaki BCD biti, sayım değerinin ikili mi onluk mu yorumlanacağını belirler. Hocanın açıklamasıyla, ikili düzende bir hex basamakta 0'dan 15'e kadar yazılabilirken onluk düzende 9'a kadar yazılabilir. Bu bit 0 ise hex bir sayı verilip ondan geriye saydırılır; 1 ise sayı onluk olarak sayılır.

Hoca mod isimlerinin ezberlenmesine gerek olmadığını, paylaşılan PDF'teki zaman diyagramlarının okunup anlaşılmasının daha önemli olduğunu söyledi.

> **Hocanın vurgusu:** Ezberlenmesi gereken yalnız iki şey var. Soruda belli bir frekansta darbe (pulse) sinyali isteniyorsa Mod 2 (pulse/rate generator), kare dalga isteniyorsa Mod 3 (square wave generator) kullanılır.

## 3. Mod 0 ve Mod 1 tekrarı

Hoca bu iki modu, slayttaki zaman diyagramlarının üzerine cetvel koyarak kenar kenar yeniden izledi.

### 3.1 Mod 0

Slaytta kontrol kelimesi CW = 10 ve LSB = 4 yazılır (ekrandan, 00:15:00). 10H = 0001 0000B; yani sayıcı 0, yalnız LSB, Mod 0, ikili sayım.

- Kontrol kelimesi yazılınca OUT 1'den 0'a düşer.
- Sayım değeri (4) yazıldıktan sonraki ilk düşen kenarda sayıcıya yüklenir.
- Sonraki her düşen kenarda değer bir azalır: 04, 03, 02, 01, 00.
- Sayım 0'a ulaştığında OUT 0'dan 1'e yükselir ve öyle kalır. Sayıcı FFFF, FFFE diye saymayı sürdürse de OUT değişmez; mod kendini tekrar etmez.

GATE'in etkisi: GATE = 1 iken sayım sürer, GATE = 0 iken sayım durur. GATE bir düşen kenardan önce 0'a çekilirse o düşen kenarda değer değişmez. GATE tekrar 1 olduktan sonraki ilk düşen kenarda sayım kaldığı yerden sürer. Mod 0 bu anlamda GATE ile duraklatılabilen basit bir sayıcıdır.

Sayım sürerken üzerine yeni değer yazılırsa: yeni değer, yazmanın bittiği andan sonraki ilk düşen kenarda sayıcıya yüklenir ve sayım yeni değerden sürer. Yani Mod 0 eski sayımın bitmesini beklemez, üzerine yazar.

Mod 0, tek seferlik bir sinyal gerektiğinde ya da yeni bir değer geldiğinde sayıcının o değere hemen kurulması istendiğinde kullanılabilir.

### 3.2 Mod 1

Slaytta CW = 12, LSB = 3 yazılır (ekrandan, 00:20:00). 12H = 0001 0010B; sayıcı 0, yalnız LSB, Mod 1.

- Kontrol kelimesi yazılınca OUT 1 olur.
- Mod 0'dan farkı GATE'in etkisidir: değer yazıldıktan sonraki düşen kenarda değer yüklenmez. Yükleme için GATE ucunda 0'dan 1'e bir geçiş olmalıdır. Bu geçişten sonraki ilk düşen kenarda değer yüklenir ve OUT 0'a düşer.
- Sayım her düşen kenarda azalır, sayım bitince OUT tekrar 1 olur.
- Değer hafızada kalır. GATE'te yeni bir 0'dan 1'e geçiş olursa değer yeniden yüklenir ve sayım baştan başlar.

Sayım bitmeden GATE yeniden tetiklenirse sayıcı yeniden yüklenir (resetlenir) ve sayım baştan başlar; OUT ancak sayım gerçekten 0'a ulaştığında 1 olur.

Sayım sürerken yeni değer yazılırsa: Mod 0'dan farklı olarak eski değerin sayımı bitirilir. Yeni değer ancak sonraki GATE geçişinden sonra yüklenir. Mod 1'de sayımın başlaması ya da yeni değerin yüklenmesi için GATE değişimi şarttır.

## 4. Mod 2: darbe üreteci ve örneği

### 4.1 Çalışma şekli

Mod 2'nin adı darbe (pulse) ya da oran (rate) üretecidir. Slaytta CW = 14, LSB = 3 yazılır (ekrandan, 00:25:00).

- OUT başta 1'dir.
- Sayım değeri ilk düşen kenarda yüklenir ve her düşen kenarda azalır.
- Önemli nokta: OUT, sayım tam 0 olduğunda değil, **1 olduğunda** 1'den 0'a düşer. Bir saat sonra kendiliğinden 0'dan 1'e döner.
- Sayıcı otomatik yeniden yüklenir; bu darbe periyodik olarak tekrar eder. Yani bu mod, ters yönde (negatif) darbe üreten bir darbe üretecidir.

Slayttaki örnekte 3 yüklenir; 3, 2, 1 sayılır, 1'de darbe üretilir, sonra yeniden 3 yüklenir. Mod 0 ve Mod 1'de yeniden yükleme ya da tetikleme gerekiyordu; burada sinyal kendini tekrar eder.

GATE = 0 sayımı duraklatır: GATE 0 olduktan sonraki düşen kenarlarda değer (örnekte 2) sabit kalır. GATE tekrar 1 olunca sonraki düşen kenarda sayıcı resetlenir ve 3, 2, 1 diye baştan sayar. Hoca, slaytta saat darbesinin çizimde biraz kaydığını, normalde saat sinyalinin GATE sinyalinden bir tık önde olduğunu belirtti.

Sayım sürerken üzerine yeni değer yazılırsa (örnekte 4), yeni değer hemen yüklenmez; mevcut sayım 1'e kadar iner, darbe üretilir ve sonraki çevrimler yeni değerle yürür.

### 4.2 Mod 2 örneği

Slayttaki soru (ekrandan, 00:30:00): Sayıcı 0'ı 50 µs'de bir darbe üretecek şekilde ayarlayın. CLK0 = 2 MHz.

**Neden frekansa geçiyoruz?** Entegreye verilen saat frekans cinsindendir (MHz). Periyot ve frekans ters orantılıdır: $f = 1/T$. 50 µs, $50 \times 10^{-6}$ s'dir. Sayıcı 2 MHz'lik her saatte bir azalır; soru, kaç saat darbesi sonra sıfıra ulaşılınca toplam sürenin 50 µs olacağıdır.

> **Hocanın vurgusu:** Kilo ile mega çok karıştırılıyor; tersten düşünün. Frekans arttıkça periyot kısalır.

Adımlar:

- Sayım değeri $= \dfrac{2 \times 10^6}{1/(50 \times 10^{-6})} = 2 \times 10^6 \times 50 \times 10^{-6} = 100 = 64\text{H}$.
- 100 ikili olarak 8 bite sığar, bu yüzden yalnız LSB kullanılır: RW = 01.
- Darbe istendiği için Mod 2: M2 M1 M0 = 010.
- Kontrol kelimesi: 00 (sayıcı 0) 01 (yalnız LSB) 010 (Mod 2) 0 (ikili) = 0001 0100B = 14H.

Hoca 16 bitlik bir sayıcının FFFFH'den 0000H'ye kadar, yani 65.536 farklı değer sayabildiğini hatırlattı; bu örnekte 8 bit yetecektir.

BCD bitinin seçimi önemlidir. 100 onluk bir sayıdır; BCD = 1 seçilip 100 yüklenmek istenseydi bu değer (0100) yalnız LSB'ye sığmazdı, RW = 11 seçilip önce LSB sonra MSB gönderilmesi gerekirdi. LSB tek başına kullanılmak istendiği için sayı hex'e çevrilip (64H) BCD = 0 seçilmiştir. Hocanın uyarısıyla, BCD bitini 1 yapıp 64 vermek tamamen yanlış bir değere götürür.

Program iki yazmadan oluşur: AL'ye 14H alınıp kontrol kelimesi adresine (A1 A0 = 11), sonra AL'ye 64H alınıp sayıcı 0 adresine (A1 A0 = 00) yazılır.

> **Ders sonrası not:** Hoca çıkış frekansı için "herhalde 200 kHz gibi bir değer" dedi; doğrusu $1/(50 \times 10^{-6}\,\text{s}) = 20$ kHz'dir. Sayım değeri $2\,\text{MHz}/20\,\text{kHz} = 100$ ile uyuşur.

## 5. Mod 3: kare dalga üreteci ve örneği

### 5.1 Çalışma şekli

Mod 3, kare dalga üretecidir (square wave generator). Önceki modlarda OUT, sayım bittiğinde ya da (Mod 2'de) bir adım kala değişiyordu. Mod 3'te OUT sayım değerinin yarısında 1, diğer yarısında 0'dır. Kare dalganın bir periyodu bütün sayıma karşılık gelir ve dalga periyodik olarak tekrar eder. Mod 2'den farkı, doluluk oranının (duty: bir çevrimde sinyalin 1 kaldığı sürenin tüm çevrime oranı) %50 olmasıdır.

Slaytta CW = 16, LSB = 5 yazılır (ekrandan, 00:35:00). 16H = 0001 0110B; sayıcı 0, yalnız LSB, Mod 3 (011), ikili.

- Kontrol kelimesi yazılınca OUT 1 olur.
- Değer ilk düşen kenarda yüklenir, sonra sayıcı her düşen kenarda **ikişer** azalır. Hoca ikişer azaltmanın amacının, yarıda OUT'un değişmesini sağlamak olduğunu açıkladı.
- Çift sayımda (örneğin 4): 4, 2 sayıldıktan sonra OUT değişir, sonra yine 4, 2 sayılır. Yani 2 adım 1, 2 adım 0. 6 verilseydi 3 adım 1, 3 adım 0 olurdu.
- Tek sayımda (örneğin 5): OUT'un 1 kaldığı kısım bir saat daha uzundur. 5 için 3 saat 1, 2 saat 0 olur; slaytta sayıcı değerleri 04, 02, 00 (OUT = 1) ve 04, 02 (OUT = 0) diye ilerler. 7 olsaydı 4 saat 1, 3 saat 0 olurdu.

GATE = 0 iken sayım durur ve OUT hemen 1'e çıkar. GATE tekrar 1 olunca sonraki düşen kenarda sayıcı yeniden yüklenir ve sayım baştan başlar.

### 5.2 Mod 3 örneği

Soru (derste sözlü, 00:36:14): Sayıcı 1'i 1 kHz frekansında kare dalga üretecek şekilde ayarlayın; ana saat 2 MHz.

- 1 kHz'lik bir periyodun içinde kaç tane 2 MHz'lik saat darbesi olduğu bulunur: $2 \times 10^6 / 10^3 = 2000$.
- Yani 2000'den geriye sayan sayıcı 1 kHz'lik bir sinyal üretir.
- 2000, 8 bite sığmaz (hex'e çevrilince 7D0H, üç hex basamak). Bu yüzden RW = 11 seçilir ve önce LSB, sonra MSB gönderilir.
- Kontrol kelimesi: 01 (sayıcı 1) 11 (LSB sonra MSB) 011 (Mod 3) 1 (BCD) = 0111 0111B = 77H.
- 77H kontrol adresine yazılır; ardından önce LSB, sonra MSB sayıcı 1'in adresine gönderilir.

<!-- BELİRSİZ: Bu örneğin slaytı karelerde yok. Altyazıda "decimal olarak sayı 20'yi seçtik" geçiyor. BCD sayımda 2000 için büyük olasılıkla LSB = 00H, MSB = 20H gönderilmiştir. -->

## 6. Mod 4 ve Mod 5

### 6.1 Mod 4: yazılımla tetiklenen tek darbe

- OUT başta 1'dir.
- Değer yazıldıktan sonra ilk düşen kenarda yüklenir ve sayım başlar (örnekte 3, 2, 1).
- Mod 2'ye benzer biçimde sayım biterken OUT bir saat süresince 1'den 0'a düşer, sonra 0'dan 1'e çıkar ve **öyle kalır**.
- Yeni bir sayım değeri yazılmadıkça tekrar etmez. GATE = 0 sayımı duraklatır.

### 6.2 Mod 5: donanımla (GATE ile) tetiklenen tek darbe

Slaytta CW = 1A, LSB = 3 yazılır (ekrandan, 00:40:00). 1AH = 0001 1010B; sayıcı 0, yalnız LSB, Mod 5 (101), ikili.

- OUT başta 1'dir.
- Mod 1'de olduğu gibi sayım, GATE ucundaki 0'dan 1'e geçişle başlar. Değer yazıldıktan sonraki düşen kenarda yükleme olmaz; geçiş tamamlandıktan sonraki ilk düşen kenarda değer yüklenir.
- Sayım 3, 2, 1, 0 diye iner. Mod 4'teki gibi OUT bir saat süresince 0'a düşer, sonra 1 olur ve kalır.
- Yeni bir GATE geçişi olmadıkça tekrar etmez. Geçiş olunca sonraki düşen kenarda değer yeniden yüklenir ve sayım yeniden yapılır.

Mod 4'te de GATE'in 1 olma durumu söz konusudur, ama orada GATE tetikleme yapmaz. Mod 5'te önemli olan GATE'teki geçiştir.

**Soru:** Mod 5'te sayım bitmeden, darbe gelmeden GATE'e yeniden darbe verilirse sayım başa döner mi?
**Cevap:** Evet, başa döner; sayım tekrar 3'ten başlar. Bu, Mod 1'deki durumun aynısıdır: GATE değiştiğinde sonraki çevrimde değer yeniden yüklenir. Mod 5 de uzun bir süreç değil, bir saatlik darbe üretir.

Hoca kullanım üzerine şunu ekledi: Bir darbe üretmek isteniyor ve bunun tekrarı bir kontrole, yani GATE'e bağlı olsun isteniyorsa Mod 5 kullanılabilir, çünkü GATE değişimine bağlı olarak tekrar eder. Ancak bu durumda GATE'i istenen frekansta tekrar tekrar tetikleyebilmek ayrı bir sorundur.

## 7. Sayıcı değerini okumak: Counter Latch ve Read-Back komutları

### 7.1 Neden kilitleme (latch) gerekir?

Sayıcının iç yapısında bir tutma (latch) birimi vardır. Sayım sonunda OUT ucu bir sinyal (darbe ya da kare dalga) verir, ama bazen sayım sırasında da işlem yapmak istenebilir; örneğin sayıcı 100. sayımdayken ya da her 1000 sayımda bir değeri mikroişlemciye çekmek. Bunun için sayıcının o anki değeri önce latch'e yazılır (kilitlenir), sonra okunur.

> **Hocanın vurgusu:** Kilitlemeden sayıcının içindeki değeri okumak hata verir. Önce kilitlenmeli, sonra okunmalıdır.

Bu entegrede tek bir kontrol kelimesi yazmacı vardır (ileride birden çok kontrol kelimesi olan entegreler görülecektir).

### 7.2 Counter Latch komutu

Kontrol kelimesinde RW1 RW0 (D5 D4) = 00 seçilirse bu, SC1 SC0 ile seçilen sayıcının içeriğini kilitle demektir (ekrandan, 00:45:00). D3–D0 bitleri önemsizdir (X). Komut A1 A0 = 11, $\overline{CS}$ = 0, $\overline{RD}$ = 1, $\overline{WR}$ = 0 ile yazılır.

| SC1 SC0 | Kilitlenecek sayıcı |
|---|---|
| 00 | 0 |
| 01 | 1 |
| 10 | 2 |
| 11 | Read-Back komutu |

Hoca D5 D4'ün öteki değerlerini hatırlattı: 01 yalnız LSB, 10 yalnız MSB, 11 önce LSB sonra MSB.

### 7.3 Read-Back komutu

Kontrol kelimesinde SC1 SC0 = 11 yapılırsa Read-Back komutu verilir. Bu komut kilitlenen sayım değerini ve sayıcının durumunu (status: hangi modda çalıştığı vb.) okumayı sağlar. Kısaca: önce kilitlenir, sonra Read-Back ile okunur. Birden çok sayıcıdan aynı anda veri çekmek de mümkündür.

Bit dağılımı (ekrandan, 00:50:00):

| D7 | D6 | D5 | D4 | D3 | D2 | D1 | D0 |
|---|---|---|---|---|---|---|---|
| 1 | 1 | $\overline{\text{COUNT}}$ | $\overline{\text{STATUS}}$ | CNT 2 | CNT 1 | CNT 0 | 0 |

- D7 D6 = 11 olmak zorundadır, çünkü Read-Back komutu bu değerle seçilir.
- D5 = 0: seçilen sayıcı(lar)ın sayım değeri kilitlenir.
- D4 = 0: seçilen sayıcı(lar)ın durumu kilitlenir. D5 ve D4 ikisi de 0 ise ikisi birden okunur.
- D3, D2, D1 = 1: sırasıyla sayıcı 2, 1, 0 seçilir.
- D0 ileride kullanılmak üzere ayrılmıştır, her zaman 0 olmalıdır.

Hoca slaytta D3 D2 D1 = 0 1 0 yazarak sayıcı 1'in seçildiği bir örneği gösterdi.

### 7.4 Read-Back komutlarının sırası

Hoca ardışık Read-Back komutlarının nasıl yorumlandığını bir sıra üzerinden anlattı (derste sözlü, 00:47:24):

- Komut 1: sayıcı 0 için hem sayım hem durum istenir. Sayıcı 0'ın sayım değeri ve durumu kilitlenir.
- Komut 2: sayıcı 1 için yalnız durum istenir. Sayıcı 1'in durumu kilitlenir.
- Komut 3: sayıcı 1 ve sayıcı 2 için yalnız durum istenir. Sayıcı 2'nin durumu kilitlenir; sayıcı 1 için bir işlem yapılmaz, çünkü onun durumu daha önce kilitlenmiştir.
- Komut 4: sayıcı 2 için yalnız sayım değeri istenir. Sayıcı 2'nin sayım değeri kilitlenir.
- Komut 5: sayıcı 1 için hem sayım hem durum istenir. Yalnız sayım değeri kilitlenir; durum daha önce kilitlendiği için yeniden kilitlenmez.

Entegre kilitlenmiş veriyi sırayla aklında tutar. Bu işlemler tek komutta yapılabildiği gibi adım adım da yapılabilir.

<!-- BELİRSİZ: Bu sıranın bit değerlerini gösteren tablo karelerde yok; sıra altyazıdaki anlatımdan kurulmuştur. -->

### 7.5 Durum (status) baytı

Read-Back ile durum okunduğunda 8 bitlik bir veri gelir. Hocanın anlattığı alanlar:

- İlk bit, sayıcının OUT ucunun o anki değerini (1 ya da 0) verir.
- İkinci bit sayım değerinin okunabilir olup olmadığını gösterir. Sayıcı içeriği kilitlenmemişse burada null (boş) bilgisi gelir; kilitlenmişse sayım okunabilir.
- Sonraki bitler kontrol kelimesindekilerle aynıdır: RW bitleri (yalnız LSB, yalnız MSB ya da LSB + MSB), üç mod biti ve en sağda BCD biti (sayımın BCD mi ikili mi olduğu).

> **Ek bilgi (derste anlatılmadı):** 8254 veri sayfasında durum baytının D7 biti OUTPUT, D6 biti NULL COUNT olarak adlandırılır; D5–D0 ise o sayıcıya en son yazılan kontrol kelimesinin RW1, RW0, M2, M1, M0 ve BCD bitlerini yansıtır. NULL COUNT, büyük olasılıkla, sayıcıya yazılan yeni değerin henüz sayma elemanına yüklenmediğini gösterir.

## 8. Proteus uygulaması: iki sayıcıyı ardışık bağlayarak düşük frekans elde etmek

### 8.1 Problem

Hoca önceki derste de sorduğu soruyu açtı: Sayıcının 2 MHz'lik bir saat beslemesi varsa ve 1 Hz'lik darbe üretilmek isteniyorsa ne yapmak gerekir?

Tek sayıcıya en büyük değer olan 65536 yazılsa bile 1 Hz elde edilemez: $2 \times 10^6 / 65536 \approx 30{,}5$ Hz. Bu, tek sayıcıyla inilebilecek en düşük frekanstır.

Çözüm sayıcıları çoğaltmaktır: bir sayıcı 2 MHz ile tetiklenir, onun çıkışı öteki sayıcının saatine verilir. İkinci sayıcı, birincinin ürettiği daha düşük frekanslı sinyali sayarak 1 Hz üretir. Hesap basitçe şöyle kurulur: $2 \times 10^6 = 2000 \times 1000$. Sayıcı 0'a 2000, sayıcı 1'e 1000 yazılırsa çıkışta 1 Hz elde edilir.

### 8.2 Devre ve adres çözme

Proteus'taki devrede 8086'ya 8253A bağlanmıştır (ekrandan, 00:55:00):

- 8086'nın AD8–AD15 hatları 8253A'nın D0–D7 uçlarına bağlıdır.
- 8086'nın A1 ve A2 adres hatları 8253A'nın A0 ve A1 uçlarına bağlıdır.
- $\overline{CS}$ ucu adres çözücüden (decoder) gelen CS8255 sinyaline bağlıdır.
- CLK0'a 2 MHz'lik saat verilmiştir. GATE0 ve GATE1 1'e bağlıdır, çünkü Mod 2'de GATE'in 1 olması gerekir.
- OUT0 hem osiloskoba (sinyali görmek için) hem de CLK1'e bağlıdır. Böylece sayıcı 0 her darbe ürettiğinde sayıcı 1 bir saat darbesi almış olur ve bir sayım yapar.

Adres çözme: Decoder'ın 7. çıkışı seçilmiştir; bunun için A7..A4 = 1010 ve A3 = 1, ayrıca A0 = 1 olmalıdır (ekrandan, 00:55:00). Entegre içi seçimi A2 A1 yapar:

| A2 A1 | Birim | Adres |
|---|---|---|
| 00 | Sayıcı 0 | A9H |
| 01 | Sayıcı 1 | ABH |
| 10 | Sayıcı 2 | ADH |
| 11 | Kontrol kelimesi | AFH |

Böylece kontrol kelimesi adresi AFH olur.

### 8.3 Assembly kodu

Ekrandaki programın asıl kısmı (ekrandan, 01:00:00):

```text
START:
        MOV AX, DATA
        MOV DS, AX

        MOV AL, 00110101B   ; sayıcı 0, LSB+MSB, Mod 2, BCD
        OUT 0AFH, AL

        MOV AL, 01110101B   ; sayıcı 1, LSB+MSB, Mod 2, BCD
        OUT 0AFH, AL

        XOR AL, AL
        OUT 0A9H, AL
        OUT 0ABH, AL

        MOV AL, 20H
        OUT 0A9H, AL

        MOV AL, 10H
        OUT 0ABH, AL

ENDLESS:
```

Kontrol kelimelerinin çözümü:

- 00110101B: 00 sayıcı 0, 11 önce LSB sonra MSB, 010 Mod 2, 1 BCD.
- 01110101B: 01 sayıcı 1, 11 önce LSB sonra MSB, 010 Mod 2, 1 BCD.

Her iki kelime de kontrol adresine (AFH) yazılır.

**Soru (hocanın sorusu):** AL'yi kendisiyle XOR'lamak ne demektir? **Cevap:** AL sıfırlanır. Hoca bunun başka tekniklerle de yapılabileceğini, burada çeşitlilik olsun diye XOR kullanıldığını söyledi.

> **Ders sonrası not:** Hoca, sıfırlanan AL'nin sayıcı 0 ve sayıcı 1'e gönderilmesiyle sayıcıların sıfırlandığını, sonra sayıcı 0'a 20, sayıcı 1'e 10 gönderildiğini ve çıkışın $2\,\text{MHz}/(20 \times 10)$ olacağını söyledi. Oysa iki kontrol kelimesinde de RW = 11 seçilmiştir; aynı adrese yapılan iki yazma tek bir 16 bitlik sayım değeri oluşturur: önce LSB = 00H, sonra MSB yazılır. BCD seçili olduğundan sayıcı 0'a 2000 (MSB 20H, LSB 00H), sayıcı 1'e 1000 (MSB 10H, LSB 00H) yüklenir. Sonuç: sayıcı 0 çıkışı $2\,\text{MHz}/2000 = 1$ kHz, sayıcı 1 çıkışı $1\,\text{kHz}/1000 = 1$ Hz. Bu, hocanın baştaki $2000 \times 1000$ hesabıyla uyuşur.

### 8.4 Simülasyon

Simülasyon çalıştırıldığında osiloskopta iki kanal görülür: üstteki sarı sinyal sayıcı 0'ın, alttaki mavi sinyal sayıcı 1'in darbeleridir. Sayıcı 1 sayıcı 0'ın darbeleriyle tetiklendiği için çok sayıda sarı darbeden sonra bir mavi darbe oluşur. İkinci sayıcının darbesini görebilmek için osiloskobun zaman çözünürlüğünün ayarlanması gerekir; çok küçültülünce bu kez ilk sayıcının darbeleri sayılamaz hâle gelir. Hoca ekranda yaklaşık 200 darbeden sonra bir mavi darbe oluşacağını söyledi.

> **Ders sonrası not:** Yukarıdaki düzeltmeye göre sayıcı 1, büyük olasılıkla, sayıcı 0'ın 1000 darbesinde bir darbe üretir; hocanın söylediği "yaklaşık 200" değeri 20 ve 10 yorumuna dayanır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:30:00): CNTR0'ı 50 µs'de bir darbe üretecek şekilde ayarlayın. CLK0 = 2 MHz. Kontrol kelimesini ve sayım değerini bulun.

Çözüm (derste verildi):

- Darbe istendiği için Mod 2.
- Sayım değeri: $\dfrac{2 \times 10^6}{1/(50 \times 10^{-6})} = 100 = 64\text{H}$; 8 bite sığdığı için yalnız LSB.
- Kontrol kelimesi: 00 01 010 0 B = 14H (CNTR0 seç, yalnız LSB, ikili sayma).
- Program: 14H kontrol adresine, 64H sayıcı 0 adresine yazılır.

**Soru 2** (derste sözlü, 00:36:14): Sayıcı 1'i 1 kHz frekansında kare dalga üretecek şekilde ayarlayın. Ana saat 2 MHz.

Çözüm (derste verildi):

- Kare dalga istendiği için Mod 3.
- Sayım değeri: $2 \times 10^6 / 10^3 = 2000$; 8 bite sığmadığı için önce LSB, sonra MSB yazılır.
- Kontrol kelimesi: 01 11 011 1 B = 77H (sayıcı 1, LSB+MSB, Mod 3, BCD).
- 77H kontrol adresine yazılır; sonra LSB ve MSB sırayla sayıcı 1 adresine gönderilir. BCD seçildiği için büyük olasılıkla LSB = 00H, MSB = 20H'dir.

**Soru 3** (derste sözlü, 00:40:43): Mod 5'te sayım bitmeden GATE'e yeniden darbe verilirse sayım başa döner mi?

Çözüm (derste verildi): Evet. GATE'teki yeni geçişten sonraki düşen kenarda değer yeniden yüklenir ve sayım baştan (örnekte 3'ten) başlar; Mod 1'deki davranışın aynısıdır.

**Soru 4** (derste sözlü, 00:55:00): Bir sayıcının 2 MHz'lik saat beslemesi var. 1 Hz'lik darbe üretmek için ne yapmak gerekir?

Çözüm (derste verildi):

- Tek sayıcıya en büyük değer 65536 yazılsa bile çıkış $2 \times 10^6 / 65536 \approx 30{,}5$ Hz olur; 1 Hz'e inilemez.
- İki sayıcı ardışık bağlanır: sayıcı 0'ın OUT ucu sayıcı 1'in CLK ucuna verilir.
- Bölme oranlarının çarpımı $2 \times 10^6$ olmalıdır, örneğin sayıcı 0'a 2000, sayıcı 1'e 1000. Sayıcı 0 çıkışı 1 kHz, sayıcı 1 çıkışı 1 Hz olur.

**Soru 5** (derste sözlü, 00:59:56): Programda `XOR AL, AL` komutu neden kullanılmıştır?

Çözüm (derste verildi): Bir sayıyı kendisiyle XOR'lamak onu sıfırlar; AL = 0 olur. Bu programda sıfır, RW = 11 seçili sayıcılara gönderilen ilk bayttır, yani sayım değerlerinin LSB'sidir (bkz. Bölüm 8.3'teki ders sonrası not).

## Dersin Toparlaması

Bu derste 8254 sayıcı entegresinin altı modu tamamlandı. Mod 0 sayım sonunda tek seferlik bir yükselme üretir; Mod 1 aynı işi GATE ile tetiklenerek yapar ve yeniden tetiklenebilir. Mod 2 sayım 1 olduğunda bir saatlik negatif darbe üreten periyodik bir darbe üretecidir; Mod 3 doluluk oranı %50 olan periyodik bir kare dalga üretir. Mod 4 yazılımla, Mod 5 GATE ile tetiklenen ve tekrar etmeyen tek darbe üretir. Sayım değeri, giriş saat frekansının istenen çıkış frekansına oranıdır; değer 8 bite sığmıyorsa RW = 11 ile LSB ve MSB ayrı yazılmalı, BCD biti de değerin nasıl yazıldığına göre seçilmelidir.

Sayıcının o anki değerini okumak için önce Counter Latch (RW = 00) ya da Read-Back (SC = 11) komutuyla değerin kilitlenmesi gerekir; Read-Back birden çok sayıcının sayım ve durum bilgisini tek komutla kilitleyebilir. Son olarak Proteus'ta iki sayıcı ardışık bağlanarak tek sayıcıyla elde edilemeyen düşük frekansların (1 Hz gibi) nasıl üretildiği gösterildi. Sonraki derste yeni bir entegre ile ADC/DAC konusuna geçileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
