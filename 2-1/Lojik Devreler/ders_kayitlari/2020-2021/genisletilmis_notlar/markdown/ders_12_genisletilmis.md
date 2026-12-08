# Ders 12 Genişletilmiş Notu: Ardışıl Devre Tasarımı (Sentezi): D ve JK Flip-Floplu Örnekler

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ardışıl devre tasarımı (sentez) ve adımları
- 2. Örnek 1: 1010 dizisini tanıyan devre (D flip-flop)
- 3. Örnek 2: 0'dan 7'ye sayıcı (JK flip-flop)
- 4. Birden fazla girişli devreler
- 5. Örnek 3: Havuz atlama platformu (JK flip-flop)
- 6. Diğer flip-floplar, set/reset uçları ve saat gösterimi
- Örnek Sorular

## 1. Ardışıl devre tasarımı (sentez) ve adımları

Önceki derslerde ardışıl devrelerin analizi görülmüştü: verilen bir devreden durum tablosu ve sadeleştirilmiş durum tablosu çıkarılıyordu. Bu derste ters yönde çalışılır ve ardışıl devrelerin **sentezi**, yani tasarımı ele alınır (ekrandan, 00:05:00). Sentezde önce bir problem verilir. Bu problemin durum diyagramı ve fonksiyonel ifadesi çıkarılır, ardından devre flip-floplar, kapılar ve diğer lojik birimlerle gerçeklenir. Hoca bu yöntemi anlamanın en iyi yolunun farklı türde birkaç soru üzerinden geçmek olduğunu söyledi. Derste görülen dört flip-flop (D, JK, SR, T) ile tasarlanabilecek sorular üzerinde duruldu; aynı yöntem daha büyük çaplı devrelere de uygulanabilir.

Bir problemle karşılaşıldığında ilk dikkat edilmesi gereken şey durum sayısının doğru, yani en az sayıda belirlenmesidir. Durum sayısı, kaç tane saklayıcı (hafıza) elemanı kullanılacağını doğrudan gösterir.

### 1.1 Tasarım adımları

Hoca adımları tahtaya şöyle yazdı (ekrandan, 00:10:00 ve 00:15:00):

- 1. Devrenin ne iş yapacağı, yani fonksiyonu belirlenir.
- 2. Durum tablosu çıkarılır. Durum tablosu doğrudan çıkarılamıyorsa önce durum diyagramı çizilir, tablo bu diyagramdan oluşturulur. Hoca, problemi mantıklı biçimde değerlendirebilmek için önce durum diyagramını çıkarmanın daha iyi olduğunu söyledi.
- 3. Durum sayısından durum değişkeni sayısı belirlenir. Hangi tür flip-flopla tasarım yapılacağı seçilir ve durum kodlaması yapılır.
- 4. Flip-flopların uyarma tablolarından yararlanarak flip-flop girişlerine ait uyarma bilgileri elde edilir ve durum tablosuna eklenir. Böylece çıkış fonksiyonları ($Z$) ve durum saklama birimlerinin girişlerine ait Boole fonksiyonları tablo biçiminde elde edilir. Gerekirse indirgeme işlemi yapılarak fonksiyonlar sadeleştirilir.

Flip-flop türü genellikle soruda verilir ("D flip-floplarıyla", "JK ile", "T ile tasarlayın" gibi). Gerçek hayatta ise hangi tür flip-flop kullanılacaksa gerçekleme ona göre yapılır.

### 1.2 Durum sayısından flip-flop sayısına

İki durum için bir flip-flop, dört durum için iki flip-flop yeterlidir. Genel kural, durum sayısının 2 tabanında logaritmasının bir üst tam sayıya yuvarlanmasıdır:

$$n_{FF} = \lceil \log_2 N \rceil$$

Buradaki $\lceil \cdot \rceil$ işareti tavan (ceiling) fonksiyonudur ve en yakın üst tam sayıyı verir. Örneğin 6 durum için $\log_2 6$ değeri 2 ile 3 arasındadır, tavan fonksiyonu bunu 3'e gönderir. $\log_2 4 = 2$ ve $\log_2 8 = 3$ olurdu. Üç flip-flop toplam 8 durumu temsil eder; 6 durumluk bir devrede bunların 6'sı kullanılır.

> **Ders sonrası not:** Hoca "1 ile 8 arasında durum varsa 3 flip-flop yeterli olur" dedi. 3 flip-flop bu aralığın tamamı için yeterlidir, ama en az sayı olarak 3 flip-flop yalnız 5–8 durum için gerekir; 3–4 durum için 2, 2 durum için 1 flip-flop yeter. Bu, yukarıdaki $\lceil \log_2 N \rceil$ kuralından çıkar.

## 2. Örnek 1: 1010 dizisini tanıyan devre (D flip-flop)

### 2.1 Problem

Soru tahtaya şöyle yazıldı (ekrandan, 00:20:00): Girişi $X$, çıkışı $Z$ ile ifade edilen bir ardışıl devrenin girişine 1010 dizisi geldiğinde çıkışı 1 yapan, aksi durumda çıkışı 0 yapan ardışıl devreyi D flip-flopları kullanarak gerçekleyiniz.

Devre bir kutu olarak düşünülür: soldan $X$ girişinden bir veri akışı (stream) gelir, sağda $Z$ çıkışı vardır. Bitler sırayla gelir. İlk gelen bit $t$ anında geliyorsa sonrakiler $t+1$, $t+2$, $t+3$ anlarında gelir. Tahtada örnek bir akış olarak $1001010$ yazıldı; bu akışın son dört biti 1010 olduğu için son bit geldiğinde çıkış $Z=1$ olur (ekrandan, 00:20:00).

### 2.2 Durum diyagramı

Oklar üzerine $X/Z$ biçiminde, önce giriş sonra çıkış yazılır.

- $d_0$: İlk 1'in beklendiği durum. 0 gelirse $0/0$ ile kendi üzerine kapanır. 1 gelirse $1/0$ ile $d_1$'e geçilir.
- $d_1$: Bir 1 gelmiş, şimdi 0 bekleniyor. Yine 1 gelirse $1/0$ ile kendi üzerine kapanır, çünkü son gelen 1 yeni dizinin başı olabilir. 0 gelirse $0/0$ ile $d_2$'ye geçilir.
- $d_2$: 10 gelmiş. 1 gelirse $1/0$ ile $d_3$'e geçilir. Bir 0 daha gelirse dizinin şekli bozulmuştur; tekrar 1 beklemek gerekir, bu yüzden $0/0$ ile $d_0$'a dönülür.
- $d_3$: 101 gelmiş. 0 gelirse 1010 tamamlanır, çıkış 1 olur: $0/1$ ile $d_0$'a dönülür ve yeni bir 1010 dizisi beklenir. 1 gelirse düzen bozulmuştur ama elde bir 1 vardır; $1/0$ ile $d_1$'e geçilir.

Hoca $d_3$'te 1 gelirse nereye gidileceğini sınıfa sordu; cevap $d_1$ oldu, çünkü gelen 1 aranan dizinin ilk biti olarak kullanılabilir.

> **Hocanın vurgusu:** Herhangi bir durumdayken bütün giriş uyaranlarına karşı geçişler modellenmelidir. Her durumdan hem 0 hem 1 girişi için bir ok bulunmalı, eksik çıkış bırakılmamalıdır.

> **Ek bilgi (derste anlatılmadı):** Bu tasarımda çıkış, durumla birlikte girişe de bağlıdır ($d_3$'te $X=0$ gelince $Z=1$). Bu tür devrelere Mealy tipi denir. Ayrıca $d_3$'ten 0 ile $d_0$'a dönüldüğü için örtüşen diziler (örneğin $101010$ içindeki ikinci 1010) sayılmaz. Örtüşmeli tanıma istenirse bu geçiş $d_2$'ye yönlendirilir.

### 2.3 Durum tablosu

Durum diyagramı tabloya dökülür. Burası analizde yapılanın tersidir. Şimdiki durum küçük $y$, bir sonraki durum büyük $Y$ ile gösterilir. Bir sonraki durumlar ve çıkışlar $X=0$ ve $X=1$ için ikiye ayrılır (ekrandan, 00:25:00):

| Şimdiki durum $y$ | $Y$ ($X=0$) | $Y$ ($X=1$) | $Z$ ($X=0$) | $Z$ ($X=1$) |
|---|---|---|---|---|
| $d_0$ | $d_0$ | $d_1$ | 0 | 0 |
| $d_1$ | $d_2$ | $d_1$ | 0 | 0 |
| $d_2$ | $d_0$ | $d_3$ | 0 | 0 |
| $d_3$ | $d_0$ | $d_1$ | 1 | 0 |

Çıkış yalnız tek bir durumda 1 olur: $d_3$'teyken 0 gelip $d_0$'a geçildiğinde.

### 2.4 Flip-flop sayısı ve durum kodlaması

Dört durum vardır ($d_0$–$d_3$), $\log_2 4 = 2$ olduğundan iki flip-flop yeterlidir. Yüksek anlamlı flip-flopun çıkışı $Q_1$ (MSB), düşük anlamlı flip-flopun çıkışı $Q_0$ (LSB) olarak planlanır. Kodlama indise göre yapılır: $d_0 = 00$, $d_1 = 01$, $d_2 = 10$, $d_3 = 11$. Farklı kodlar vermek de mümkündür, ama hoca indise göre kodlamanın kafa karışıklığını önlediğini söyledi.

Tablo genişletilirken her durum, girişin 0 ve 1 olduğu iki satıra açılır. $Q_1$, $Q_0$ ve $X$'e göre toplam 8 satır oluşur; yani artık üç değişkenli lojik fonksiyonlarla çalışılır. Bir sonraki durumlar $Q_1^+$ ve $Q_0^+$ olarak yazılır. $Q$ şimdiki ($t$ anındaki) durum, $Q^+$ ise bir saat darbesi sonraki ($t+1$ anındaki) durumdur.

### 2.5 D flip-flop uyarma tablosu

D flip-flopun tek girişi vardır, çıkışları $Q$ ve $\overline{Q}$'dur. Şimdiki ve bir sonraki durum biliniyorsa girişe ne uygulandığı bulunabilir (ekrandan, 00:45:00):

| $Q \to Q^+$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| $D$ | 0 | 1 | 1 | 0 |

Örneğin şimdiki durum 0, bir sonraki de 0 ise saat darbesi geldiğinde durum korunmuştur; D flip-flopun özelliğinden girişe 0 uygulanmış olmalıdır. 0'dan 1'e geçilmişse girişe 1 uygulanmıştır. Kısacası D flip-flopta $D = Q^+$'dır.

### 2.6 Genişletilmiş durum tablosu

Her flip-flop için yalnız kendi sütunlarına bakılır: $FF_1$ için $Q_1 \to Q_1^+$, $FF_0$ için $Q_0 \to Q_0^+$. Hoca iki flip-flopu yan yana doldurdu, isteyen önce $FF_1$'i sonra $FF_0$'ı doldurabilir (ekrandan, 00:45:00):

| Simgesel | $Q_1$ | $Q_0$ | $X$ | $Q_1^+$ | $Q_0^+$ | $D_1$ | $D_0$ | $Z$ |
|---|---|---|---|---|---|---|---|---|
| $d_0$ | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 |
| $d_0$ | 0 | 0 | 1 | 0 | 1 | 0 | 1 | 0 |
| $d_1$ | 0 | 1 | 0 | 1 | 0 | 1 | 0 | 0 |
| $d_1$ | 0 | 1 | 1 | 0 | 1 | 0 | 1 | 0 |
| $d_2$ | 1 | 0 | 0 | 0 | 0 | 0 | 0 | 0 |
| $d_2$ | 1 | 0 | 1 | 1 | 1 | 1 | 1 | 0 |
| $d_3$ | 1 | 1 | 0 | 0 | 0 | 0 | 0 | 1 |
| $d_3$ | 1 | 1 | 1 | 0 | 1 | 0 | 1 | 0 |

Böylece $D_1$, $D_0$ ve $Z$ fonksiyonları $Q_1$, $Q_0$, $X$'e bağlı olarak elde edilmiş olur. Üç fonksiyon Karnaugh haritalarıyla indirgenir.

### 2.7 Karnaugh haritaları

Haritalarda sütunlar $Q_1 Q_0 = 00, 01, 11, 10$, satırlar $X = 0, 1$'dir (ekrandan, 00:50:00).

$D_1$ için:

| $X \backslash Q_1Q_0$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 0 | 1 | 0 | 0 |
| 1 | 0 | 0 | 0 | 1 |

İki 1 birbirine komşu değildir, indirgeme yapılamaz. İki terim ayrı ayrı yazılır:

$$D_1 = \overline{Q_1}\, Q_0\, \overline{X} + X\, Q_1\, \overline{Q_0}$$

$D_0$ için $X=0$ satırı tamamen 0, $X=1$ satırı tamamen 1'dir. En büyük komşuluk tüm satırdır:

$$D_0 = X$$

$Z$ için yalnız $Q_1Q_0 = 11$, $X = 0$ hücresi 1'dir:

$$Z = \overline{X}\, Q_1\, Q_0$$

### 2.8 Devre

İki D flip-flop kullanılır: düşük anlamlı biti tutan $D_0$-FF (LSB) ve yüksek anlamlı biti tutan $D_1$-FF (MSB). İkisinin saat girişleri ortak saate (CLK) bağlanır. $FF_1$'in çıkışları $Q_1$, $\overline{Q_1}$; $FF_0$'ın çıkışları $Q_0$, $\overline{Q_0}$'dır (ekrandan, 00:55:00).

- $D_1$ girişi: İki adet üç girişli VE kapısı kullanılır. Birincisine $\overline{Q_1}$, $Q_0$ ve $\overline{X}$ ($X$ bir DEĞİL kapısından geçirilerek), ikincisine $X$, $Q_1$ ve $\overline{Q_0}$ bağlanır. İki VE çıkışı bir VEYA kapısında toplanır ve $D_1$'e girer.
- $D_0$ girişi: Doğrudan $X$ girişi bağlanır.
- $Z$ çıkışı: $\overline{X}$, $Q_1$ ve $Q_0$ üç girişli bir VE kapısına verilir.

> **Hocanın vurgusu:** Devre karmaşıklaştıkça kablolama karışır. Bunun yerine flip-flopları çizip kapı girişlerine gelen sinyalleri yazmak yeterlidir; örneğin üç girişli VE kapısının girişlerine $\overline{Q_1}$, $Q_0$, $\overline{X}$ yazılır, $D_0$ girişinin yanına yalnız $X$ yazılır. Çıkış kısmı genellikle doğrudan $Q$'lardan alındığı için kolayca gösterilebilir.

### 2.9 Arada gelen soru

**Soru:** $D_0$ girişine $\overline{X}\,\overline{Q}$ gibi bir ifade yazılabilir mi? **Cevap:** Hayır. Tablodan $D_0 = X$ çıktığı için $D_0$ girişine yalnız $X$ girer.

Aynı konuşmada hoca, lojik dersinde $X + Y$ gibi bir yazımın aritmetik toplam olarak değil, VEYA işlemi olarak yorumlanması gerektiğini; lojik ifadelerin şekil olarak kapılarla da gösterilebileceğini söyledi.

## 3. Örnek 2: 0'dan 7'ye sayıcı (JK flip-flop)

### 3.1 Problem ve durum diyagramı

İkinci soruda giriş yoktur ($X$ girişi olmayan bir devre). 0'dan 7'ye sayan bir sayıcı tasarlanır. Durumlar bu kez $d_0$ yerine doğrudan rakamlarla (0, 1, ..., 7) da gösterilebilir. Diyagram 0'dan 7'ye bir halkadır ve 7'den sonra tekrar 0'a dönülür (ekrandan, 01:15:00). Ayrı bir çıkış da yoktur. Devre her saat darbesinin yükselen kenarında bir sonraki duruma geçer; $t$, $t+1$, ... ilerledikçe 0'dan başlayıp 7'ye kadar sayar. Devre geçmiş durum bilgisini taşır: örneğin 6'dan 7'ye geçerken 6'da olunduğu bilinir.

Problem "7'den sonra başa dönmeyin, 7'de kilitlenin" deseydi 7'den yine 7'ye bir geçiş çizilir ve devre buna göre planlanırdı.

8 durum olduğu için 3 flip-flop gerekir. Flip-flop türü JK olarak seçildi (ekrandan, 01:15:00).

### 3.2 Durum tablosu

Şimdiki durum en az 3 bitle kodlanır: en ağırlıklı bit $Q_2$, sonra $Q_1$ ve $Q_0$. Giriş olmadığı için $X$ sütunu yoktur; giriş olsaydı $X$'in değişimi de ayrıca incelenirdi. İngilizce kaynaklarda şimdiki duruma "current state", bir sonraki duruma "next state" denir. Bir sonraki durum $Q_2^+ Q_1^+ Q_0^+$ (ya da $Y_2 Y_1 Y_0$) ile gösterilir (ekrandan, 01:20:00).

Her flip-flopun iki girişi vardır: $FF_2$ için $J_2 K_2$, $FF_1$ için $J_1 K_1$, $FF_0$ için $J_0 K_0$. Çıkış olmadığı için yalnız girişler düşünülür.

### 3.3 JK flip-flop uyarma tablosu

JK flip-flopta şimdiki ve bir sonraki durum bilindiğinde $J$ ve $K$'nin alması gereken değerler uyarma tablosundan bulunur (ekrandan, 01:30:00):

| $Q \to Q^+$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| $JK$ | $0\phi$ | $1\phi$ | $\phi 0$ | $\phi 1$ |

- 0'dan 0'a geçilmişse $JK$ ya $00$ ya $01$ olmuştur, bu yüzden $0\phi$ yazılır.
- 0'dan 1'e geçilmişse $JK$ ya $10$ ya $11$ olmuştur: $1\phi$.
- 1'den 1'e geçilmişse $JK$ ya $00$ ya $10$ olmuştur: $\phi 0$.
- 1'den 0'a geçilmişse $JK$ ya $01$ ya $11$ olmuştur: $\phi 1$.

Burada $\phi$, o girişin 0 ya da 1 olmasının fark etmediğini gösterir. Devre sentezinde bu uyarma tabloları kullanılır.

### 3.4 Uyarma değerlerinin doldurulması

Her flip-flop için yalnız kendi biti incelenir: önce $Q_2 \to Q_2^+$, sonra $Q_1 \to Q_1^+$, sonra $Q_0 \to Q_0^+$. Hoca $J_1 K_1$ sütununu sınıfla birlikte, öğrencilere sırayla sorarak doldurdu. Bir öğrenci, hocanın 1'den 0'a geçişte yanlış yazdığı değeri fark etti ve doğrusunun $\phi 1$ olduğunu söyledi; hoca tabloyu düzeltti. Tamamlanmış tablo (ekrandan, 01:35:00 ve 01:40:00):

| Durum | $Q_2Q_1Q_0$ | $Q_2^+Q_1^+Q_0^+$ | $J_2K_2$ | $J_1K_1$ | $J_0K_0$ |
|---|---|---|---|---|---|
| 0 | 000 | 001 | $0\phi$ | $0\phi$ | $1\phi$ |
| 1 | 001 | 010 | $0\phi$ | $1\phi$ | $\phi 1$ |
| 2 | 010 | 011 | $0\phi$ | $\phi 0$ | $1\phi$ |
| 3 | 011 | 100 | $1\phi$ | $\phi 1$ | $\phi 1$ |
| 4 | 100 | 101 | $\phi 0$ | $0\phi$ | $1\phi$ |
| 5 | 101 | 110 | $\phi 0$ | $1\phi$ | $\phi 1$ |
| 6 | 110 | 111 | $\phi 0$ | $\phi 0$ | $1\phi$ |
| 7 | 111 | 000 | $\phi 1$ | $\phi 1$ | $\phi 1$ |

Şimdiki durumdan sonrakine geçişte bitlerin nasıl değiştiğine dikkat edilir: örneğin $011 \to 100$ geçişinde üç bit de değişir.

### 3.5 Karnaugh haritaları

Altı fonksiyon vardır: $J_2$, $K_2$, $J_1$, $K_1$, $J_0$, $K_0$. Her biri için $Q_2, Q_1, Q_0$'a göre bir harita kurulur. Haritalarda sütunlar $Q_2 Q_1 = 00, 01, 11, 10$, satırlar $Q_0 = 0, 1$'dir (ekrandan, 01:45:00).

$J_2$ için:

| $Q_0 \backslash Q_2Q_1$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 0 | 0 | 0 | $\phi$ | $\phi$ |
| 1 | 0 | 1 | $\phi$ | $\phi$ |

Tek 1 ($Q_2Q_1Q_0 = 011$) ile yanındaki $\phi$ bir ikili grup oluşturur: $J_2 = Q_1 Q_0$. Benzer şekilde $K_2 = Q_1 Q_0$ çıkar.

$J_1$ için 1'ler $Q_0 = 1$ satırındadır ($001$ ve $101$), bu satırın kalanı $\phi$'dir. Satırın tamamı alınır: $J_1 = Q_0$. Aynı şekilde $K_1 = Q_0$.

$J_0$ ve $K_0$ sütunlarında hiç 0 yoktur, yalnız 1 ve $\phi$ vardır. Hepsini 1 yapmak en mantıklısıdır: $J_0 = 1$, $K_0 = 1$.

Sonuç:

$$J_2 = K_2 = Q_1 Q_0, \qquad J_1 = K_1 = Q_0, \qquad J_0 = K_0 = 1$$

Hoca $J_2$, $K_2$ ve $J_1$'i tahtada gösterdi, diğer haritaları öğrencilerin kendilerinin yapmasını istedi ve sonuçları verdi. Sonuçlar tablo üzerinden python ile doğrulandı.

### 3.6 Bütün $\phi$'ler 1 yapılmalı mı?

**Soru:** $J_2$ haritasında neden bütün $\phi$'ler alınmadı da yalnız 1 ile komşu olan bir tanesi alındı? Dört $\phi$ ayrıca bir kare olarak alınamaz mı? **Cevap:** Alınabilir, ama o zaman fonksiyon $J_2 = Q_1 Q_0 + Q_2$ olur (ekrandan, 01:45:00). Amaç indirgemedir; $Q_2$ terimini eklemek devreye bir kapı girişi daha ekler, yani maliyeti artırır. 1'i kapsayan en büyük komşuluk alındıktan sonra kalan $\phi$'leri 0 saymak daha avantajlıdır. Kural, bütün $\phi$'leri 1 yapmak değil, 1'leri kapsayacak en büyük komşuluğu bulmaktır.

### 3.7 Devre

Üç JK flip-flop çizilir: $JK_2$ (MSB), $JK_1$ ve $JK_0$ (LSB). Saat girişleri ortak bir hattan saate bağlanır; hoca bunu her seferinde çizmek yerine saat olduğunu belirtmenin yeterli olduğunu söyledi (ekrandan, 01:45:00).

- $J_2$ ve $K_2$: $Q_1$ ile $Q_0$ bir VE kapısına verilir, çıkışı hem $J_2$'ye hem $K_2$'ye bağlanır.
- $J_1$ ve $K_1$: İkisine de $Q_0$ bağlanır.
- $J_0$ ve $K_0$: İkisi de lojik 1'e (5 V) bağlanır.

Bu devreye her saat darbesi verildiğinde sayı değeri 1 artar. Her flip-flopun çıkışına bir LED bağlanırsa $t$ anında ($000$) hiçbiri yanmaz. $t+1$'de ($001$) LSB'deki LED yanar. $t+2$'de ($010$) LSB sönüp ortadaki yanar. $t+3$'te ($011$) iki LED birden yanar. Flip-flop çıkışları devrenin hangi durumda olduğunu gösterir; $Q_2$ en ağırlıklı bittir. Devreyi kontrol etmenin yolu çıkışlara LED ya da lojik analizör bağlayıp durumu izlemektir.

> **Ek bilgi (derste anlatılmadı):** $J = K = 1$ olan bir JK flip-flop her saat darbesinde çıkışını tersine çevirir (T flip-flop gibi davranır). Bu yüzden $FF_0$ her darbede, $FF_1$ yalnız $Q_0 = 1$ iken, $FF_2$ yalnız $Q_1 Q_0 = 1$ iken tersine döner. Bu yapı senkron ikilik yukarı sayıcının bilinen biçimidir.

## 4. Birden fazla girişli devreler

Bir sonraki soruya geçmeden önce bir öğrenci, şimdiye kadar hep tek $X$ girişi olduğunu, birden fazla girişli durumların nasıl ele alınacağını sordu.

**Soru:** İki giriş ($X$ ve $Y$) olursa durum tablosu nasıl yazılır? **Cevap:** Her durum için $XY = 00, 01, 10, 11$ kombinasyonlarının hepsi ayrı ayrı incelenir. Tek girişte bir sonraki durumlar $X=0$ ve $X=1$ için ikiye ayrılıyordu; iki girişte dörde ayrılır. Örneğin dört durumlu bir devrede toplam 16 satır oluşur. Durum diyagramında da bir durumdan çıkan ok sayısı artar: iki giriş için her durumdan 4, üç giriş için 8 geçiş yazılmalıdır.

**Soru:** Tek bir $X$ girişi var ve bu $X$, $Y$ ve $Z$ adlı iki sinyalin VE ya da VEYA kapısıyla birleştirilmesinden elde ediliyorsa devre $Y$ ve $Z$'ye göre mi incelenir? **Cevap:** Yalnız $X$'e göre incelenir. $Y$ ve $Z$ devreye doğrudan girmez, yalnız $X$'i etkiler; $X$ onların değerine göre 0 ya da 1 olur. Devrenin girişi $X$'tir.

## 5. Örnek 3: Havuz atlama platformu (JK flip-flop)

### 5.1 Problem

Bir havuzun kenarında bir atlama platformu vardır. Platform toplam 3 kişi taşıyabilir. Dördüncü kişi geldiğinde platform aşağı doğru açılır, üzerindekilerin hepsi havuza düşer ve platform eski konumuna döner. Platformun girişinde, giren kişileri sayan bir sensör olduğu düşünülür. Lojik probleme dönüştürüldüğünde:

- Giriş $P$: $P=0$ ise platforma giren kişi yoktur, kişi sayısı değişmez. $P=1$ ise platforma bir kişi eklenmiştir (ekrandan, 02:10:00).
- Çıkış $Z$: $Z=0$ ise platform normal durumdadır. $Z=1$ ise platform açılıp üzerindekileri boşaltır.

Devre JK flip-floplarıyla çizilecektir. Yani arka arkaya dört kez $P=1$ olduğunda platform boşaltılır.

> **Ders sonrası not:** Hoca problemi tanımlarken bir yerde "devrenin girişi de $Z$ olsun" dedi; bağlamdan $Z$'nin devrenin çıkışı olduğu açıktır.

### 5.2 Durum diyagramı

Durumlar platformdaki kişi sayısıdır: 0 kişi, 1 kişi, 2 kişi, 3 kişi. Oklar üzerine $P/Z$ yazılır ve kodlama $0 = 00$, $1 = 01$, $2 = 10$, $3 = 11$ olarak yapılır (ekrandan, 02:10:00 ve 02:15:00).

- Her durumda $P=0$ gelirse $0/0$ ile kendi üzerine kapanılır. Hoca, devrenin bütün girişlere göre davranışını yazmak için bu kendi üzerine kapanmaların gerekli olduğunu belirtti.
- 0, 1 ve 2 durumlarında $P=1$ gelirse $1/0$ ile bir sonraki duruma geçilir; platform açılmaz.
- 3 durumunda $P=1$ gelirse dördüncü kişi gelmiştir: $1/1$ ile platform açılır ve 0 durumuna dönülür. Platformdaki dört kişi gitmiş, yeni kişiler bekleniyordur.

Durum sayısı 4 olduğu için 2 JK flip-flop kullanılır.

### 5.3 Durum tablosu ve uyarma değerleri

JK uyarma tablosu ($00 \to 0\phi$, $01 \to 1\phi$, $11 \to \phi 0$, $10 \to \phi 1$) kullanılarak tablo doldurulur (ekrandan, 02:15:00 ve 02:20:00):

| Durum | $Q_1Q_0$ | $P$ | $Q_1^+Q_0^+$ | $J_1K_1$ | $J_0K_0$ | $Z$ |
|---|---|---|---|---|---|---|
| 0 | 00 | 0 | 00 | $0\phi$ | $0\phi$ | 0 |
| 0 | 00 | 1 | 01 | $0\phi$ | $1\phi$ | 0 |
| 1 | 01 | 0 | 01 | $0\phi$ | $\phi 0$ | 0 |
| 1 | 01 | 1 | 10 | $1\phi$ | $\phi 1$ | 0 |
| 2 | 10 | 0 | 10 | $\phi 0$ | $0\phi$ | 0 |
| 2 | 10 | 1 | 11 | $\phi 0$ | $1\phi$ | 0 |
| 3 | 11 | 0 | 11 | $\phi 0$ | $\phi 0$ | 0 |
| 3 | 11 | 1 | 00 | $\phi 1$ | $\phi 1$ | 1 |

> **Hocanın vurgusu:** Tabloları yaparken satırlar düzgün tutulmalı, $0$ ile $\phi$ birbirinden ayrışmalıdır. $\phi$ yerine $0$ yazılırsa devrenin yapısı tamamen değişir, çünkü devre sadeleştirilemez. Karışmaması için $\phi$ yerine $X$ de yazılabilir. <!-- BELİRSİZ: altyazıda "fi yerine k yı da yazabilirsiniz" geçiyor; harfin X olduğu bağlamdan tahmin edildi. -->

### 5.4 Çıkış fonksiyonu

Bir öğrenci $Z$ sütununun da tabloya yazılması gerektiğini hatırlattı. $Z$ yalnız bir satırda 1'dir: $Q_1 Q_0 = 11$ ve $P = 1$. Diğer bütün satırlarda 0 olduğu için Karnaugh haritasına gerek yoktur; o satırın değişkenleri VE'lenir (ekrandan, 02:20:00):

$$Z = Q_1\, Q_0\, P$$

### 5.5 Giriş fonksiyonları

$J_1$ haritası sütunlarda $Q_1Q_0$, satırlarda $P$ ile kurulur. $Q_1Q_0 = 00$ sütununda iki değer de 0, $01$ sütununda $P=0$ için 0, $P=1$ için 1'dir. $Q_1 = 1$ olan sütunlarda bütün değerler $\phi$'dir. Hoca burada da bütün $\phi$'leri 1 yapmak gerekmediğini, 1'leri kapsayan en büyük komşuluğun bulunacağını hatırlattı. Sınıftan gelen cevapla:

$$J_1 = P\, Q_0$$

Hoca kalan sonuçları doğrudan verdi (ekrandan, 02:25:00):

$$K_1 = P\, Q_0, \qquad J_0 = K_0 = P$$

Bu sonuçlar tablo üzerinden python ile doğrulandı.

### 5.6 Devre

İki JK flip-flop ($JK_1$ ve $JK_0$) kullanılır (ekrandan, 02:25:00):

- $J_1$ ve $K_1$ aynı olduğu için birbirine bağlanır (kısa devre edilir) ve bir VE kapısının çıkışına bağlanır. VE kapısının bir girişi $P$, diğeri $Q_0$'dır.
- $J_0$ ve $K_0$ birbirine bağlanır ve doğrudan $P$'ye bağlanır.
- $Z$ çıkışı: $Q_1$, $Q_0$ ve $P$ üç girişli bir VE kapısına verilir.

Bu, bir girişli ve bir çıkışlı bir devredir. Hoca girişe $X$ ya da $P$ denmesinin önemli olmadığını, önemli olanın tabloları düzgün oluşturmak olduğunu söyledi.

> **Hocanın vurgusu:** Bu tür sorularda en önemli kısım, problemin doğru anlaşılıp durum diyagramının doğru kurgulanmasıdır. Ardından uyarma tablolarını iyi bilmek, JK tablolarını dikkatle doldurmak ve Karnaugh haritalarını olabildiğince indirgenmiş biçimde kurmak gelir.

## 6. Diğer flip-floplar, set/reset uçları ve saat gösterimi

**Soru:** D ve JK dışında hangi flip-floplar kullanılabilir? **Cevap:** D ve JK dışında SR ve T flip-flopları vardır. Bunlarla tasarım da aynı yöntemle yapılır; tek fark ilgili flip-flopun uyarma tablosunun kullanılmasıdır. Bu tablolar flip-flop konusunda görülmüştü.

**Soru:** Bütün flip-floplarda ayrıca set ve reset diye bir uç var mı? **Cevap:** Evet. Reset ucuna 1 verilirse çıkış doğrudan 0'lanır, set ucuna 1 verilirse çıkış 1'lenir. Bu uçlar çıkışı dışarıdan müdahaleyle, o anki girişlere ve duruma bakmadan değiştirir. Başlangıç (initial) durumlarını kurmak için bu uçlara ihtiyaç duyulur (ekrandan, 02:25:00).

**Soru:** Saat bağlantılarını ayrıntılı çizmek gerekir mi? **Cevap:** Gerekmez. Flip-flopların yanına CLK yazmak yeterlidir. Bu, bütün flip-flopların ortak bir saat yolundan beslendiğini, yani devrenin senkron hale getirildiğini anlatır.

> **Ek bilgi (derste anlatılmadı):** T flip-flopun uyarma tablosu $QQ^+ = 00, 01, 11, 10$ için $T = 0, 1, 0, 1$'dir; yani durum değişecekse $T=1$ olur. SR flip-flopun uyarma tablosu ise $00 \to 0\phi$, $01 \to 10$, $11 \to \phi 0$, $10 \to 01$ biçimindedir ($S=R=1$ yasaklı giriş olduğu için).

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): Girişi $X$, çıkışı $Z$ ile ifade edilen bir ardışıl devrenin girişine 1010 dizisi geldiğinde çıkışı "1", aksi durumda çıkışı "0" yapan ardışıl devreyi D flip-flopları kullanarak gerçekleyiniz.

> **Çözüm:** Dört durum ($d_0$: 1 bekleniyor, $d_1$: 1 geldi, $d_2$: 10 geldi, $d_3$: 101 geldi), iki D flip-flop, kodlama $d_i$'nin indisi. Geçişler: $d_0$: $0/0 \to d_0$, $1/0 \to d_1$; $d_1$: $0/0 \to d_2$, $1/0 \to d_1$; $d_2$: $0/0 \to d_0$, $1/0 \to d_3$; $d_3$: $0/1 \to d_0$, $1/0 \to d_1$. Karnaugh haritalarından $D_1 = \overline{Q_1} Q_0 \overline{X} + X Q_1 \overline{Q_0}$, $D_0 = X$, $Z = \overline{X} Q_1 Q_0$ (ekrandan, 00:50:00). Tahtadaki $1001010$ akışı için çıkış yalnız son bitte 1 olur (python ile doğrulandı). Ayrıntılar Bölüm 2'dedir.

**Soru 2** (derste sözlü, 01:11:14; ekrandan, 01:15:00): Girişi ve ayrı çıkışı olmayan, her saat darbesinde 0'dan 7'ye sayan ve 7'den sonra 0'a dönen sayıcıyı JK flip-floplarıyla tasarlayınız.

> **Çözüm:** 8 durum, 3 JK flip-flop. Uyarma tablosu ve Karnaugh haritalarından $J_2 = K_2 = Q_1 Q_0$, $J_1 = K_1 = Q_0$, $J_0 = K_0 = 1$ (ekrandan, 01:45:00). Ayrıntılar Bölüm 3'tedir.

**Soru 3** (derste sözlü, 02:04:47; ekrandan, 02:10:00): Bir havuzun atlama platformu 3 kişi taşıyabilmektedir. Dördüncü kişi geldiğinde platform açılır, üzerindekiler havuza düşer ve platform başlangıç durumuna döner. Platforma giren kişiyi gösteren sensör girişi $P$ ($P=1$: bir kişi girdi), platform durumunu gösteren çıkış $Z$ ($Z=1$: platform açılıyor) olsun. Devreyi JK flip-floplarıyla çiziniz.

> **Çözüm:** Durumlar platformdaki kişi sayısı (0–3), 2 JK flip-flop. $P=0$ iken durum korunur, $P=1$ iken bir sonraki duruma geçilir; 3 durumunda $P=1$ gelirse $Z=1$ ve 0 durumuna dönülür. Sonuç: $J_1 = K_1 = P Q_0$, $J_0 = K_0 = P$, $Z = Q_1 Q_0 P$ (ekrandan, 02:25:00). Ayrıntılar Bölüm 5'tedir.

## Dersin Toparlaması

Bu derste ardışıl devre analizinin tersi olan sentez işlendi. Yöntem her örnekte aynıdır: problem anlaşılır ve durum diyagramı kurulur, durum sayısından $\lceil \log_2 N \rceil$ kuralıyla flip-flop sayısı bulunur, durumlar ikilik olarak kodlanır, seçilen flip-flopun uyarma tablosuyla her flip-flopun giriş değerleri tabloya eklenir, giriş ve çıkış fonksiyonları Karnaugh haritalarıyla indirgenir ve devre çizilir. D flip-flopta giriş fonksiyonu doğrudan sonraki durum sütunu olduğundan iş kolaydır. JK flip-flopta $\phi$ değerleri haritada serbestlik sağlar, ama yalnız 1'leri kapsayan en büyük komşuluk alınmalıdır; gereksiz $\phi$ grupları maliyeti artırır.

Üç örnekte üç farklı yapı görüldü: girişli ve çıkışlı bir dizi tanıyıcı (D flip-flop), girişsiz ve çıkışsız bir sayıcı (JK flip-flop) ve gerçek hayattan alınmış bir girişli, çıkışlı kontrol problemi (JK flip-flop). Hoca, bu tür sorularda en önemli kısmın problemin doğru kurgulanıp durum diyagramının doğru çizilmesi olduğunu vurguladı. SR ve T flip-floplarıyla tasarımın da aynı yöntemle, yalnız uyarma tablosu değiştirilerek yapılacağı belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
