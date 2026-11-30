# Ders 3 Genişletilmiş Notu: Ardışıl Devre Tasarımı, Sayıcılar, Yazmaçlar ve RAM/ROM

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Önceki dersin tekrarı ve ardışıl devre kavramı
- 2. Seri toplayıcının T flip-flop ile tasarımı (Mealy makinesi)
- 3. 1-2-3-4 sayan senkron sayıcının JK flip-flop ile tasarımı (Moore makinesi)
- 4. Başlangıç durumu ve tasarım varyasyonları
- 5. Asenkron sayıcılar
- 6. Yazmaçlar ve ötelemeli yazmaçlar
- 7. Paralel yüklemeli ötelemeli yazmaç
- 8. Senkron yukarı sayıcı bloğu
- 9. RAM ve ROM'a giriş
- Örnek Sorular

## 1. Önceki dersin tekrarı ve ardışıl devre kavramı

Ders, bir önceki haftanın sonunda konuşulan flip-flop tanım tablolarının ekranda kısa bir tekrarıyla başlar. Anlatım Microsoft Whiteboard üzerinde el çizimiyle, ikinci yarıda ise İngilizce slaytların (Digital Logic Review) üzerine çizim yapılarak yürür. Hoca kaynak olarak Mano ve Kime'nin kitabını önerir; derste işlenen konular bu kitabın ilgili bölümlerine karşılık gelir.

Tahtadaki tekrar tabloları (ekrandan, 00:10:00):

```text
D-FF:   CLK=↑ : Q = D          diğer : q (eski durum)
T-FF:   CLK=↑, T=0 : q         CLK=↑, T=1 : q'      diğer : q
JK-FF:  CLK=↑, JK=00 : q       01 : 0     10 : 1    11 : q'    diğer : q
```

Burada küçük $q$ önceki (mevcut) durumu, büyük $Q$ saat kenarından sonraki durumu gösterir. Aynı tahtada önceki dersten kalan, flip-flop'un ilk durumunu asenkron $\overline{S}$, $\overline{R}$ (preset/clear) uçlarıyla 0 ya da 1'e çekme adımları da görünür.

Ardışıl devrenin genel mantığı, bir kombinasyonel lojiğin durum tutan elemanlarla (hafıza elemanlarıyla) birlikte kullanılmasıdır. Hoca bir örnek ister; bir öğrenci sayıcıyı önerir, çünkü sayıcının bir önceki sayıyı tutması gerekir. Dersin ilk yarısı sayıcılar ve seri toplayıcı üzerinden tasarım örnekleriyle geçer.

## 2. Seri toplayıcının T flip-flop ile tasarımı (Mealy makinesi)

### 2.1 Problem ve seri toplayıcı kavramı

Tahtaya yazılan soru (ekrandan, 00:25:00): "Seri toplayıcı ardışıl devreyi T-FF kullanarak tasarlayınız."

Seri toplayıcıda iki girişli tek bir toplayıcı bloğu vardır. Hat üzerinden belirli zaman aralıklarıyla bitler gelir: önce iki 32 bitlik sayının 0. bitleri ($x_0, y_0$), sonra 1. bitleri ($x_1, y_1$) ve böyle devam eder. İlk adımda $S_0$ hesaplanır. Bir sonraki zaman diliminde $x_1, y_1$ gelince yalnız onları toplamak yetmez; ilk adımdan çıkan elde de bu toplamaya katılmalıdır. Yani her bit için ayrı donanım yoktur, aynı blok zaman içinde tekrar tekrar kullanılır ve eldenin bir adımdan ötekine taşınması gerekir.

### 2.2 Flip-flop sayısı ve makine türü

Hoca önce kaç flip-flop gerektiğini sorar. Toplamadan sonra toplam dışında saklanması gereken tek bilgi eldedir. "Elde yok" ve "elde var" iki durumdur; bu iki durum 0 ve 1 ile, yani tek bir flip-flop ile temsil edilir.

Ardından hangi durum makinesinin kullanılacağına karar verilir. Durum makineleri iki türdür:

- **Mealy makinesi:** çıkış hem girişlere hem duruma bağlıdır.
- **Moore makinesi:** çıkış yalnız duruma bağlıdır.

Seri toplayıcıda $S$ çıkışı $x$ ve $y$ girişlerine bağlıdır; ayrıca saklanan elde durumuna da bağlıdır. Bu yüzden Mealy makinesi kullanılır.

> **Hocanın vurgusu:** Mealy makinesinde çıkışlar hem duruma hem girişe bağlıdır. Hangi makineyi seçeceğinize çıkışın nelere bağlı olduğuna bakarak karar verirsiniz.

### 2.3 Durum diyagramı

İki düğüm çizilir: "son işlemde elde yok (0)" ve "elde var (1)". Oklar "giriş/çıkış" yani $xy/S$ biçiminde etiketlenir (ekrandan, 00:25:00). Okların nereye gideceği, elde yokken ve varken toplama tablosundan bulunur:

```text
Elde yok (c=0):            Elde var (c=1):
x y | S  c_yeni            x y | S  c_yeni
0 0 | 0  0                 0 0 | 1  0
0 1 | 1  0                 0 1 | 0  1
1 0 | 1  0                 1 0 | 0  1
1 1 | 0  1                 1 1 | 1  1
```

Buna göre:

- "Elde yok" durumunda $00/0$, $01/1$, $10/1$ okları kendine döner; $11/0$ oku "elde var" durumuna gider.
- "Elde var" durumunda $01/0$, $10/0$, $11/1$ okları kendine döner; $00/1$ oku "elde yok" durumuna gider.

Örneğin elde yokken $11$ gelirse toplam 0 olur ve yeni elde 1'dir; eski elde 0, yeni elde 1 olduğu için diğer duruma geçilir.

### 2.4 Doğruluk tablosu ve T-FF ters tablosu

Tasarımın hedefi, flip-flop'un $T$ girişini ve $S$ çıkışını girişler ($x, y$) ve önceki durum ($q$) cinsinden ifade etmektir: $T = f_1(x, y, q)$, $S = f_2(x, y, q)$ (ekrandan, 00:40:00). Bir T flip-flop'un saat ucu dışarıdan beslenir; tasarımda önemli olan $T$ girişine neyin bağlanacağı ve $Q$ çıkışının nereye gideceğidir.

Önce sekiz kombinasyon yazılır ve tam toplayıcı tablosundan yeni elde $Q$ ile $S$ doldurulur. $T$ en sona bırakılır, çünkü flip-flop'un çalışma biçimine bağlıdır.

T flip-flop'un ileri yönlü tablosu: $T = 0$ ise durum korunur, $T = 1$ ise durumun değili alınır. Tasarımda bunun tersi gerekir: "önceki durum $q$, sonraki durum $Q$ olsun istiyorsam $T$'ye ne vermeliyim?" Buna geri yönlü (ters, uyarma) tablo denir (ekrandan, 00:35:00):

```text
q Q | T
0 0 | 0
0 1 | 1
1 0 | 1
1 1 | 0
```

**Soru:** Önceki durum 0, sonraki durum 0 ise T'ye ne verilmeli? **Cevap:** 0; T=0 olunca önceki durum korunur. 0'dan 1'e geçiş için ise 1 verilmelidir, çünkü T=1 durumu tersler.

Genel kural: durumlar aynıysa $T = 0$, farklıysa $T = 1$; yani ters tablo XOR gibi çalışır.

Tam tablo (ekrandan, 00:40:00):

```text
x y q | Q S | T
0 0 0 | 0 0 | 0
0 0 1 | 0 1 | 1
0 1 0 | 0 1 | 0
0 1 1 | 1 0 | 0
1 0 0 | 0 1 | 0
1 0 1 | 1 0 | 0
1 1 0 | 1 0 | 1
1 1 1 | 1 1 | 0
```

Derste bir öğrenci ikinci satırdaki toplamın neden 1 olduğunu sorar ve hemen kendisi eldenin de toplandığını fark eder.

### 2.5 Karnaugh ile sadeleştirme

Satırlar $q$, sütunlar $xy$ olan ($00, 01, 11, 10$ sırasıyla) iki harita çizilir (ekrandan, 00:40:00):

```text
T:        xy=00  01  11  10        S:        xy=00  01  11  10
  q=0       0    0   1   0           q=0       0    1   0   1
  q=1       1    0   0   0           q=1       1    0   1   0
```

$T$'nin iki 1'i komşu olmadığından sadeleştirme yapılamaz; iki minterm doğrudan yazılır:

$$T = \bar x\,\bar y\,q + x\,y\,\bar q$$

Hoca yazarken bir an tereddüt eder, öğrencilerle birlikte haritayı kontrol eder ve ikinci terimin $x y \bar q$ olduğunu doğrular.

$S$ haritası satranç tahtası desenindedir. Bir öğrencinin söylediği gibi bu üç değişkenin XOR'udur:

$$S = q \oplus x \oplus y$$

Hoca, bu kalıbı bilmeyenlerin ifadeyi açık yazıp sadeleştirerek de XOR olduğunu görebileceğini söyler.

### 2.6 Devrenin çizimi

Ortaya bir T flip-flop çizilir: saat girişi, $T$ girişi, $Q$ ve $\bar Q$ çıkışları. Saat dışarıdan gelir. Önce giriş ($T$) bağlanır, sonra çıkış ($S$):

- $x$ ve $y$ hatları dışarıdan gelir; değilleri de birer NOT kapısıyla hazırlanır.
- $\bar x$, $\bar y$ ve $q$ üç girişli bir AND kapısına girer (birinci terim).
- $x$, $y$ ve $\bar q$ ikinci bir AND kapısına girer (ikinci terim).
- İki AND çıkışı bir OR kapısında birleşir ve $T$ girişine bağlanır.
- $x$, $y$ ve $q$ üç girişli bir XOR kapısına verilir; çıkışı $S$'dir.

Böylece yapılan adımlar şöyle özetlenir: problemi anlayıp flip-flop sayısını bulmak, eski ve yeni elde durumlarını çıkarmak, bu geçişleri sağlayacak $T$ değerlerini ters tablodan bulmak, $T$ ve $S$'yi girişler cinsinden sadeleştirmek ve devreyi çizmek. Hoca buna "Mealy durum makinesiyle analiz ve çözüm" der.

## 3. 1-2-3-4 sayan senkron sayıcının JK flip-flop ile tasarımı (Moore makinesi)

### 3.1 Problem ve durum diyagramı

Tahtadaki soru (ekrandan, 00:45:00): "1, 2, 3, 4, 1, 2, 3, 4, 1, 2, 3, 4, ... şeklinde sayan senkron ardışıl devreyi JK-FF kullanarak tasarlayınız."

Bu devrenin girişi yoktur; her durum bir öncekinin ötelenmesiyle gelir: 1'den sonra 2, 2'den sonra 3, 3'ten sonra 4, 4'ten sonra tekrar 1. Çıkış yalnız duruma bağlı olduğu için bu bir Moore makinesidir.

Dört durum olduğundan $\log_2 4 = 2$ flip-flop gerekir. Durumlar şöyle kodlanır (ekrandan, 00:45:00):

```text
1 -> 00,  2 -> 01,  3 -> 11,  4 -> 10
```

**Soru:** Neden 01'den sonra 10 değil de 11 yazıldı? **Cevap:** Hoca her geçişte yalnız bir bit değişsin istediği için bu sırayı seçtiğini, bunun kolaylığı da zorluğu da olabileceğini söyler.

### 3.2 JK flip-flop ve ters tablosu

JK flip-flop'un girişleri $J$, $K$ ve saattir; çıkışları $Q$ ve $\bar Q$'dur. Yükselen kenar tetiklemeli flip-flop'ta kenar dışında giriş ne olursa olsun çıkış korunur. Düz tablo: $00 \to q$, $01 \to 0$, $10 \to 1$, $11 \to \bar q$.

Ters tablo öğrencilerle birlikte çıkarılır (ekrandan, 00:55:00):

```text
q Q | J K
0 0 | 0 X
0 1 | 1 X
1 0 | X 1
1 1 | X 0
```

**Soru:** Önceki durum 0, sonraki durum da 0 olsun; JK'ya ne verilmeli? **Cevap:** 00 verilebilir (durum korunur), 01 de verilebilir (çıkış 0 olur). İkisinde de $J = 0$ ortaktır, $K$ ne olursa olsun sonuç 0'dır; bu yüzden $K = X$ (don't care) yazılır.

Aynı mantıkla $0 \to 1$ için $10$ ya da $11$ verilebilir, yani $J = 1$, $K = X$. $1 \to 1$ için $00$ (koru) ya da $10$ (1 yap) verilebilir, yani $K = 0$, $J = X$. $1 \to 0$ için $J = X$, $K = 1$.

> **Hocanın vurgusu:** Don't care kısmını kaçırmamanız lazım; genelde aklınıza takılabiliyor. Durum değişiyorsa, durumun değiştiği satırlara odaklanın.

### 3.3 Durum tablosu ve çıkışlar

Eski durum $q_1 q_2$, sonraki durum $Q_1 Q_2$, flip-flop girişleri $J_1 K_1 J_2 K_2$ ve çıkışlar $Z_1 Z_2 Z_3$'tür. Çıkış üç bittir, çünkü 4 sayısı ikilik tabanda üç bit ister (100). Sayıcı 0, 1, 2, 3 sayıyor olsaydı iki bit yeterdi.

Tablo (ekrandan, 00:55:00 ve 01:00:00):

```text
q1 q2 | Q1 Q2 | J1 K1 | J2 K2 | Z1 Z2 Z3 | gösterilen sayı
 0  0 |  0  1 |  0  X |  1  X |  0  0  1 | 1
 0  1 |  1  1 |  1  X |  X  0 |  0  1  0 | 2
 1  0 |  0  0 |  X  1 |  0  X |  1  0  0 | 4
 1  1 |  1  0 |  X  0 |  X  1 |  0  1  1 | 3
```

Sonraki durum sütunu durum diyagramından okunur: $00 \to 01$, $01 \to 11$, $11 \to 10$, $10 \to 00$. $J, K$ sütunları her flip-flop için ayrı ayrı ($q_1 \to Q_1$ birinci flip-flop, $q_2 \to Q_2$ ikinci flip-flop) ters tablodan doldurulur. Hoca, tabloyu bu şekilde hazırladıktan sonra flip-flop girişlerini yazmanın kolay olduğunu, asıl zorlayıcı kısmın tabloyu kurmak olduğunu söyler.

**Soru:** Bir öğrenci, $10$ durumu 4 olduğuna göre bir sonraki durum 1 olacağı için çıkışın 001 olması gerekip gerekmediğini sorar. **Cevap:** $Z$ çıkışları mevcut durumu gösterir. Sonraki durum ayrı sütunda tutulur; durum değişince çıkış da kendiliğinden güncellenir.

### 3.4 Fonksiyonların bulunması

Bütün fonksiyonlar yalnız $q_1$ ve $q_2$ cinsindendir: $J_1 = f_1(q_1,q_2)$, $K_1 = f_2(q_1,q_2)$, $J_2 = f_3(q_1,q_2)$, $K_2 = f_4(q_1,q_2)$, $Z_1 = f_5(q_1,q_2)$ ve $Z_2$, $Z_3$ de aynı şekilde (ekrandan, 01:00:00). Moore makinesinde bir sonraki duruma geçiş yalnız önceki durumu kullanır; başka bilgi alınmaz.

İki değişkenli Karnaugh haritaları (satır $q_1$, sütun $q_2$) çizilir. Hoca, iki değişken olduğu için sonucu gözle görebilenlerin harita çizmeden de yazabileceğini söyler. Sonuçlar (ekrandan, 01:05:00):

- $J_1$: $q_1 q_2 = 01$ iken 1, $00$ iken 0, diğerleri X. Don't care'lerle gruplanınca $J_1 = q_2$.
- $K_1$: $10$ iken 1, $11$ iken 0, diğerleri X. $K_1 = \bar q_2$.
- $J_2$: $00$ iken 1, $10$ iken 0, diğerleri X. $J_2 = \bar q_1$.
- $K_2$: $11$ iken 1, $01$ iken 0, diğerleri X. $K_2 = q_1$.
- $Z_1$: yalnız $10$ iken 1. Sadeleşmez: $Z_1 = q_1 \bar q_2$.
- $Z_2$: $01$ ve $11$ iken 1. $Z_2 = q_2$.
- $Z_3$: $00$ ve $11$ iken 1. $Z_3 = \bar q_1 \bar q_2 + q_1 q_2 = \overline{q_1 \oplus q_2}$, yani XNOR (ortası noktalı daire sembolüyle de gösterilir).

Bir öğrenci $Z_3$'ü XNOR olarak göremediğini söyler; hoca bunun sorun olmadığını, açık hâliyle de gerçeklenebileceğini belirtir.

### 3.5 Devrenin çizimi

İki JK flip-flop çizilir ve karışmaması için "1." ve "2." diye etiketlenir. Senkron devre olduğu için iki flip-flop'un saati de aynı CLK hattına bağlanır. Bağlantılar (ekrandan, 01:10:00):

- $J_1 \leftarrow Q_2$ (ikinci flip-flop'un çıkışı)
- $K_1 \leftarrow \bar Q_2$ (ikinci flip-flop'un hazır değil çıkışı; ayrıca NOT kapısı gerekmez)
- $J_2 \leftarrow \bar Q_1$
- $K_2 \leftarrow Q_1$
- $Z_2 = Q_2$ doğrudan çıkar.
- $Z_1$: $Q_1$ ve $\bar Q_2$ bir AND kapısına girer.
- $Z_3$: $Q_1$ ve $Q_2$ bir XNOR kapısına girer (XOR'un sonuna NOT eklenmiş hâli).

Makinenin hiçbir girdisi yoktur; kendi içinde sayan bir yapıdır.

## 4. Başlangıç durumu ve tasarım varyasyonları

### 4.1 Sayıcıyı 1'den başlatmak

Hoca sorar: Sayıcının 1'den başlaması nasıl sağlanır? Flip-flop'ların içindeki değer en başta rastgele olabilir. Örneğin içeride $q_1 q_2 = 10$ kalmışsa sayıcı ilk anda 4'ten başlar.

Çözüm, önceki derste anlatılan ilk durum ayarlamasıdır: saat vermeden önce flip-flop'ların asenkron set/reset (preset/clear) uçlarına uygun değer sırası uygulanarak her iki flip-flop 0'a çekilir. $00$ durumu 1 sayısına karşılık geldiği için sayıcı 1, 2, 3, 4, ... diye başlar.

**Soru:** JK girişlerine 01 vererek de 0'dan başlatılamaz mı? **Cevap:** Bu da yapılabilir, ama saat verildiği için devrenin diğer kısımları da çalışmaya devam eder. Set/reset uçları asenkrondur ve tam bu amaç için konmuştur; saatten önce başlangıç koşulunu hazırlar.

### 4.2 2, 3, 4, 5 sayan sayıcı

**Soru:** Sayıcı 1, 2, 3, 4 yerine 2, 3, 4, 5 saysaydı tasarım değişir miydi? **Cevap:** Durum makinesindeki durumlar ve geçişler aynıdır; yalnız durumların gösterdiği sayılar değişir ($00 \to 2$, $01 \to 3$, $11 \to 4$, $10 \to 5$). Flip-flop bağlantıları aynı kalır, yalnız $Z$ çıkış fonksiyonları değişir.

Bir öğrencinin "5'i göstermek için üçüncü flip-flop gerekmez mi" sorusuna hoca hayır der: flip-flop sayısı gösterilen sayının büyüklüğüne değil, durum sayısına bağlıdır.

### 4.3 0'dan 5'e sayan sayıcı

**Soru:** 0, 1, 2, 3, 4, 5 sayıp tekrar 0'a dönen bir sayıcı için kaç flip-flop gerekir? **Cevap:** Altı durum vardır. İki flip-flop yalnız dört durumu ($00, 01, 10, 11$) gösterebildiği için üç flip-flop gerekir.

## 5. Asenkron sayıcılar

### 5.1 Senkron ve asenkron sayıcı farkı

Az önceki tasarım senkron sayıcıdır: bütün hafıza elemanlarının saatleri aynı kaynaktan beslenir; on flip-flop olsaydı onlar da aynı saate bağlanırdı. Asenkron sayıcıda da durum tutucular vardır, ama her flip-flop'un saat girişine aynı saat işareti uygulanmaz. Hoca, denklem türetmeden sayıcı tasarlamanın bir yolu olup olmadığını sorarak konuya girer.

### 5.2 En basit sayıcı: 0, 1, 0, 1

En basit sayıcı 0, 1, 0, 1, ... sayar. D flip-flop ile bunun için $\bar Q$ çıkışı $D$ girişine bağlanır (ekrandan, 01:35:00). İçeride 0 varsa $Q = 0$, $\bar Q = 1$'dir; bu 1 girişe gelir. Sonraki yükselen kenarda çıkış 1, değili 0 olur ve 0 girişe gelir. Böylece her saat kenarında çıkış tersine döner (toggle).

T flip-flop ile aynı iş daha da kolaydır: $T$'ye sürekli 1 verilir. Flip-flop'un içinde ne olursa olsun her yükselen kenarda çıkış tersine döner.

Hoca bunu bir zaman diyagramıyla gösterir. Saat kare dalgasının her yükselen kenarında $Q$ tersine döner ve bir sonraki yükselen kenara kadar değerini korur. Çıkışın periyodu saatin iki katıdır; saat 4 Hz ise çıkış 2 Hz olur. Yani bu yapı saat frekansını yarıya indirir.

### 5.3 Bitlerin değişme hızı

0'dan 7'ye sayan bir sayıcının tablosunda (ekrandan, 01:35:00) en düşük bit $Z_1$ her adımda değişir. $Z_1$'in değişme hızına 4 Hz denirse $Z_2$ 2 Hz, $Z_3$ 1 Hz olur.

**Soru:** $Z_2$'nin değişme hızı nedir? **Cevap:** Bir öğrenci önce 8 der; hoca 8'in daha hızlı değişmek anlamına geleceğini hatırlatır. Doğru cevap 2 Hz'dir; $Z_3$ ise 1 Hz'dir.

Bu gözlem şu fikri verir: her flip-flop frekansı yarıya indirdiğine göre, bir flip-flop'un çıkışı bir sonrakinin saat ucuna verilerek flip-flop'lar arka arkaya bağlanabilir.

### 5.4 Üç D flip-flop ile asenkron sayıcı

Üç D flip-flop çizilir (ekrandan, 01:45:00). Her birinin $\bar Q$'su kendi $D$'sine bağlanır, böylece her biri toggle yapar. İlk flip-flop'un saatine 16 Hz verilir; çıkışı 8 Hz olur ve bu ikinci flip-flop'un saatine bağlanır. İkincinin çıkışı 4 Hz, üçüncününki 2 Hz olur. Çıkışlar sırasıyla $Z_1, Z_2, Z_3$'tür.

> **Hocanın vurgusu:** Bu devrede saatlerin hepsi farklı kaynaktan, farklı frekanstan besleniyor. "Devre asenkron mu?" diye sorulursa saatlerin aynı kaynaktan gelip gelmediğine bakacaksınız; gelmiyorsa devre asenkrondur.

### 5.5 Zaman diyagramı: sayıcı geri sayıyor

Bütün flip-flop'ların 0 ile başlatıldığı ve yükselen kenarda tetiklendiği varsayılır (ekrandan, 01:45:00).

- İlk saat kenarında birinci flip-flop'un $D$'sinde $\bar Q = 1$ vardır; çıkış $Z_1 = 1$ olur.
- $Z_1$'in 0'dan 1'e geçişi ikinci flip-flop için yükselen kenardır; o da 1 olur. Onun geçişi de üçüncüyü 1 yapar. Böylece $Z_3 Z_2 Z_1 = 111 = 7$ elde edilir.
- İkinci saat kenarında $Z_1$ 0'a düşer. Düşen kenar ikinci flip-flop'u tetiklemez; $Z_3 Z_2 Z_1 = 110 = 6$.
- Üçüncü kenarda $Z_1$ tekrar 1 olur, bu ikinci flip-flop'u tetikler ve $Z_2$ 0'a düşer; $Z_3$ değişmez: $101 = 5$.

Sayılar 7, 6, 5, ... diye azalır ve sonunda hepsi 0'a gider. Yani bu yapı geri sayan bir sayıcıdır.

**Soru:** Sayıcının 1, 2, 3 diye ileri sayması için ne değiştirilmeli? **Cevap:** Bir öğrenci, bağlantıları ters çevirmeyi önerir. Hoca bunun doğru yönde olduğunu söyler: çıkışlar $Q$ yerine $\bar Q$'dan alınırsa $111 \to 000$, $110 \to 001$, $101 \to 010$ olur ve sayıcı yukarı sayar. Diğer bir yol, aynı yapıda yükselen kenar yerine düşen kenar tetiklemeli flip-flop kullanmaktır. Bu ikinci yolun zaman diyagramını hoca öğrencilere bırakır.

> **Ek bilgi (derste anlatılmadı):** Bu tür sayıcılara dalgalı (ripple) sayıcı da denir. Her flip-flop bir öncekinin değişmesini beklediği için toplam gecikme flip-flop sayısıyla artar ve geçişler sırasında kısa süreli ara değerler görülebilir.

## 6. Yazmaçlar ve ötelemeli yazmaçlar

### 6.1 Yazmaç (register)

Yazmaç pek çok işlem biriminin içinde bulunan, bilgisayar donanımının en önemli yapılarından biridir. İşlemcinin işlem birimleri yazmaçlar üzerinden çalışır. Bunların bir üst seviyesi önbellekler (cache), onun üstü RAM'dir; en hızlı ve en etkin olanı mikroişlemcinin içindeki yazmaçlardır.

Yazmaç kaç bitlikse o kadar flip-flop'tan oluşur. Örneğin 32 bitlik bir işlemci, ALU'daki işlemleri 32 bitlik yapmak için çoğunlukla 32 bitlik yazmaçlarla çalışır. Slayttaki tanım (ekrandan, 01:50:00): yazmaç, bir veri yolunu tutmak için kullanılan flip-flop topluluğudur. Slaytta dört D flip-flop vardır: $D(3) \dots D(0)$ girişleri, $Q(3) \dots Q(0)$ çıkışları ve ortak bir saat hattı. Bütün saatler aynı yerden geldiği için yazmaç senkron bir devredir.

Saate bir yükselen kenar verildiği anda, belirli bir kapı gecikmesiyle bütün girişler çıkışa aktarılır, yani yazmaca bir değer yüklenir. Soyutlama için bu yapı tek bir kutu olarak çizilir: girişler $D_3 D_2 D_1 D_0$, bir CLK ucu ve çıkışlar $Q_3 Q_2 Q_1 Q_0$. Kısaca saat kenarında $Q = D$, diğer zamanlarda eski durum korunur. Bütün bitler aynı anda güncellendiği için buna $n$ bitlik (bu örnekte 4 bitlik) paralel yüklemeli yazmaç denir.

### 6.2 Ötelemeli yazmaç (shift register)

Slaytta dört D flip-flop zincir hâlinde bağlıdır: $S_{in}$ birinci flip-flop'un $D$'sine, her $Q_i$ bir sonrakinin $D$'sine bağlıdır ve saat ortaktır (ekrandan, 01:55:00). Slayttaki örnek dizi:

```text
     Sin  Q1  Q2  Q3  Q4=Q
t0    1   0   0   0   0
t1    0   1   0   0   0
t2    1   0   1   0   0
t3    1   1   0   1   0
t4    1   1   1   0   1
t5    0   1   1   1   0
t6    0   0   1   1   1
t7    0   0   0   1   1
```

$t_0$ anında girişte 1, flip-flop'larda 0 vardır. Saat gelince birinci flip-flop'un çıkışı 1 olur. Ama çıkış belirli bir kapı gecikmesinden sonra değiştiği için, saat kenarı geldiği anda ikinci flip-flop'un girişinde hâlâ eski değer (0) vardır; o yüzden ikinci flip-flop 0'da kalır. Bir saat sonra 1 ikinci flip-flop'a, sonra üçüncüye taşınır. Veri her saatte bir flip-flop ilerler; bu yüzden bu yapıya ötelemeli (shift) ya da seri yazmaç denir.

> **Hocanın vurgusu:** Shift register'ın en önemli mantığı bu kapı gecikmesini kullanmasıdır. Bu tür soruları çözerken değerleri dinamik güncellemeyeceksiniz: her flip-flop saat kenarında bir öncekinin eski değerini alır.

Blok gösteriminde ötelemeli yazmaç bir saat ve bir seri giriş ($S_{in}$, serial in) alır, çıkışı $Q$'dur. Kullanım amacı: seri gelen veri (örneğin 0, 1, 0, 1) 4 saat sonunda flip-flop'ların çıkışlarında paralel olarak hazır olur. Böylece seri gelen bilgi saklanabilir ve paralel olarak başka bir yere aktarılabilir.

Ötelemeli yazmacın fonksiyon tablosu şöyledir: saat yükselen kenarında $S_{in} = 0$ ise içerik sağa ötelenir ve en başa 0 girer ($0\,Q_1 Q_2 Q_3$); $S_{in} = 1$ ise en başa 1 girer. Saat kenarı yoksa eski değerler korunur.

**Soru:** Bu tabloyu satırları birbirinden bağımsız mı yazdık, yani önce 0 sonra 1 girmiş gibi değil mi? **Cevap:** Evet; 0 girerse en öne 0, 1 girerse en öne 1 gelir. Slayttaki diziden de bir saat sonra girişin bir öne taşındığı kontrol edilebilir.

### 6.3 İki 8 bitlik ötelemeli yazmaçla 16 bit saklamak

Tahtadaki örnek (ekrandan, 02:00:00 ve 02:35:00): "8 bitlik SR ama 16 bit saklamak istiyoruz."

Birinci 8 bitlik ötelemeli yazmacın $Q$ çıkışı ikincinin seri girişine bağlanır ve iki yazmacın saatleri ortak verilir (senkron devre). 16 bitlik veri en anlamlı bitten başlanarak sırayla verilirse, en çok ötelenen bitler ikinci yazmaca geçer; sonuçta en anlamlı 8 bit ikinci (sondaki) yazmaçta, en anlamsız 8 bit birinci (ortadaki) yazmaçta durur.

## 7. Paralel yüklemeli ötelemeli yazmaç

### 7.1 Blok ve fonksiyon tablosu

Slayttaki yapı hem paralel yükleme hem öteleme yapabilir (ekrandan, 02:05:00). Girişler: clock, serial_in, 4 bitlik parallel_in ($D_3 D_2 D_1 D_0$) ve $\overline{\text{shift}}/\text{load}$; çıkış 4 bitliktir. İçindeki tutucular kenar tetiklemeli D flip-flop'lardır.

**Soru:** Shift/load ucuna 0 verilirse ne olur? **Cevap:** Bir öğrenci, "shift"in üstünde çizgi (değil) olduğu için 0'da öteleme yapılacağını söyler. Doğrudur: 0 öteleme, 1 yükleme seçer.

Tahtada slayt üzerine doldurulan tablo (ekrandan, 02:10:00):

```text
CLK | S/L | D3 D2 D1 D0 | Sin | Q
 ↑  |  0  |  X  X  X  X |  0  | 0  q3 q2 q1
 ↑  |  0  |  X  X  X  X |  1  | 1  q3 q2 q1
 ↑  |  1  |  a  b  c  d |  X  | a  b  c  d
diğer| X  |  X  X  X  X |  X  | q3 q2 q1 q0
```

Öteleme seçildiğinde paralel veri önemsizdir, yalnız seri giriş kullanılır. Yükleme seçildiğinde seri giriş önemsizdir ve dört bit birden yüklenir. Saat kenarı yoksa içerik korunur.

**Soru:** İlk satırda $0\,q_3 q_2 q_1$ yazdıktan sonra ikinci satırda neden $1\,0\,q_2 q_1$ değil de $1\,q_3 q_2 q_1$ yazıldı? **Cevap:** Satırlar arka arkaya uygulanan işlemler değildir. Yazmaçta $q_3 q_2 q_1 q_0$ dururken hangi işlem seçilirse çıkışın ne olacağını gösterir.

### 7.2 Kapılarla gerçekleme

Hoca, tabloyu flip-flop girişlerine ne bağlanacağı açısından özetler: kontrol ucu $C$ ($\overline{S}/L$) 0 ise ilk flip-flop'un girişine seri giriş, 1 ise paralel verinin ilgili biti $D_i$ bağlanmalıdır. Bu, minterm'lerle şöyle yazılır:

$$D = \bar C \cdot S_{in} + C \cdot D_i$$

Hoca slayttaki kendi notunda bu kısmın karıştığını söyler ve aynı şeyi devre üzerinden yeniden anlatır (ekrandan, 02:15:00). Her bitte iki AND ve bir OR kapısı vardır:

- Kontrol ucu 0 ise sağdaki AND'lere 0 gider ve onlar devre dışı kalır. NOT kapısından geçen 1 soldaki AND'leri açar. Seri giriş 1 ise soldaki AND'in çıkışı 1, OR'un çıkışı 1 olur ve saat kenarında birinci flip-flop'a 1 yüklenir. Diğer bitlerin soldaki AND'leri bir önceki flip-flop'un $Q$'sunu geçirir.
- Kontrol ucu 1 ise NOT'tan sonra 0 olur ve soldaki AND'ler kapanır. Sağdaki AND'ler paralel girişleri geçirir; örneğin paralel giriş 1111 ise her flip-flop'un girişine 1 gelir ve tek bir saat kenarında hepsi birden yüklenir.

Kısacası öteleme seçilirse soldaki AND'ler, yükleme seçilirse sağdaki AND'ler kullanılır.

### 7.3 MUX ve D flip-flop ile gerçekleme

Tahtadaki problem (ekrandan, 02:35:00): "Paralel yüklemeli öteleme yazmacı D-FF ve MUX kullanarak tasarlayınız." Hoca MUX'lu yapıların daha esnek olduğunu söyler.

Önce blok şeması çizilir: 4 bitlik $D$ girişi, $S_{in}$, CLK, $\overline{S}/L$ ve 4 bitlik $Q$ çıkışı. Bazen bir de enable (chip select) ucu olur; bu uç aktif 0 da olabilir. Uygulaması kolay olduğu için çizimlerde çoğunlukla gösterilmez.

Dört bit için alt alta dört D flip-flop çizilir; senkron devre olduğu için saatleri tek bir kaynaktan ortak verilir. Bir öğrenci 4x1 MUX önerir; hoca önce daha küçük MUX'larla çözülüp çözülemeyeceğine bakar.

Hedef tablo (ekrandan, 02:35:00):

```text
C (S/L) | D | Sin | Q
   0    | X |  0  | 0  q3 q2 q1
   0    | X |  1  | 1  q3 q2 q1
   1    | - |  X  | D
   X    | X |  X  | q3 q2 q1 q0   (saat kenarı yok)
```

Yalnız ötelemeli yazmaç bağlantısıyla ($S_{in}$ birinci flip-flop'a, her $Q$ bir sonrakinin $D$'sine) öteleme yapılır ama paralel yükleme yapılamaz. Bu yüzden her flip-flop'un önüne bir 2x1 MUX konur:

- Birinci MUX'un 0 girişine $S_{in}$, 1 girişine $D_3$ bağlanır; çıkışı birinci flip-flop'un $D$'sine gider.
- Sonraki her MUX'un 0 girişine bir önceki flip-flop'un $Q$'su, 1 girişine paralel verinin ilgili biti ($D_2$, $D_1$, $D_0$) bağlanır.
- Bütün MUX'ların seçim uçları birbirine bağlanır ve $\overline{S}/L$'ye gider.

Seçim 0 olunca bütün MUX'lar 0 girişini seçer; yapı birebir ötelemeli yazmaç gibi çalışır. Seçim 1 olunca bütün MUX'lar 1 girişini seçer ve tek bir saat kenarında $D_3 D_2 D_1 D_0$ paralel olarak yüklenir.

**Soru (gayriresmi ödev):** Seçim 1 olduğunda yazmacın bütün bitleri 0 olsun (reset gibi çalışsın) isteniyor. Nasıl yapılır? **Cevap:** Bir öğrenci $D_3, D_2, D_1, D_0$ yerine 0 vermeyi önerir. Hoca doğrular: MUX'ların 1 girişlerine sabit 0 verilirse paralel yükleme bütün bitlere 0 yazar.

Hoca ayrıca 0 seçildiğinde seri yükleme, 1 seçildiğinde $D$'nin değilini yükleyen bir yazmacın da benzer şekilde tasarlanabileceğini söyler.

## 8. Senkron yukarı sayıcı bloğu

### 8.1 Blok ve uçlar

Slayttaki "Synchronous Up Counter" bloğunun uçları (ekrandan, 02:40:00): enable, load, $D_0$–$D_3$, clock girişleri; carry ve $Q_0$–$Q_3$ çıkışları. Slayttaki açıklamalar:

- Enable (senkron): 1 iken sayıcı çalışır, 0 iken değerini korur.
- Load (senkron): load = 1 iken istenen değer sayıcıya yüklenir.
- Carry: sayıcının taştığını ("rolls over") gösterir.
- $D_3 \dots D_0$ ve $Q_3 \dots Q_0$ MSB'den LSB'ye doğru okunur.

Bu blok, sayıcının içinin bilinmesine gerek kalmadan kullanılabilen esnek bir yapıdır: başlangıç ve bitiş ayarlanabilir. Örneğin 5, 6, 7, 8, 9 sayıp tekrar 5'e dönebilir. Başlangıç değeri $D_0$–$D_3$ uçlarından yüklenir; dönüş anında load ucunun 1 yapılması gerekir. 5 için $D_0 D_1 D_2 D_3 = 1\,0\,1\,0$ verilir (ondalık karşılığı 5).

### 8.2 Kullanım örnekleri

**0'dan 15'e sayma:** Enable = 1, $D$ girişleri 0000. 4 bitlik sayıcı 0, 1, 2, ..., 15 diye sayar.

**Soru:** 15'ten sonra ne olur? **Cevap:** Bir öğrencinin söylediği gibi carry set olur. Load sabit 0 bırakılırsa sorun çıkar; carry load'a bağlanırsa taşmada $D = 0000$ yüklenir ve sayıcı 0, 1, 2, ... diye devam eder. En basit kullanım budur.

**5'ten 15'e sayma:** Carry yine load'a bağlanır, $D_0 D_1 D_2 D_3 = 1010$ (5) verilir. Taşmadan sonra sayıcı 5'ten başlar.

**Soru:** Sayıcı 5, 6, 7, 8, 5, 6, 7, 8 diye sayabilir mi, nasıl? **Cevap:** Bir öğrenci carry yerine $Q_3$'ün load'a bağlanmasını önerir. Hoca doğrular: 8 = 1000'dır ve 5–8 aralığında $Q_3$'ün 1 olduğu tek durum budur (ekrandan, 02:45:00). $Q_3$ load'a bağlanır, $D$ girişlerine 5 verilir; sayıcı 5'ten 8'e kadar sayıp başa döner.

**Rastgele bir bitiş değeri:** Örneğin 10'da yeniden yükleme istenirse, 10'un ikilik karşılığı $1010$'un minterm'i load ucuna bağlanır:

$$\text{load} = Q_3\,\bar Q_2\,Q_1\,\bar Q_0$$

Bu ifade kapılarla gerçeklenir, istenirse sadeleştirilebilir. Daha geniş bir sayma aralığı için 8 ya da 10 bitlik bir sayıcı sürümü kullanılabilir.

> **Ek bilgi (derste anlatılmadı):** Slayta göre load senkron olduğu için, load'a bağlanan koşul sağlandığında (örneğin 8 ya da 10) bu değer bir saat periyodu boyunca çıkışta görünür, yükleme bir sonraki saat kenarında olur. Bu yüzden 5–8 örneğinde 8 de sayma dizisine dahildir.

Hoca, sayıcıları algoritmik olarak tasarlamayı bilmenin önemli olduğunu söyler: mikroişlemcilerdeki zamanlayıcılar (timer), gömülü sistemlerdeki watchdog timer ve motor sürmede kullanılan PWM gibi yapıların hepsinde sayıcılar vardır. Bu mimarileri öğrenmek arka planda ne olduğunu gösterir.

## 9. RAM ve ROM'a giriş

### 9.1 RAM

**Soru:** RAM ile ROM arasındaki fark nedir? **Cevap:** Bir öğrenci ROM'a yazılamadığını söyler. RAM'de ise hem okuma hem yazma yapılabilir.

Slayttaki bilgiler (ekrandan, 02:50:00):

- RAM büyük miktarda veri saklamak için yazmaçlardan daha verimlidir (daha ucuza daha fazla veri tutar), ama erişimi yazmaçlardan çok daha yavaştır.
- Okuma ve yazma yapılabilir; adreslenebilir bir bellektir.
- Senkron (saatli) ya da asenkron (saatsiz) olabilir.
- Boyut "(kelime sayısı) x (kelime başına bit)" olarak verilir. Adres $m$ bit, veri $n$ bit ise $2^m \times n$ bitlik RAM'dir.
- Örnek: 5 bit adres ve 8 bit veri, $32 \times 8$ bitlik RAM'dir ($2^5 = 32$).

Blok şemasında data in ($n$), address ($m$), write ve read girişleri ile data out ($n$) çıkışı vardır. Okuma ve yazma için ayrı uçlar olabileceği gibi, shift/load ucundaki gibi tek bir R/$\overline{W}$ ucu da kullanılabilir.

Okumada adres seçilir, write = 0, read = 1 yapılır ve seçilen gözdeki $n$ bitlik veri dışarı aktarılır. Yazmada write = 1, read = 0 yapılır; seçilen adres gözüne dışarıdaki $n$ bitlik veri paralel yüklemeli yazmaçtaki gibi bir anda yüklenir.

### 9.2 Adres seçimi ve dekoder

Adres seçimi dekoderle yapılır. **Soru:** $m$ bitlik adresin hepsi 0 ise dekoder ne verir? **Cevap:** Yalnız 0 numaralı çıkışı (Sel$_0$) 1 yapar; böylece birinci adres gözü seçilir.

Okuma için write = 0 yapılır. Giriş tarafına önceki derste görülen yüksek empedans (Hi-Z) durumunu sağlayan üç durumlu tamponlar (three-state buffer) konmuştur; write = 0 iken bunlar kopuk devre gibi davranır ve girişi ayırarak yazmayı engeller. Read = 1 verilince çıkış tarafındaki tamponlar seçilen gözdeki bitleri data out'a geçirir. Yazmada write = 1 iken paralel gelen veri seçilen satırın gözlerine iletilir. $n$ bit için her satırda $n$ göz vardır; her göz bir biti tutan bir hafıza elemanıdır. Slaytta flip-flop'lar gösterilmemiştir ama seçimin nasıl yapıldığı görülür.

### 9.3 ROM

ROM da RAM'e benzer, ama yazılamaz, yalnız okunur. Bu yüzden write ucu ve veri girişi yoktur; blok şeması çok basitleşir. Slayttaki yapıda (ekrandan, 02:55:00) $a_0 \dots a_{m-1}$ adres bitleri bir $m$-to-$2^m$ dekodere girer; dekoderin Sel$_0 \dots$ Sel$_{2^m - 1}$ çıkışları satırları seçer. Her gözde sabit bir 0/1 değeri saklanır ve sütunların altında çıkış tamponları vardır. RAM'deki yazma kısmı tamamen kaldırılmıştır. Bu yapıya $2^m \times n$ bitlik ROM denir: $m$ adres biti için $2^m$ adres gözü vardır ve her biri $n$ bit tutar.

**Soru:** Dekoderde ve MUX'ta enable bazen aktif 0, bazen aktif 1 oluyor; bunun bir avantajı var mı, yoksa yalnız tasarım tercihi mi? **Cevap:** Duruma göre değişir. Örneğin FPGA benzeri, içinde sınırlı sayıda kapı bulunan bir cihazla (100 AND, 100 OR gibi) tasarım yapılıyorsa, eldeki kapılarla fonksiyonu gerçeklemek için sinyalin değilini ya da kendisini kullanmak gerekebilir. Bu yüzden farklı sürümler ortaya çıkar.

**Soru:** Enerji kesildiğinde hangisinde veri kaybolur? **Cevap:** RAM'de kaybolur. Hoca ayrıca RAM'in yapısından dolayı belirli aralıklarla tazelenmesi (refresh) gerektiğini söyler.

> **Ders sonrası not:** Tazeleme (refresh) gereksinimi büyük olasılıkla yalnız dinamik RAM (DRAM) için geçerlidir; slaytta boyutları verilen statik RAM (SRAM) tazeleme gerektirmez, ama o da enerji kesilince verisini kaybeder.

Şemalarda bir hattın üzerine çekilen eğik çizgi, o hattın tek bir tel değil $n$ bitlik paralel bir veri yolu (bus) olduğunu gösterir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): Seri toplayıcı ardışıl devreyi T-FF kullanarak tasarlayınız.

> **Çözüm (derste verildi):** Elde bilgisi için tek flip-flop yeter; çıkış girişlere ve duruma bağlı olduğundan Mealy makinesi kullanılır. Tam toplayıcı tablosundan yeni elde $Q$ ve toplam $S$, T ters tablosundan ($q \ne Q \Rightarrow T = 1$) $T$ bulunur. Sonuç: $T = \bar x \bar y q + x y \bar q$, $S = q \oplus x \oplus y$. Devre: iki üç girişli AND, bir OR (T girişine), bir üç girişli XOR (S çıkışı).

**Soru 2** (ekrandan, 00:45:00): 1, 2, 3, 4, 1, 2, 3, 4, ... şeklinde sayan senkron ardışıl devreyi JK-FF kullanarak tasarlayınız.

> **Çözüm (derste verildi):** İki flip-flop, durum kodlaması $1 \to 00$, $2 \to 01$, $3 \to 11$, $4 \to 10$. JK ters tablosuyla $J_1 = q_2$, $K_1 = \bar q_2$, $J_2 = \bar q_1$, $K_2 = q_1$. Çıkışlar: $Z_1 = q_1 \bar q_2$, $Z_2 = q_2$, $Z_3 = \overline{q_1 \oplus q_2}$. Durum tablosu ve devre 3. bölümdedir.

**Soru 3** (derste sözlü, 01:09:36): Bu sayıcının 1'den başlaması nasıl sağlanır?

> **Çözüm (derste verildi):** Saat verilmeden önce asenkron set/reset (preset/clear) uçlarıyla iki flip-flop da 0'a çekilir; $00$ durumu 1'i gösterir.

**Soru 4** (derste sözlü, 01:12:58): Sayıcı 2, 3, 4, 5 saysaydı tasarım değişir miydi?

> **Çözüm (derste verildi):** Durumlar ve flip-flop bağlantıları aynı kalır, yalnız $Z$ çıkışları değişir.

**Soru 5** (derste sözlü, 01:14:54): 0, 1, 2, 3, 4, 5 sayıp 0'a dönen sayıcı için kaç flip-flop gerekir?

> **Çözüm (derste verildi):** Altı durum vardır; iki flip-flop dört durum gösterebildiği için üç flip-flop gerekir.

**Soru 6** (derste sözlü, 01:27:51): Bir D flip-flop ile ve bir T flip-flop ile her saatte 0, 1, 0, 1 diye değişen çıkış nasıl elde edilir?

> **Çözüm (derste verildi):** D-FF'de $\bar Q$ çıkışı $D$ girişine bağlanır; T-FF'de $T = 1$ verilir. Her iki durumda çıkış frekansı saat frekansının yarısıdır.

**Soru 7** (ekrandan, 01:45:00; derste sözlü, 01:45:04): Üç D flip-flop'tan oluşan, her birinin $Q$'su bir sonrakinin saatine bağlı, yükselen kenar tetiklemeli asenkron sayıcı hepsi 0'dan başlayınca nasıl sayar? İleri sayması için ne değiştirilmelidir?

> **Çözüm (derste verildi):** 7, 6, 5, ... diye geri sayar. İleri saydırmak için çıkışlar $\bar Q$'dan alınır ya da düşen kenar tetiklemeli flip-flop kullanılır.

**Soru 8** (ekrandan, 02:00:00): 8 bitlik ötelemeli yazmaç var ama 16 bit saklamak isteniyor. Ne yapılır?

> **Çözüm (derste verildi):** İki 8 bitlik ötelemeli yazmaç arka arkaya bağlanır (birincinin $Q$'su ikincinin seri girişine) ve saatleri ortak verilir.

**Soru 9** (ekrandan, 02:35:00): Paralel yüklemeli öteleme yazmacını D-FF ve MUX kullanarak tasarlayınız.

> **Çözüm (derste verildi):** Her D-FF'nin önüne bir 2x1 MUX konur; 0 girişlerine $S_{in}$ ya da bir önceki $Q$, 1 girişlerine $D_3 \dots D_0$ bağlanır; seçim uçları ortaktır ve $\overline{S}/L$'ye gider. Bütün bitleri aynı anda sıfırlamak için 1 girişlerine sabit 0 verilir.

**Soru 10** (ekrandan, 02:45:00): Senkron yukarı sayıcı bloğuyla 5, 6, 7, 8, 5, 6, 7, 8, ... saydırmak için bağlantılar nasıl olmalıdır?

> **Çözüm (derste verildi):** $D$ girişlerine 5 ($D_0 D_1 D_2 D_3 = 1010$) verilir, $Q_3$ load ucuna bağlanır. 10'da yeniden yükleme isteseydik load ucuna $Q_3 \bar Q_2 Q_1 \bar Q_0$ bağlanırdı.

## Dersin Toparlaması

Bu derste ardışıl devre tasarımının adımları iki örnekle uygulandı. Seri toplayıcıda çıkış hem girişlere hem elde durumuna bağlı olduğu için Mealy makinesi ve T flip-flop kullanıldı. 1-2-3-4 sayıcısında girişi olmayan bir Moore makinesi JK flip-flop'larla kuruldu. Her iki örnekte de durum diyagramından doğruluk tablosuna geçildi, flip-flop girişleri ters tablolarla dolduruldu, Karnaugh ile sadeleştirildi ve devre çizildi. Ardından ilk durumun asenkron set/reset ile ayarlanması, flip-flop sayısının durum sayısına bağlı olması ve saatleri farklı kaynaktan beslenen asenkron (frekans bölücü zincir) sayıcılar konuşuldu.

İkinci yarıda yazmaçlar ele alındı: paralel yüklemeli yazmaç, ötelemeli yazmaç ve ikisini birleştiren yapının hem kapılarla hem MUX'larla gerçeklenmesi. Ardından başlangıç ve bitiş değeri ayarlanabilen senkron yukarı sayıcı bloğunun kullanımı ve RAM/ROM'un dekoderle adres seçimine dayanan temel yapısı tanıtıldı. Hoca, bir sonraki derste bu yapıların endüstride nasıl tasarlandığından, PAL, PLA ve programlanabilir ROM gibi programlanabilir lojik cihazlarından bahsedileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
