# Ders 3 Genişletilmiş Notu: Ardışıl Devre Tasarımı (Mealy ve Moore), Sayıcılar ve Yazmaçlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ardışıl Lojik Devrelere Dönüş
- 2. Mealy ve Moore Makineleri
- 3. Örnek: T Flip-Flop ile Seri Toplayıcı (Mealy)
- 4. Örnek: JK Flip-Flop ile 1-2-3-4 Sayan Senkron Sayıcı (Moore)
- 5. İlk Durum Sorunu ve İlklendirme
- 6. Asenkron (Ripple) Sayıcılar
- 7. Yazmaçlar: Paralel Yüklemeli ve Kaydırmalı
- 8. Paralel Erişimli Kaydırmalı Yazmaç
- 9. D Flip-Flop ve MUX ile Paralel Yüklemeli Ötelemeli Yazmaç
- 10. Yükleme Uçlu Senkron Yukarı Sayıcı
- 11. Örnek Sorular

## 1. Ardışıl Lojik Devrelere Dönüş

Önceki derslerde kombinasyonel devre tasarımı yapılmış ve ardışıl (sequential) lojik devrelere giriş yapılmıştı. Ardışıl devredeki tek fark, kombinasyonel lojiğe ek olarak depolama elemanlarının kullanılmasıdır. Devreye dışarıdan bir giriş ve depolama elemanından gelen bir giriş girer; bunlardan bir çıkış üretilir ve oluşan durum bir sonraki işlem için içeri geri beslenir. Hoca bunu bir "loopback" ya da "feedback" olarak düşünmeyi önerdi. Depolama elemanları flip-flop'lardır.

Hoca ardışıl devreye örnek olarak iki uygulama verdi. Birincisi hız ayarlama devresidir: kullanıcı bir hız ayarlar, çıkışta oluşan hız durumu girişe yansıtılır. İkincisi, mikrodenetleyicilerin içindeki zamanlayıcı (timer) ve sayıcı devreleridir. Bunlara çoğu zaman giriş bile verilmez; her saat işaretinde çıkış kendiliğinden 1, 2, 3, 4 diye artar.

Konular, dersin takip ettiği Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabının ardışıl devreler bölümünden de çalışılabilir (ekrandan, 00:10:00). Bir önceki derste flip-flop'ların düz tanım bağıntıları görülmüş, uygulama kısmı bu derse kalmıştı. Bu derste en çok JK, T ve D flip-flop'ları kullanılacak.

## 2. Mealy ve Moore Makineleri

Ardışıl devrede bir durum bir sonraki duruma geri beslendiği için durumlarla çalışırız; bu da akla durum diyagramlarını (state machine) getirir. İki tür durum makinesi vardır:

- **Mealy makinesi:** Çıkış hem girişe hem de duruma bağlıdır. Geçiş okunun üstüne "giriş/çıkış" biçiminde yazılır.
- **Moore makinesi:** Çıkış yalnız duruma bağlıdır. Çıkış, durumun içine yazılır.

Hoca tanımı derste bir kez yanlış söyleyip ("çıkış sadece girişe bağlıysa") hemen düzeltti: durum makinelerinde sınıflandırma "duruma bağlılık" üzerinden yapılır; çıkış yalnız duruma bağlıysa Moore'dur.

Kaç flip-flop gerektiği durum sayısından bulunur: $n$ durum için $\lceil \log_2 n \rceil$ flip-flop yeter.

**Soru:** Bir öğrenci, Mealy ile Moore arasındaki farkı daha önce yalnız gösterim farkı olarak gördüklerini söyledi. **Cevap:** Hoca, derste iki makine için de birer örnek çözüleceğini ve farkın bu örneklerde görüleceğini söyledi: seri toplayıcı Mealy, sayıcı ise Moore makinesiyle tasarlanacak.

## 3. Örnek: T Flip-Flop ile Seri Toplayıcı (Mealy)

### 3.1 Seri toplayıcı nedir?

Soru, seri toplayıcı ardışıl devresini T flip-flop kullanarak tasarlamaktır. Seri toplayıcıya sürekli $X$ ve $Y$ bitleri gelir ve devre bir $S$ (toplam) çıktısı üretir. Önce $X$'in ve $Y$'nin 0. bitleri girer, $S$'nin 0. biti çıkar; sonra 1. bitler girer, $S$'nin 1. biti çıkar. Bitler bir dizi halinde art arda beslenir, toplam da çıkışta seri olarak art arda görülür. Tam toplayıcıda (full adder) olduğu gibi iki bitin toplamından bir elde biti de çıkabilir; seri toplayıcıda bu elde kutunun içinde saklanıp bir sonraki bit toplamasına geri beslenir (ekrandan, 00:20:00).

### 3.2 Durum ve flip-flop sayısı

Hoca, depolama elemanının hangi bilgiyi tutması gerektiğini sordu. Geri beslenen bilgi eldedir; o halde durumlar elde üzerinden tanımlanır. Toplama sonrasında ya elde vardır ya yoktur; iki durum vardır. İki durum $\log_2 2 = 1$ flip-flop ile tutulur (ekrandan, 00:20:00).

Toplamada girişler kullanılır ve geri beslenen elde (durum) da kullanılır; yani çıkış hem girişe hem duruma bağlıdır. Bu nedenle Mealy makinesi seçilir.

### 3.3 Durum diyagramı

İki durum tanımlandı: "son işlemde elde yok" (durum 0) ve "son işlemde elde var" (durum 1). Okların üstüne $xy/S$ yazılır. Burada $C_{in}$ (giriş eldesi) mevcut durumu, $C_{out}$ (çıkış eldesi) sonraki durumu temsil eder.

- Durum 0'da (elde yok):
  - $00/0$: toplam 0, elde oluşmaz, durum 0'da kalır.
  - $01/1$ ve $10/1$: toplam 1, elde yok, durum 0'da kalır. $x$ ile $y$'nin yer değiştirmesi sonucu değiştirmez.
  - $11/0$: toplam 0, elde 1 oluşur, durum 1'e geçilir.
- Durum 1'de (elde var):
  - $01/0$ ve $10/0$: $1 + 0 + 1$ toplamı 0 ve elde 1 verir, durum 1'de kalır.
  - $11/1$: $1 + 1 + 1$ toplamı 1 ve elde 1 verir, durum 1'de kalır.
  - $00/1$: toplam 1 olur, elde kalmaz, durum 0'a döner.

Üç değişken ($x$, $y$, elde) olduğu için toplam $2^3 = 8$ bağlantı çizilir (ekrandan, 00:30:00).

### 3.4 Doğruluk tablosu ve T girişi

Tabloda $x$, $y$ ve önceki elde durumu küçük $q$ ile, sonraki elde durumu büyük $Q$ ile gösterilir. Çıktılar $Q$, $S$ ve T flip-flop'un girişine uygulanacak $T$'dir. Amaç iki fonksiyon bulmaktır: $T = f_1(x, y, q)$ ve $S = f_2(x, y, q)$ (ekrandan, 00:30:00).

T flip-flop'un düz tanım bağıntısı: $T = 0$ ise $Q = q$ (durum korunur), $T = 1$ ise $Q = \bar{q}$ (durum değişir, toggle). Tasarımda bunun tersi gerekir: önceki durumdan sonraki duruma geçmek için $T$ ne olmalıdır? Bu ters tanım bağıntısıdır (ekrandan, 00:40:00):

| $q$ | $Q$ | $T$ |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Durum aynı kalmışsa $T = 0$, değişmişse $T = 1$ verilmiştir. $Q$ ve $S$ sütunları durum diyagramından, $T$ sütunu da bu ters tanım tablosundan doldurulur (ekrandan, 00:35:00):

| $x$ | $y$ | $q$ | $Q$ | $S$ | $T$ |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 |
| 0 | 0 | 1 | 0 | 1 | 1 |
| 0 | 1 | 0 | 0 | 1 | 0 |
| 0 | 1 | 1 | 1 | 0 | 0 |
| 1 | 0 | 0 | 0 | 1 | 0 |
| 1 | 0 | 1 | 1 | 0 | 0 |
| 1 | 1 | 0 | 1 | 0 | 1 |
| 1 | 1 | 1 | 1 | 1 | 0 |

Hoca, bu tablonun aslında tam toplayıcı tablosu olduğunu, yalnız $C_{in}$ ve $C_{out}$'un önceki ve sonraki durum olarak yorumlandığını belirtti.

### 3.5 Karnaugh haritaları ve devre

$T$ haritasında yalnız iki hücre 1'dir: $q = 0, xy = 11$ ve $q = 1, xy = 00$ (ekrandan, 00:40:00). Bu iki hücre komşu olmadığından gruplama yapılamaz:

$$T = x\,y\,\bar{q} + \bar{x}\,\bar{y}\,q$$

$S$ haritasında 1'ler $q = 0$ satırında $xy = 01, 10$; $q = 1$ satırında $xy = 00, 11$ hücrelerindedir. Çapraz dizilen 1'ler XOR ile yazılır:

$$S = x \oplus y \oplus q$$

Devre çizimi: T flip-flop'un bir $T$ girişi, bir $Q$ ve bir $\bar{Q}$ çıkışı vardır. $x$, $y$ ve $\bar{Q}$ bir AND kapısına girer. $x$ ve $y$ birer NOT kapısından geçirilip $Q$ ile birlikte ikinci AND kapısına girer. İki AND çıkışı bir OR kapısında birleşir ve $T$ girişine gider; böylece çıkış girişe geri beslenmiş olur. $S$ için $x$, $y$ ve $Q$ bir XOR kapısına sokulur.

Hoca özetle adımları tekrarladı: durum sayısından flip-flop sayısını bul, durum diyagramını çiz, diyagramdan doğruluk tablosunu kur, ters tanım bağıntısıyla flip-flop girişini doldur, Karnaugh haritasıyla fonksiyonları sadeleştir.

## 4. Örnek: JK Flip-Flop ile 1-2-3-4 Sayan Senkron Sayıcı (Moore)

### 4.1 Problem ve makine türü

Soru: 1, 2, 3, 4, 1, 2, 3, 4, 1, ... şeklinde sayan senkron ardışıl devreyi JK flip-flop kullanarak tasarlayınız (ekrandan, 01:20:00).

Sayıcıda dış giriş yoktur. Toplayıcıda çıkış $X$ ve $Y$'ye göre belirleniyordu; burada devre yalnız kendi durumunu geri besleyerek artar. Çıkış girişe bağlı değil, yalnız duruma bağlıdır; bu yüzden Moore makinesi kullanılır.

**Soru (hocadan):** Bu iş kaç flip-flop ile yapılır? **Cevap:** 4 durum vardır (1, 2, 3, 4), $\log_2 4 = 2$ flip-flop yeter (ekrandan, 00:50:00).

### 4.2 Durum diyagramı ve kodlama

Moore makinesinde her durumun içine üstte çıkış (sayı), altta durumun ikili kodu yazılır. Geçişler 1→2→3→4→1 biçimindedir. Hoca durumları Karnaugh haritasında işi kolaylaştırsın diye Gray sırasıyla kodladı (ekrandan, 00:50:00):

| Sayı | Durum $q_1 q_2$ |
|---|---|
| 1 | 00 |
| 2 | 01 |
| 3 | 11 |
| 4 | 10 |

Hoca, istenirse durumların sırayla (00, 01, 10, 11) da kodlanabileceğini söyledi. Ayrıca sayıcının başka sayıları saymasının (örneğin 5, 6, 7, 8) yalnız durumların içindeki çıkış etiketini değiştireceğini, durumlarla ilişkili olmadığını belirtti; çıkış, durum kodundan ayrı bir eşlemedir.

### 4.3 JK flip-flop'un ters tanım bağıntısı

JK flip-flop saatle çalışır; saat kenarı yoksa çıkış değişmez ve önceki durum korunur. Düz tanım tablosu (ekrandan, 01:20:00):

| $J$ | $K$ | $Q$ |
|---|---|---|
| 0 | 0 | $q$ |
| 0 | 1 | 0 |
| 1 | 0 | 1 |
| 1 | 1 | $\bar{q}$ |

Ters tanım bağıntısı bu tablodan çıkarılır (ekrandan, 01:00:00):

| $q$ | $Q$ | $J$ | $K$ |
|---|---|---|---|
| 0 | 0 | 0 | x |
| 0 | 1 | 1 | x |
| 1 | 0 | x | 1 |
| 1 | 1 | x | 0 |

Örneğin $q = 0 \to Q = 0$ geçişi iki yolla sağlanır: $JK = 00$ (durumu koru) ya da $JK = 01$ (sıfırla). İkisinde de $J = 0$'dır ve $K$ ne olursa olsun sonuç aynıdır; Karnaugh mantığıyla $J = 0$, $K = x$ (don't care) yazılır.

**Soru:** Bir öğrenci $q = 0$, $Q = 1$ satırının nasıl çıktığını tekrar sordu. **Cevap:** Tabloda $Q$'yu 1 yapan iki durum vardır: $JK = 10$ doğrudan 1 verir; $JK = 11$ ise $\bar{q}$ verir ve $q = 0$ olduğundan yine 1 olur. İkisinde de $J = 1$'dir, $K$ 0 da olsa 1 de olsa iş görür; bu yüzden $J = 1$, $K = x$ yazılır.

> **Hocanın vurgusu:** Ters tanım bağıntılarını ezberlemenize gerek yok; kendiniz çıkarabilirsiniz. Önemli olan JK'nın nasıl çalıştığını anlamaktır.

### 4.4 Durum tablosu ve flip-flop girişleri

Girdi olmadığı için tabloya giriş sütunu yazılmaz; yalnız önceki durum $q_1 q_2$ ve sonraki durum $Q_1 Q_2$ yazılır. Her flip-flop'un $J$ ve $K$ girişleri ile çıkış bitleri de tabloya eklenir. Çıkış 4'ü (100) gösterebilmek için 3 bit gerekir; çıkış $Z_1 Z_2 Z_3$ olur ve $Z_3$ en düşük anlamlı bittir. Sayılar 0, 1, 2, 3 olsaydı 2 bit yeterdi; 4 sayısı üçüncü haneyi zorunlu kılıyor.

Tablonun son hali (ekrandan, 01:10:00 ve 01:35:00):

| $q_1 q_2$ | $Q_1 Q_2$ | $J_1$ | $K_1$ | $J_2$ | $K_2$ | $Z_1 Z_2 Z_3$ | Sayı |
|---|---|---|---|---|---|---|---|
| 00 | 01 | 0 | x | 1 | x | 001 | 1 |
| 01 | 11 | 1 | x | x | 0 | 010 | 2 |
| 10 | 00 | x | 1 | 0 | x | 100 | 4 |
| 11 | 10 | x | 0 | x | 1 | 011 | 3 |

$J_1$ için $q_1 q_2$ haritası: $q_1 = 0$ satırında $q_2 = 0$ iken 0, $q_2 = 1$ iken 1; $q_1 = 1$ satırı don't care. Sonuç $J_1 = q_2$. Hoca bir an sonraki durum sütununa ($Q_1$) bakarak harita doldurmaya başladı, hatayı fark edip geri döndü: girişler önceki duruma göre ifade edilir. Aynı yolla (ekrandan, 01:10:00):

$$J_1 = q_2, \quad K_1 = \bar{q}_2, \quad J_2 = \bar{q}_1, \quad K_2 = q_1$$

### 4.5 Çıkışlar ve derste yapılan düzeltme

Hoca aradan önce çıkış sütununu her satırın *sonraki* durumunun sayısına göre doldurdu ve çıkış ifadelerini buna göre yazdı. Aradan sonra cevap anahtarıyla karşılaştırınca bunun hatalı olduğunu söyledi: Moore makinesinde çıkış, satırdaki mevcut durumun temsil ettiği sayıdır. Durum 00 iken çıkış 1, 01 iken 2, 10 iken 4, 11 iken 3 olmalıdır. Düzeltilmiş ifadeler (ekrandan, 01:35:00):

$$Z_1 = q_1\,\bar{q}_2$$

$$Z_2 = \bar{q}_1 q_2 + q_1 q_2 = q_2$$

$$Z_3 = \bar{q}_1\bar{q}_2 + q_1 q_2 = q_1 \odot q_2$$

Bu ifadeler ve flip-flop girişleri python ile bütün durumlar için kontrol edildi; tablo ile tutarlıdır.

> **Ders sonrası not:** Aradan önce yazılan çıkış ifadeleri (sonraki duruma göre doldurulan tablodan çıkanlar) geçersizdir; geçerli olanlar yukarıdaki düzeltilmiş ifadelerdir.

**Soru:** Bir öğrenci, durumlar Gray sırasıyla değil de düz (00, 01, 10, 11) kodlansaydı JK girişlerinin farklı çıkıp çıkmayacağını sordu. **Cevap:** Çıkabilirdi; uygulanacak JK değerleri ve durumlar değişirdi. Tasarımın kalıbı benzer kalır ama hangi girişin nereye besleneceği, hangi değillerin kullanılacağı değişebilir.

### 4.6 Devre

İki JK flip-flop çizilir. Senkron devre olduğu için iki flip-flop'un saatleri mutlaka aynı kaynaktan gelir.

> **Hocanın vurgusu:** En kritik nokta saatlerin aynı olmasıdır. Senkron devre yaptığımız için işlemlerin aynı anda yürümesi gerekir.

Bağlantılar: $J_1$'e ikinci flip-flop'un $Q$'su, $K_1$'e ikinci flip-flop'un $\bar{Q}$'su; $J_2$'ye birinci flip-flop'un $\bar{Q}$'su, $K_2$'ye birinci flip-flop'un $Q$'su bağlanır. $Z$ çıkışları flip-flop çıkışları üzerinde kapı işlemleriyle elde edilir; örneğin $Z_2$ doğrudan ikinci flip-flop'un $Q$'sundan alınır (ekrandan, 01:35:00).

## 5. İlk Durum Sorunu ve İlklendirme

Hoca aradan sonra bir soru sordu: sayıcı 1, 2, 3, 4 yerine 0, 1, 2, 3, 4, 5, 0, 1, ... diye saysaydı tasarım nasıl değişirdi?

Öğrencilerden gelen cevaplar doğruydu: 6 durum vardır, 3 flip-flop kullanılır ve dışarıda kalan durumlara (6 ve 7) don't care verilir. Hoca bunlara ek olarak dışarıda kalan durumların bu tasarımda daha kritik olduğunu söyledi. Flip-flop'lara ilk enerji verildiğinde içlerinde hangi değerin tutulduğu bilinmez. Şans eseri ilk değer 6 olursa sayıcı 6'dan saymaya başlar ve nasıl bir çıkış üreteceği belirsizdir.

Çözüm, saymaya başlamadan flip-flop'ları ilklendirmektir. JK flip-flop'ta $J$, $K$ ve saat uçlarına ek olarak set ve reset uçları vardır; bu uçlarla flip-flop'un içine 1 ya da 0 önceden yazılabilir. Bütün flip-flop'lar 0'dan başlatılırsa sayıcı 00'dan başlar ve düzgün sayar. <!-- BELİRSİZ: Hoca set/reset uçlarına art arda verilecek değer dizisini (00, 01, 11 ve 00, 10, 11 gibi) anlatırken altyazı karışık; hangi dizinin 1, hangisinin 0 ile ilklendirdiği net değil. -->

> **Ek bilgi (derste anlatılmadı):** Flip-flop'lardaki set/reset (preset/clear) uçları genelde asenkron ve aktif-sıfırdır; saat kenarını beklemeden çıkışı 1 ya da 0'a zorlar. Normal çalışmada bu uçlar pasif seviyede (çoğunlukla 1) tutulur.

Hoca ayrıca "senkron" adının nereden geldiğini açıkladı: bütün devre tek bir saati paylaşır ve saatin yükselen kenarıyla bütün flip-flop'lar aynı anda bir adım ilerler.

> **Ders sonrası not:** Hoca bu açıklamaya "şu anki yaptığımız sayıcı bir asenkron sayıcı oldu" diye başladı, hemen ardından da "ripple counter senkron bir sayıcı oluyor" dedi. Bağlamdan ikisinin de dil sürçmesi olduğu anlaşılıyor: ortak saatli JK sayıcı senkron, ripple sayıcı asenkrondur. Hoca açıklamanın devamında bu anlamda konuştu.

## 6. Asenkron (Ripple) Sayıcılar

### 6.1 Senkron ve asenkron farkı

Senkron sayıcıda bütün saatler ortaktır. Asenkron sayıcıda ise bir ya da birkaç flip-flop'un saati başka yerlerden beslenebilir; bütün sistem aynı kare dalgayı kullanmaz.

### 6.2 Bitlerin değişim hızı

0'dan 7'ye sayan bir sayıcının bitleri ($Z_3 Z_2 Z_1$) yazıldığında (ekrandan, 01:45:00):

| Sayı | $Z_3$ | $Z_2$ | $Z_1$ |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 1 | 0 | 0 | 1 |
| 2 | 0 | 1 | 0 |
| 3 | 0 | 1 | 1 |
| 4 | 1 | 0 | 0 |
| 5 | 1 | 0 | 1 |
| 6 | 1 | 1 | 0 |
| 7 | 1 | 1 | 1 |

$Z_1$ her adımda kendini toggle eder, $Z_2$ iki adımda bir, $Z_3$ dört adımda bir değişir. $Z_1$'in değişim sıklığı 4 Hz ise $Z_2$ 2 Hz'de, $Z_3$ 1 Hz'de değişir (ekrandan, 01:45:00). Bu gözlem şu fikri doğurur: dışarıdan gelen saat bir flip-flop'u sürer, onun çıkışı da bir sonrakinin saati olur.

### 6.3 Tek bitlik sayıcı: D, T ve JK ile

Önce yalnız $Z_1$ yapılır: D flip-flop ile 0, 1, 0, 1 sayan bir devre. D flip-flop'un çalışması basittir: saat kenarında çıkış girişe eşit olur.

**Soru (hocadan):** Hangi çıkışı girişe bağlarsak devre 0101 diye sayar? **Cevap (bir öğrenci):** $\bar{Q}$'yu $D$'ye bağlamak. Flip-flop'ta başlangıçta ne olduğu bilinmez; diyelim 1 var. $\bar{Q} = 0$ olduğundan $D = 0$'dır; bir sonraki kenarda $Q = 0$, $\bar{Q} = 1$ olur ve bu 1 tekrar $D$'ye gelir. Böylece $Q$ her kenarda 1, 0, 1, 0 diye, $\bar{Q}$ de 0, 1, 0, 1 diye değişir (ekrandan, 01:45:00).

Hoca aynı sonucun ters tanım bağıntısından da çıkarılabileceğini gösterdi. Eski durum 0 iken yeni durum 1 olmalıdır, bunun için $D = 1$; eski durum 1 iken yeni durum 0 olmalıdır, bunun için $D = 0$. Yani $D = \bar{q}$.

Aynı yapı T flip-flop ile kurulursa ters tanım bağıntısında 0→1 ve 1→0 geçişleri için $T = 1$ gerekir; $T$ ucu sabit 1'e bağlanır. JK flip-flop ile 0→1 için $J = 1, K = x$; 1→0 için $J = x, K = 1$ gerekir; $J$ ve $K$ ikisi birden 1'e bağlanır.

### 6.4 Frekans bölme

**Soru (hocadan):** $\bar{Q}$'su $D$'ye bağlı flip-flop'un saatine 16 Hz'lik bir sinyal verilirse çıkış kaç Hz olur? Bir öğrenci 16 Hz dedi. **Cevap:** Birinci yükselen kenarda içerideki 0 yerine 1 gelir, bu değer bir sonraki yükselen kenara kadar korunur; sonraki kenarda 0'a düşer ve yine bir sonraki kenara kadar öyle kalır. Çıkışın bir periyodu iki saat periyodu sürer; frekans yarıya, 8 Hz'e düşer (ekrandan, 01:55:00).

### 6.5 0-7 arası sayan asenkron sayıcı (D flip-flop)

Soru: 0-7 arası sayacak asenkron sayıcıyı D flip-flop kullanarak tasarlayınız (ekrandan, 01:55:00). Birinci flip-flop'un çıkışı ikinci flip-flop'un saatine bağlanır; ikincinin girişi artık 8 Hz olduğundan çıkışı 4 Hz'e düşer. İkincinin çıkışı da üçüncünün saatine bağlanır. Her flip-flop'ta $\bar{Q}$, kendi $D$'sine geri beslenir. Çıkışlar her flip-flop'un $Q$'sundan alınır: $Z_1$ birincinin, $Z_2$ ikincinin, $Z_3$ üçüncünün $Q$'su. (Bir öğrenci, son çıkışın da $Q$'dan alınması gerektiğini hatırlattı; hoca düzeltti.)

Dalga şekli analizi (ekrandan, 02:00:00): $Z_1$ saatin her yükselen kenarında durum değiştirir. $Z_2$, $Z_1$'in yükselen kenarlarında değişir; $Z_3$ de $Z_2$'nin yükselen kenarlarında değişir. Ardışık aralıklarda değerler okunduğunda önce 111 (7), sonra 011 (6) görülür: devre aşağı doğru sayar.

Bu davranış, flip-flop'lar 000'dan başlatılıp yükselen kenarda tetiklenerek ve $Q$'lar bir sonraki saate verilerek python ile benzetildi: çıkış dizisi 7, 6, 5, 4, 3, 2, 1, 0, 7 oldu. Aynı benzetimde $\bar{Q}$'lar okununca 0, 1, 2, ..., 7; düşen kenarla tetiklemede 1, 2, 3, ..., 7, 0 elde edildi.

**Soru (hocadan):** Bu devreyi ileri doğru sayan hale nasıl getiririz? Öğrencilerden gelen ve hocanın onayladığı cevaplar:

- Burada ilklendirme yönü değiştirmez: devre 0 yerine örneğin 5'ten başlasa da yine geriye doğru sayar.
- Çıkışları $\bar{Q}$'lardan okumak: bu durumda devre yukarı sayar (ekrandan, 02:00:00).
- Hocanın eklediği ikinci çözüm: yükselen kenar yerine düşen kenarda tetiklenen flip-flop'lar kullanmak. Düşen kenar dalga şeklinde hoca 0-0-0'dan sonra sırasıyla 1-0-0, 0-1-0, 1-1-0 değerlerini okudu ($Z_1 Z_2 Z_3$ sırasıyla, yani 1, 2, 3); devre yukarı sayar.

Hoca toparlarken şunu vurguladı: senkron devre tasarımı Moore ve Mealy makineleriyle yapıldı; asenkron devrede ise saatlere bağlanan işaretler aynı kaynaktan ve aynı frekanstan gelmez.

## 7. Yazmaçlar: Paralel Yüklemeli ve Kaydırmalı

### 7.1 Neden yazmaç?

D ya da JK flip-flop tek bitlik hafıza sağlar. Gerçek dünyada hiçbir şey tek bit üzerinden işlem yapmaz; işlemciler 64 bitliktir ve daha geniş olanları da üretilmektedir. Bilgiyi çok bitli tutmak ve işlemleri çok bitli yazmaçlar üzerinde yapmak gerekir. Mikroişlemcide işlerin hızlı yapılması için yazmaç kullanmak iyidir; zaten ALU (aritmetik lojik birim) yazmaçlar üzerinden çalışır.

### 7.2 Paralel yüklemeli yazmaç

Dört D flip-flop alt alta dizilir, saatlerinin hepsi aynı yere bağlanır ve girişlerine $D(0)$, $D(1)$, $D(2)$, $D(3)$ verilir. Saatin yükselen kenarında girişler aynı anda çıkışa ($Q(0)..Q(3)$) aktarılır ve bilgi yazmaçta saklanmış olur (ekrandan, 02:05:00). Slayttaki tanıma göre yazmaç, bir veri yolunu (bus) tutmak için kullanılan flip-flop topluluğudur. Blok olarak gösterildiğinde girişleri $D_3..D_0$, çıkışları $Q_3..Q_0$ ve bir saat ucu vardır.

**Soru:** Bu yazmaç senkron mudur? **Cevap:** Evet; bütün flip-flop'lar aynı saati paylaşır.

### 7.3 Kaydırmalı yazmaç (shift register)

Kaydırmalı yazmaçta flip-flop'lar yan yana, seri bağlanır: birinin $Q$'su bir sonrakinin $D$'sine girer. Hoca bunu dirençlerin seri bağlanmasına benzetti. Blok gösteriminde bir saat ve bir seri giriş ($S_{in}$, serial in) vardır. Veri aynı anda değil, seri toplayıcıdaki gibi her saat adımında bir bit olarak gelir. Saatler yine ortaktır (ekrandan, 02:10:00).

Slayttaki örnekte flip-flop'lar başta 0'a ilklendirilmiştir ve $S_{in}$ dizisi uygulanır (ekrandan, 02:10:00):

| Zaman | $S_{in}$ | $Q_1$ | $Q_2$ | $Q_3$ | $Q_4 = Q$ |
|---|---|---|---|---|---|
| $t_0$ | 1 | 0 | 0 | 0 | 0 |
| $t_1$ | 0 | 1 | 0 | 0 | 0 |
| $t_2$ | 1 | 0 | 1 | 0 | 0 |
| $t_3$ | 1 | 1 | 0 | 1 | 0 |
| $t_4$ | 1 | 1 | 1 | 0 | 1 |
| $t_5$ | 0 | 1 | 1 | 1 | 0 |

Saat kenarında birinci flip-flop girişteki 1'i çıkışa aktarır ($Q_1 = 1$). Aynı kenarda ikinci flip-flop da örnekleme yapar, ama birincinin yeni çıkışı henüz ona ulaşmamıştır, çünkü bir kapı gecikmesi vardır; ikinci flip-flop'un girişinde hâlâ eski 0 bulunur. Bir saat sonra 1 artık $Q_2$'ye geçer. Böylece her saat kenarında bütün bitler bir sağa kayar.

**Soru:** Kapı gecikmeleri flip-flop'lar arasında farklı olabilir mi? **Cevap:** Olabilir de olmayabilir de; en kötü durum düşünülerek devam edilir.

Kaydırmalı yazmaç seri gelen veriyi paralelleştirir: 4 saat sonra bilgi $Q$'ların üzerinde bulunur ve paralel olarak alınıp depolanabilir ya da bir işlemde kullanılabilir. En son gelen bit en anlamlı biti, ilk gelen bit en az anlamlı biti gösterir. 4 bitlik yükleme 4 saat periyodu, $n$ bitlik yükleme $n$ saat periyodu sürer. Karşılaştırma: paralel yazmaç girişleri paralel olarak yükler; kaydırmalı yazmaç seri veriyi paralelleştirir.

### 7.4 Kaydırmalı yazmaçları art arda bağlama

8 bitlik kaydırmalı yazmaçlardan 16 bitlik bir kaydırmalı yazmaç yapmak için iki 8 bitlik yazmaç seri bağlanır: birincinin çıkışı ikincinin seri girişine gider, saatler ortak tutulur. Bir yazmaç en anlamlı 8 biti, diğeri en az anlamlı 8 biti tutar. Kaydırmalı yazmacın mantığında zaten seri bağlama olduğu için bu kolaydır; 4 bitlik yazmacın 4 flip-flop'tan oluşması gibi, 10 bitlik için 10 flip-flop art arda bağlanır.

## 8. Paralel Erişimli Kaydırmalı Yazmaç

Toplama ve çıkarmayı aynı yapının yapması gibi, burada da istendiğinde paralel yükleme, istendiğinde kaydırma yapan bir yazmaç tasarlanır. Blok gösteriminde girişler: clock, serial_in, 4 bitlik parallel_in ve $\overline{\text{shift}}/\text{load}$ seçim ucu; çıkış 4 bitliktir (ekrandan, 02:15:00).

Seçim ucunda "shift"in üstünde çizgi olduğundan shift aktif sıfırdır: uç 0 iken kaydırma, 1 iken paralel yükleme yapılır (ekrandan, 02:20:00).

Doğruluk tablosu (ekrandan, 02:20:00), mevcut değer $q_3 q_2 q_1 q_0$ olmak üzere:

| Saat | $\overline{S}/L$ | $SI$ | Paralel giriş | Sonraki çıkış |
|---|---|---|---|---|
| ↑ | 0 | 0 | - | $0\,q_3\,q_2\,q_1$ |
| ↑ | 0 | 1 | - | $1\,q_3\,q_2\,q_1$ |
| ↑ | 1 | x | $a\,b\,c\,d$ | $a\,b\,c\,d$ |
| diğer | - | - | - | $q_3\,q_2\,q_1\,q_0$ |

Kaydırmada $q_0$ dışarı atılır, seri girişteki bit en başa girer. Yüklemede paralel girişteki değer aynen taşınır. Saat kenarı yoksa önceki durum korunur.

Her flip-flop'un girişi, seçim ucu $C = \overline{S}/L$ olmak üzere minterimlerle şöyle yazılır:

$$D_i = \bar{C}\cdot SI + C \cdot DI$$

Slayttaki devrede (ekrandan, 02:15:00) seri giriş ve $\bar{C}$ bir AND kapısına, $C$ ve ilgili paralel giriş $DI$ ikinci AND kapısına girer; iki AND çıkışı bir OR kapısında toplanır ve flip-flop'un $D$'sine gider. İlk flip-flop'ta $SI$ dışarıdan gelen seri giriştir; ikinci flip-flop'tan itibaren $SI$, bir önceki flip-flop'un çıkışıdır.

## 9. D Flip-Flop ve MUX ile Paralel Yüklemeli Ötelemeli Yazmaç

Soru: 4 bitlik paralel yüklemeli ötelemeli yazmacı D flip-flop ve MUX ile tasarlayınız (ekrandan, 02:30:00). Soruda bit sayısı verilmediği için hoca 4 bit olarak ekledi.

Gerekenler: bir kontrol ucu ($C = \overline{S}/L$), bir saat girişi, dört paralel giriş ($D_3, D_2, D_1, D_0$) ve bir seri giriş ($S_{in}$). 4 bitlik yazmaç için 4 D flip-flop kesin gerekir.

Bir öğrenci 4 adet 2x1 MUX kullanılmasını ve hepsine aynı seçim ucunun verilmesini önerdi; hoca bu öneriyle devam etti. Her flip-flop'un önüne bir 2x1 MUX konur, çünkü o flip-flop'a hangi kaynaktan değer geleceği seçilmelidir. 2x1 MUX'un iki girişi ve bir seçim ucu vardır. Bütün seçim uçları birbirine bağlanıp $\overline{S}/L$'ye verilir (ekrandan, 02:35:00):

- $C = 0$ (kaydırma): MUX'lar 0 girişlerini seçer. $S_{in}$ ilk MUX'un 0 girişine bağlanır, MUX çıkışı flip-flop'un $D$'sine gider. Her flip-flop'un $Q$'su bir sonraki MUX'un 0 girişine bağlanır; böylece kaydırma zinciri kurulur.
- $C = 1$ (paralel yükleme): MUX'lar 1 girişlerini seçer. $D_3$, $D_2$, $D_1$, $D_0$ sırasıyla dört MUX'un 1 girişlerine bağlanır.
- Saat: senkron devre olduğu için bütün flip-flop'ların saatleri tek bir kaynaktan beslenir.

**Soru (hocadan):** $C = 1$ olduğunda yükleme yapmasın da çıkışı sıfırlasın istersek ne yaparız? **Cevap:** MUX'ların 1 girişlerinin hepsi 0'a bağlanır. Bu durumda $C = 1$ olunca yazmaç paralel olarak sıfırlanır; bu bir resetleme gibi kullanılabilir (ekrandan, 02:35:00).

Hoca MUX kullanmanın avantajını da belirtti: 2x1 yerine 4x1 ya da daha büyük MUX seçilirse flip-flop'a bağlanabilecek kaynak sayısı artar. MUX'lu yapılar daha genel ve daha kullanışlıdır.

## 10. Yükleme Uçlu Senkron Yukarı Sayıcı

Daha önce Moore makinesiyle tasarlanan senkron yukarı sayıcı bir inşa bloğu olarak gösterilebilir (ekrandan, 02:50:00). Blok 4 bitlik olduğundan 0'dan 15'e kadar sayabilir; aynı mantıkla 5, 6 bitlik sayıcılar kurulabilir. Uçları:

- **clock:** senkron olduğu için saat ucu vardır.
- **enable:** 1 iken sayıcı çalışır, 0 iken değerini korur (slayt: "when high enables the counter, when low counter holds its value").
- **load:** 1 olduğunda $D_0..D_3$'teki istenen değer sayıcıya yüklenir (slayt: "when load = 1, load the desired value into the counter").
- **$D_0..D_3$:** yüklenecek değer; **$Q_0..Q_3$:** sayıcı çıkışı.
- **carry:** sayıcının taşmasını ("rolls over") gösterir; sayıcıları art arda (kaskat) bağlarken kullanılabilir. Hoca bu kullanımın ayrıntısına girmedi.

Load ucu, ilk durum sorunuyla ilişkilidir. Flip-flop'larda önceden kalan değerler yüzünden başlangıç değeri örneğin 8 olabilir ve tasarım buna göre yapılmadığı için sorun çıkar. Set/reset uçlarıyla yapılan ilklendirmenin karşılığı burada load ucudur: load 1 verilince $D$ uçlarındaki değer flip-flop'lara yazılır.

### 10.1 0-10 arası sayan sayıcı

Soru: 0-15 arası sayan 4 bitlik yukarı sayıcıyı kullanarak 0-10 arası sayan sayıcı haline getirebilir miyiz? (ekrandan, 02:50:00)

Bir öğrencinin önerisiyle: sayı 10'a geldiğinde başa dönmek için $D$ uçlarına 0000 verilir ve load etkinleştirilir. Asıl soru, "10'a gelindiğini" nasıl algılayacağımızdır. 10'un ikili karşılığı $Q_3 Q_2 Q_1 Q_0 = 1010$'dur (ekrandan, 02:55:00). Bu durumun minterimi:

$$\text{load} = \bar{q}_0\, q_1\, \bar{q}_2\, q_3$$

Bu dört terim bir AND kapısına girer ve çıkışı load'a geri beslenir. Load senkron olduğundan sayıcı 10'u gösterir ve bir sonraki saat kenarında 0'a döner; 11 hiç görülmez.

**Soru:** Bir öğrenci yalnız $q_3$ ve $q_1$'in AND'inin yetip yetmeyeceğini sordu. **Cevap:** $q_3$ ile $q_1$'in ikisinin birden 1 olması için sayının 10 ya da daha büyük olması gerekir; 9'da $q_3 = 1$ ama $q_1 = 0$'dır. Sayıcı 10'u geçmeyeceği için $q_3 q_1$ yeterlidir. Hoca, en iyisinin diğer durumları don't care sayıp Karnaugh haritasından en uygun ifadeyi bulmak olduğunu ekledi. (Python kontrolü: $q_3 q_1 = 1$ olan değerler 10, 11, 14, 15'tir; 10'dan küçük hiçbiri yoktur.)

### 10.2 0-12 ve 5-12 arası sayan sayıcı

**Soru (hocadan):** 12 deseydik ne yapardık? **Cevap:** $q_3$ ve $q_2$'yi kullanmak yeterlidir; ikisinin birlikte 1 olduğu ilk değer 12'dir (1100).

**Soru (hocadan):** Sayıcı 5-12 arası saysın istersek? (ekrandan, 02:55:00) **Cevap:** 12'yi algılamak için $q_3 q_2$ yine AND'lenip load'a verilir; başa dönülecek değer 5 olduğu için paralel yükleme uçlarına 5 verilir: en düşük anlamlı bitten başlayarak $D_0 D_1 D_2 D_3 = 1\,0\,1\,0$, yani $D_3 D_2 D_1 D_0 = 0101$.

## 11. Örnek Sorular

**Soru 1** (derste sözlü, 00:15:32; ekrandan, 00:20:00): Seri toplayıcı ardışıl devresini T flip-flop kullanarak tasarlayınız. <!-- BELİRSİZ: Soru metninin tamamı karede görünmüyor; yalnız "...tasarlayınız" kısmı okunuyor. Metin altyazıdan kuruldu. -->

> **Çözüm (derste verildi):** Durum, eldedir; iki durum (elde yok/var) için 1 flip-flop yeter. Çıkış hem girişe hem duruma bağlı olduğundan Mealy makinesi kullanılır. Doğruluk tablosu tam toplayıcı tablosudur; T sütunu ters tanım bağıntısından doldurulur. Sonuç: $T = x y \bar{q} + \bar{x}\bar{y} q$, $S = x \oplus y \oplus q$.

**Soru 2** (ekrandan, 01:20:00): 1, 2, 3, 4, 1, 2, 3, 4, 1, ... şeklinde sayan senkron ardışıl devreyi JK flip-flop kullanarak tasarlayınız. Kaç flip-flop ile yapabiliriz?

> **Çözüm (derste verildi):** $\log_2 4 = 2$ flip-flop. Moore makinesi; durumlar 1→00, 2→01, 3→11, 4→10. $J_1 = q_2$, $K_1 = \bar{q}_2$, $J_2 = \bar{q}_1$, $K_2 = q_1$. Çıkış 3 bittir: $Z_1 = q_1\bar{q}_2$, $Z_2 = q_2$, $Z_3 = q_1 \odot q_2$ (aradan sonra düzeltilen hali).

**Soru 3** (derste sözlü, 01:34:53): Sayıcı 1, 2, 3, 4 yerine 0, 1, 2, 3, 4, 5, 0, 1, ... diye saysaydı tasarımda ne değişirdi?

> **Çözüm (derste verildi):** 6 durum için 3 flip-flop gerekir, kullanılmayan iki durum (6, 7) don't care olarak değerlendirilir. Kritik nokta ilk durumdur: enerji verildiğinde flip-flop'lar 6 ya da 7 gibi kullanılmayan bir değerle başlayabilir. Bunu önlemek için flip-flop'lar saymaya başlamadan set/reset uçlarıyla ilklendirilir.

**Soru 4** (derste sözlü, 01:43:32): D flip-flop'un hangi çıkışını girişine bağlarsak devre 0, 1, 0, 1 diye sayar? Aynı işi T ve JK flip-flop ile nasıl yaparız?

> **Çözüm (derste verildi):** $\bar{Q}$, $D$'ye bağlanır ($D = \bar{q}$). T flip-flop'ta $T = 1$, JK flip-flop'ta $J = K = 1$ sabit verilir.

**Soru 5** (derste sözlü, 01:51:11): $\bar{Q}$'su $D$'ye bağlı bir D flip-flop'un saatine 16 Hz'lik sinyal verilirse $Q$ çıkışı kaç Hz olur?

> **Çözüm (derste verildi):** Çıkış her yükselen kenarda durum değiştirir, bir periyodu iki saat periyodu sürer: 8 Hz.

**Soru 6** (ekrandan, 01:55:00): 0-7 arası sayacak asenkron sayıcıyı D flip-flop kullanarak tasarlayınız. Devre düzgün sayıyor mu? İleri doğru saydırmak için ne yapılır?

> **Çözüm (derste verildi):** Her flip-flop'ta $\bar{Q}$, $D$'ye bağlanır; her flip-flop'un $Q$'su bir sonrakinin saatine verilir, çıkışlar $Q$'lardan alınır. Yükselen kenarla tetiklenen flip-flop'larla devre 7, 6, 5, ... diye geriye sayar. Yukarı saydırmak için çıkışlar $\bar{Q}$'lardan okunur ya da düşen kenarla tetiklenen flip-flop'lar kullanılır.

**Soru 7** (ekrandan, 02:30:00): 4 bitlik paralel yüklemeli ötelemeli yazmacı D flip-flop ve MUX ile tasarlayınız.

> **Çözüm (derste verildi):** 4 D flip-flop ve her birinin önüne bir 2x1 MUX konur; MUX seçim uçları ortak olarak $\overline{S}/L$'ye bağlanır. 0 girişleri kaydırma zincirine ($S_{in}$ → MUX0 → FF → sonraki MUX'un 0 girişi ...), 1 girişleri $D_3..D_0$ paralel girişlerine bağlanır. Saatler ortaktır.

**Soru 8** (derste sözlü, 02:31:52): Aynı yazmaçta $C = 1$ olduğunda yükleme yapmasın da çıkışı sıfırlasın istersek ne yaparız?

> **Çözüm (derste verildi):** MUX'ların 1 girişlerinin hepsi 0'a bağlanır; $C = 1$ olunca bütün flip-flop'lara 0 yüklenir.

**Soru 9** (ekrandan, 02:50:00 ve 02:55:00): 4 bitlik yukarı sayıcıyı kullanarak 0-15 arası sayan sayıcıyı 0-10 arası sayan sayıcı haline getiriniz. 12 olsaydı ne yapardık? 5-12 arası saysın istersek ne yaparız?

> **Çözüm (derste verildi):** 0-10 için 10 (1010) algılanıp load'a verilir, $D$ uçlarına 0000 bağlanır; algılama $\bar{q}_0 q_1 \bar{q}_2 q_3$ ya da kısaca $q_3 q_1$ ile yapılabilir. 12 için $q_3 q_2$ yeterlidir. 5-12 için $q_3 q_2$ load'a verilir ve $D_3 D_2 D_1 D_0 = 0101$ yüklenir.

## Dersin Toparlaması

Bu derste ardışıl devre tasarımının iki temel yolu örneklerle çalışıldı. Çıkışın hem girişe hem duruma bağlı olduğu seri toplayıcı, T flip-flop ile Mealy makinesi olarak; girişsiz 1-2-3-4 sayıcı ise JK flip-flop ile Moore makinesi olarak tasarlandı. Her iki örnekte de adımlar aynıdır: durum sayısından flip-flop sayısı bulunur, durum diyagramı çizilir, doğruluk tablosu kurulur, flip-flop girişleri ters tanım bağıntılarından doldurulur ve Karnaugh haritalarıyla sadeleştirilir. Kullanılmayan durumları olan sayıcılarda ilklendirmenin önemi ve senkron devrede saatlerin ortak olması vurgulandı.

Ardından saatin flip-flop'tan flip-flop'a aktarıldığı asenkron (ripple) sayıcılar, frekans bölme ve sayma yönünün nasıl değiştirileceği görüldü. Son kısımda çok bitli hafıza için yazmaçlar ele alındı: paralel yüklemeli yazmaç, kaydırmalı yazmaç, bunların seçim ucuyla birleşimi olan paralel erişimli kaydırmalı yazmaç ve bu yapının MUX ile kurulması. Ders, yükleme uçlu senkron sayıcıyla sayma aralığının değiştirilmesiyle bitti. Hoca, slaytın devamındaki bellek konularının sonraki haftalarda ayrıntılı işleneceğini ve böylece lojik tekrar slaytının tamamlandığını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
