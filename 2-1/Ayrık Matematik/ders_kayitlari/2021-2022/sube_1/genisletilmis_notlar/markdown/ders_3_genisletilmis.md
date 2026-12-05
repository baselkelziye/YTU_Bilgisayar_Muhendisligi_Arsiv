# Ders 3 Genişletilmiş Notu: Sonlu Durum Makineleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sonlu Durum Makinesi Nedir?
- 2. Biçimsel Tanım
- 3. Durum Tablosundan Geçiş Diyagramına
- 4. Başlangıç ve Sonlanma Durumları
- 5. Bir Giriş Dizisinin Çıkışını Bulma
- 6. Makinenin Ne Yaptığını Bulma: İkiye Bölme
- 7. Problemden Makine Tasarlamak ve Minimum Durum
- 8. Seri Toplama Yapan Makine
- 9. Arka Arkaya Üç Tane 1 Algılayan Makine
- 10. Günlük Problemlerin Modellenmesi: Asansör ve Değişken Adı
- Örnek Sorular
- Dersin Toparlaması

## 1. Sonlu Durum Makinesi Nedir?

Dersin konusu sonlu durum makineleridir (finite-state machines). Hoca konuya, bu makineleri günlük hayatta farkında olmadan çok sık kullandığımızı söyleyerek girdi. Vapura binerken ya da metroya geçerken kartımızı okuttuğumuz turnike bir sonlu durum makinesidir.

Slaytta bu örnek şöyle özetlenmişti (ekrandan, 00:05:00): sonlu durum makinelerini anlatmak için verilecek en basit örnek metro istasyonlarındaki turnikelerdir. Basit bir cihaz olan bu turnikeler aslında bir sonlu durum makinesi tarafından yönetilir. Turnikenin açık ve kapalı olmak üzere yalnız iki durumu vardır. Kapalı olduğu durumda yolcu turnikedeki deliğe jetonunu atar ve mevcut durumun değişmesine neden olur. Böylece turnike açık durumuna geçer.

Bu örnekte her durumun bir girişi, bu girişe karşı yapılan bir işlemi ve işlem bitince geçilen bir sonraki durumu vardır. Turnikenin ilk durumu kapalıdır. Jeton atmak (ya da kart okutmak) bir giriştir; bunun sonucunda kapı açılır, bu da çıkıştır, ve turnike açık durumuna geçer. Yolcu geçince bu geçiş yeni bir giriş olur; kapı yeniden kilitlenir ve turnike kapalı duruma döner. Makine bu durumlar arasında sürekli dönebilir; belirli bir koşul sağlandığında da sonlanabilir.

Kısaca sonlu durum makinesi, sonlu sayıda duruma (state) sahip olan, verilen girişe göre bir durumdan başka bir duruma geçen ve bu sırada çıkış üretebilen bir yapıdır. Hoca iki noktanın altını çizdi:

- Makinenin iki durumlu olması gerekmez; çok sayıda durum olabilir.
- Verilen bir girişe karşılık farklı çıkışlar üretilebilir ve farklı durumlara gidilebilir.

### 1.1 Kullanım alanları

Sonlu durum makineleri konuşma tanımada ve dil modellemede kullanılır. Hoca bunu bir heceleme örneğiyle anlattı. "Kitap" kelimesinin hecelerini ayırdığımızı düşünelim. İlk hece "ki" ise Türkçede "ki"den sonra gelebilecek birçok hece vardır. Bunların her biri bir durumdur ve her durumun gerçekleşme olasılığı vardır; en yüksek olasılıklı heceye geçilir. Diyelim ki "tap" hecesine geçildi ve "kitap" oluştu. Sonra yeni bir hece için en yüksek olasılık anlamsız bir diziyi verirse, böyle bir kelime olmadığı için makine bir önceki duruma döner ve başka bir girişle başka bir duruma geçmeyi dener. <!-- BELİRSİZ: altyazıda örnek hece adları ("çığ", "kığ") bozuk olabilir; örnekteki hecelerin tam hali net değil. -->

## 2. Biçimsel Tanım

Bir sonlu durum makinesi altı bileşenli bir yapıdır (ekrandan, 00:10:00):

$$M = (I, O, S, f, g, \sigma)$$

- $I$: giriş sembollerinin sonlu kümesi. Girişin hangi sembollerden oluşacağı baştan belirtilir.
- $O$: çıkış sembollerinin sonlu kümesi. Bu kümenin de belli olması gerekir.
- $S$: sonlu durumlar kümesi.
- $f: S \times I \to S$: gelecek durum fonksiyonu. Durumlar kümesi ile giriş kümesinin kartezyan çarpımından durumlara gider; yani o anki durum ve gelen girişe göre hangi duruma geçileceğini söyler.
- $g: S \times I \to O$: çıkış fonksiyonu. Yine durum ve giriş ikilisine bakarak üretilecek çıkışı verir.
- $\sigma$: başlangıç durumu, yani makinenin hangi durumdan başlayacağı.

Hoca bu tanımın ilk bakışta karışık gelebileceğini, hemen bir örnekle somutlaştırılacağını söyledi.

## 3. Durum Tablosundan Geçiş Diyagramına

### 3.1 Verilenler

Örnekte (ekrandan, 00:15:00):

- $I = \{a, b\}$: iki giriş sembolü.
- $O = \{0, 1\}$: iki çıkış sembolü.
- $S = \{\sigma_0, \sigma_1\}$: iki durum.

Geçiş diyagramını çizebilmek için yalnız bu kümeler yetmez; hangi girişte hangi duruma gidildiğini ve hangi çıkışın üretildiğini gösteren $f$ ve $g$ fonksiyonlarının da verilmesi gerekir. Bunlar şu tabloyla verilmişti:

| Durum | $f$: giriş $a$ | $f$: giriş $b$ | $g$: giriş $a$ | $g$: giriş $b$ |
|---|---|---|---|---|
| $\sigma_0$ | $\sigma_0$ | $\sigma_1$ | 0 | 1 |
| $\sigma_1$ | $\sigma_1$ | $\sigma_1$ | 1 | 0 |

### 3.2 Tablonun okunması

Tablo satır satır şöyle okunur:

- $\sigma_0$ durumundayken $a$ gelirse $\sigma_0$'da kalınır ve çıkış 0 olur.
- $\sigma_0$ durumundayken $b$ gelirse $\sigma_1$'e geçilir ve çıkış 1 olur.
- $\sigma_1$ durumundayken $a$ gelirse $\sigma_1$'de kalınır ve çıkış 1 olur.
- $\sigma_1$ durumundayken $b$ gelirse yine $\sigma_1$'de kalınır ve çıkış 0 olur.

### 3.3 Diyagramın çizilmesi

Her durum bir daire, her geçiş bir ok olarak çizilir. Okun üzerine "giriş/çıkış" yazılır: eğik çizginin solu giriş, sağı çıkıştır. Tablodan elde edilen diyagram (ekrandan, 00:15:00):

```text
start --> (σ0)
(σ0) --a/0--> (σ0)     [kendi üzerine döngü]
(σ0) --b/1--> (σ1)
(σ1) --a/1--> (σ1)     [kendi üzerine döngü]
(σ1) --b/0--> (σ1)     [kendi üzerine döngü]
```

Tablo verilirse diyagram, diyagram verilirse tablo çıkarılabilir; hangisinden hangisine gidildiği önemli değildir. Hoca tahtada modeli $M = \{I, O, \sigma_0, f, g\}$ diye de yazdı ve başlangıç durumunun ($\sigma_0$, diyagramda "start" okuyla gösterilen) modelin önemli bir parçası olduğunu vurguladı.

> **Ders sonrası not:** Tahtadaki yazımda durumlar kümesi $S$ atlanmıştır; slayttaki tanıma göre model altılıdır: $M=(I,O,S,f,g,\sigma_0)$.

$f$ ve $g$ kurallarının nereden geldiği sorusuna hoca şöyle cevap verdi: bu kurallar verilen problemden çıkarılır. Problem örneğin "her $a$ girişi geldiğinde durumun değişsin ve şunu üret" der; farklı problemlerde farklı makineler kurulur.

## 4. Başlangıç ve Sonlanma Durumları

Bazı diyagramlarda bir durum iç içe iki daireyle (çift halka) çizilir. Çift halkanın anlamı, o duruma gelindiğinde işlemin sonlanmasıdır. Elimizdeki giriş makinede işlendikten sonra son noktanın bu çift halkalı durumda bitmesi gerekir; bitmiyorsa bir açık var demektir.

Başlangıç durumu soruda söylenmemişse $S_0$ başlangıç kabul edilir. Genellikle diyagramda "start" okuyla gösterilir.

## 5. Bir Giriş Dizisinin Çıkışını Bulma

Bu örnekte tablo değil, makinenin kendisi verilmişti. Makinede beş durum vardı ($S_0$, $S_1$, $S_2$, $S_3$, $S_4$); başlangıç "start" ile $S_0$ olarak gösterilmişti. Okların üzerinde her geçişin giriş ve çıkış bilgisi vardı. $S_0$'dan $S_1$'e ve $S_3$'e geçiş vardı, ama $S_2$'ye ve $S_4$'e doğrudan geçiş yoktu; hoca her durumdan her duruma geçiş olması gerekmediğini belirtti. <!-- BELİRSİZ: bu makinenin diyagramı karelerde yok; geçişler yalnız anlatılan adımlardan alındı, diyagramın tamamı aktarılamadı. -->

Soru, 101011 girişi verildiğinde makinenin hangi çıkışı üreteceğiydi. Girişler soldan okunarak adım adım:

| Adım | Durum | Giriş | Çıkış | Yeni durum |
|---|---|---|---|---|
| 1 | $S_0$ | 1 | 0 | $S_3$ |
| 2 | $S_3$ | 0 | 0 | $S_1$ |
| 3 | $S_1$ | 1 | 1 | $S_2$ |
| 4 | $S_2$ | 0 | 0 | $S_3$ |
| 5 | $S_3$ | 1 | 0 | $S_0$ |
| 6 | $S_0$ | 1 | 0 | $S_3$ |

Çıkış dizisi 001000'dır. Bu makinede çift halkalı bir sonlanma durumu olmadığı için giriş geldikçe makine durumlar arasında dönmeye devam eder. Problem "şu işlem olduğunda sonlan" deseydi, sonlanma durumu çift halkayla çizilirdi.

> **Hocanın vurgusu:** Burada giriş değerleri soldan verildi. Problemin tanımına göre girişler sağdan da verilebilir; o zaman sonuç farklı olur. Veriler sürekli bir uçtan geliyorsa ilk okunacak olan o uçtaki bittir; hangi uçtan okunacağı probleme göre değişir.

## 6. Makinenin Ne Yaptığını Bulma: İkiye Bölme

### 6.1 Soru

Slaytta "State diyagramı aşağıda verilmiş olan işlem neyi gerçekleştirmektedir?" sorusu ve şu diyagram vardı; etiketler "giriş,çıkış" biçimindedir (ekrandan, 00:20:00):

```text
start --> (S0)
(S0) --1,0--> (S1)
(S0) --0,0--> (S2)
(S1) --1,1--> (S1)     [kendi üzerine döngü]
(S1) --0,1--> (S2)
(S2) --1,0--> (S1)
(S2) --0,0--> (S2)     [kendi üzerine döngü]
```

Yalnız diyagrama bakarak makinenin ne yaptığını görmek zordur. Hoca bunun için kendi giriş dizisini seçip makinede çalıştırmayı önerdi.

### 6.2 Birinci deneme: 1000 (sekiz)

Giriş 1000, ikilik tabanda 8'dir. $S_0$'dan başlanır (ekrandan, 00:20:00 ve 00:25:00):

- 1 gelir: $S_0 \to S_1$, çıkış 0.
- 0 gelir: $S_1 \to S_2$, çıkış 1.
- 0 gelir: $S_2 \to S_2$ (döngü), çıkış 0.
- 0 gelir: $S_2 \to S_2$ (döngü), çıkış 0.

Çıkış 0100, yani 4'tür. Bu, 8'in yarısıdır. Hoca bunun tesadüf olabileceğini söyleyip ikinci bir girişle denedi.

### 6.3 İkinci deneme: 0100 (dört)

- 0 gelir: $S_0 \to S_2$, çıkış 0.
- 1 gelir: $S_2 \to S_1$, çıkış 0.
- 0 gelir: $S_1 \to S_2$, çıkış 1.
- 0 gelir: $S_2 \to S_2$, çıkış 0.

Çıkış 0010, yani 2'dir (ekrandan, 00:25:00). Sonuç yine girişin yarısıdır.

### 6.4 Sonuç: sağa kaydırma

Demek ki bu makine ikiye bölme yapar, yani sayıyı sağa kaydırır (shift). Sağa kaydırmada soldan bir 0 girer ve bütün bitler bir basamak sağa kayar: 1000, 0100 olur; 8'in yarısı 4'tür. Sola kaydırmada ise sağdan 0 girer, bitler bir basamak sola kayar: 0100, 1000 olur; 4, 8'e çıkar.

> **Hocanın vurgusu:** Sağa kaydırma ikiye bölmeyi, sola kaydırma ikiyle çarpmayı gerçekleştirir.

> **Ek bilgi (derste anlatılmadı):** Bu makinede $S_1$ "son okunan bit 1", $S_2$ "son okunan bit 0" anlamına gelir ve her adımda çıkış olarak bir önceki bit verilir. Makine girişi bir adım geciktirerek çıkışa aktardığı için, en anlamlı bitten başlayarak okunan sayı sağa kaydırılmış olur.

Bu makinelerin nasıl kurulduğu (tasarım yöntemi) lojik dersinde daha ayrıntılı gösterilir.

## 7. Problemden Makine Tasarlamak ve Minimum Durum

Hoca, ders kapsamında genellikle bir olayın otomat olarak tasarlanmasının istendiğini söyledi ve asansöre binip bir katta inmeyi örnek verdi. Asansörün dışı ve içi durumlar, verilen kararlar girişler, yapılan eylemler çıkışlardır:

- Asansörün önüne gelinir ve düğmeye basılır. Asansör kattaysa içeri girilir; katta değilse gelmesi beklenir.
- Asansörün içinde olmak bir durumdur. İçerideyken boşta durulabilir, vazgeçilip dışarı çıkılabilir ya da gidilecek katın düğmesine basılabilir.
- Gidilecek katın düğmesine basılırsa başka bir duruma, inilecek kata gelinir.
- Oraya gelindiğinde ya kapı açılıp dışarı çıkılır ya da vazgeçilip yeniden düğmeye basılarak geri inilir.

> **Hocanın vurgusu:** Problemler bu şekilde durumlara ayrılır ve minimum sayıda durumla çözülmeye çalışılır. Bir olayı 6 durumla çözen bir çözüm varken biri aynı problemi 5 durumla çözerse, o çözüm daha iyidir; daha az zaman harcar.

## 8. Seri Toplama Yapan Makine

### 8.1 Problem

Çıkış üreten sonlu durum makinelerine verilen en genel örnek seri toplamadır. İki tabanında iki sayı verilir; makine bunları toplayıp yine iki tabanında bir sayı üretir. Slayttaki soru: "Başlangıç durumumuz ($S_0$) ise seri toplama yapan sonlu durum makinemiz nasıl olur?" (ekrandan, 00:30:00).

### 8.2 Girişler ve durumlar

Her adımda iki sayının aynı basamaktaki birer biti toplanır. Bitler 0 ya da 1 olduğu için giriş aslında bir bit çiftidir: 00, 01, 10 ya da 11. Çıkış yine 0 ya da 1'dir.

Önce bir bitlik toplama hatırlandı:

- $0+0 = 0$.
- $0+1 = 1$.
- $1+0 = 1$.
- $1+1 = 2$; iki tabanında 2 çıkarılır, sonuç 0 yazılır ve 1 elde (carry) oluşur.

Toplamada bir sonuç biti, bir de elde vardır. Bu yüzden iki durum yeter:

- $S_0$: elde yok. Elde olmadan toplanıyorsa $S_0$'da kalınır.
- $S_1$: elde var. Eldeli toplanıyorsa $S_1$'de kalınır.

### 8.3 Elde yokken ($S_0$)

- 00: toplam 0, çıkış 0; elde oluşmadığı için $S_0$'da kalınır.
- 01: toplam 1, çıkış 1; $S_0$'da kalınır.
- 10: toplam 1, çıkış 1; $S_0$'da kalınır.
- 11: toplam 2; 0 yazılır, elde 1 olur. Çıkış 0 ve elde olan $S_1$ durumuna geçilir.

### 8.4 Elde varken ($S_1$)

Bu durumda gelen her bit çiftinin toplamına bir de elde eklenir:

- 01: $0+1+1 = 2$; 0 yazılır, elde yine 1. Çıkış 0, $S_1$'de kalınır.
- 10: $1+0+1 = 2$; 0 yazılır, elde yine 1. Çıkış 0, $S_1$'de kalınır.
- 11: $1+1+1 = 3$; 2 çıkarılır, sonuç 1, elde 1. Çıkış 1, $S_1$'de kalınır.
- 00: $0+0+1 = 1$; elde biter. Çıkış 1 ve elde olmayan $S_0$ durumuna dönülür.

### 8.5 Diyagram

Slayttaki diyagram (ekrandan, 00:30:00), etiketler "giriş/çıkış":

```text
start --> (S0)            S0: elde yok, S1: elde var
(S0) --00/0--> (S0)
(S0) --01/1--> (S0)
(S0) --10/1--> (S0)
(S0) --11/0--> (S1)
(S1) --01/0--> (S1)
(S1) --10/0--> (S1)
(S1) --11/1--> (S1)
(S1) --00/1--> (S0)
```

Hoca derste girişleri sırasıyla 11, 01, 10, 11, 00 olarak işledi. Bu dizi için çıkışlar 0, 0, 0, 1, 1 olur ve makine sırasıyla $S_1, S_1, S_1, S_1, S_0$ durumlarından geçer.

> **Ek bilgi (derste anlatılmadı):** Seri toplayıcıda bitler en düşük basamaktan başlanarak verilir. Yukarıdaki dizi büyük olasılıkla 01101 (13) ile 01011 (11) sayılarının en düşük basamaktan başlanarak girilmesine karşılık gelir; çıkış bitleri ters sırada okunduğunda 11000 (24) elde edilir ve $13+11=24$ tutar (python ile kontrol edildi).

> **Ders sonrası not:** Derste özet yapılırken bir yerde "sıfırla biri topladım, sonuç sıfır" denmiştir; elde yokken $0+1$ toplamının sonucu 1'dir, diyagramdaki 01/1 etiketi de bunu gösterir.

Hoca bu konunun lojik dersinde de işlendiğini, orada daha ayrıntılı görüleceğini belirtti.

### 8.6 Çıkarma için benzer makine

Hoca alıştırma olarak bir bitlik iki sayıyı çıkaran bir otomat tasarlanmasını önerdi. Çıkarmada bir sonuç, bir de borç alma vardır. Bu yüzden yine iki durum yeter: borç alınmayan durum ($S_0$) ve borç alınan durum ($S_1$). Girişler yine 00, 01, 10, 11 olur. Çözüm derste verilmedi; bkz. Örnek Sorular.

## 9. Arka Arkaya Üç Tane 1 Algılayan Makine

### 9.1 Problem

Slayttaki soru (ekrandan, 00:35:00): "Öyle bir FSM/SDM tasarlayınız ki, gönderilen mesaj içerisinde arka arkaya tekrar eden 3 tane 1 varsa 'hata mesajı' olarak dışarıya 1 değerini versin." Diğer durumlarda çıkış 0'dır.

Hoca önce birkaç girişle ne istendiğini açıkladı. Arka arkaya üç tane 1 içermeyen bir girişte hata çıkışı hiç üretilmez. Arka arkaya üç tane 1 olan bir girişte bir kez hata çıkışı üretilir. Üçlüler örtüşebilir: arka arkaya gelen 1'lerin her yeni 1'i, kendinden önceki iki 1 ile yeni bir üçlü oluşturur. Hocanın gösterdiği girişte arka arkaya dokuz tane 1 vardı ve bu giriş 7 hata çıkışı üretir. <!-- BELİRSİZ: ekranda yazılan giriş dizileri karelerde görünmüyor; yalnız dokuz 1 içeren girişin 7 hata ürettiği anlatımdan alındı. -->

### 9.2 Tasarım

Durumlar, o ana kadar arka arkaya gelmiş 1 sayısını tutar:

- $S_0$: başlangıç; son bit 1 değil. 0 gelirse hata yoktur (çıkış 0) ve aynı durumda kalınır.
- 1 gelirse $S_1$'e geçilir. Bir tane 1 hata üretmediği için çıkış 0'dır.
- $S_1$'deyken 0 gelirse sayma bozulur; çıkış 0 ve başa, $S_0$'a dönülür. Yeni bir 1 gelince sayma yeniden başlar.
- $S_1$'deyken ikinci 1 gelirse $S_2$'ye geçilir. $S_2$, arka arkaya iki tane 1 ile gelindiği anlamına gelir. İki tane 1 de hata üretmez; çıkış 0.
- $S_2$'deyken 0 gelirse çıkış 0 ve $S_0$'a dönülür; sayma yeniden başlar.
- $S_2$'deyken üçüncü 1 gelirse dışarıya hata olarak 1 verilir ve $S_2$ üzerinde kalınır.

Son kural önemlidir. Üçüncü 1'den sonra bir 1 daha gelirse, son üç bit yine üç tane 1 olduğu için yeniden hata verilmelidir; bu yüzden makine $S_2$ üzerinde döner. Ta ki 0 gelene kadar; 0 gelince $S_0$'a dönülür, çıkış 0 olur ve sayma yeniden başlar.

Slayttaki diyagram (ekrandan, 00:40:00), etiketler "giriş,çıkış":

```text
start --> (S0)
(S0) --0,0--> (S0)     [kendi üzerine döngü]
(S0) --1,0--> (S1)
(S1) --0,0--> (S0)
(S1) --1,0--> (S2)
(S2) --1,1--> (S2)     [kendi üzerine döngü]
(S2) --0,0--> (S0)
```

Python ile dokuz tane 1 bu makinede çalıştırıldığında 7 kez 1 çıkışı alınır; bu, anlatılan sayıyla uyumludur.

### 9.3 Gereksiz durum hatası

Hoca bu soruyu bazı öğrencilerin farklı çözdüğünü anlattı. O çözümlerde üçüncü 1 geldiğinde 1 çıkışı verilerek yeni bir $S_3$ durumuna geçiliyor, $S_3$'te 1 gelince kendi üzerinde dönülüyor (1,1), 0 gelince $S_0$'a dönülüyordu (0,0) (ekrandan, 00:40:00).

> **Hocanın vurgusu:** Bu $S_3$ durumuna gerek yoktur, çok gereksizdir; aynı iş $S_2$ üzerinde zaten yapılır. Otomat tasarlanırken minimum sayıda durum kullanılmalıdır. Bu önemlidir.

## 10. Günlük Problemlerin Modellenmesi: Asansör ve Değişken Adı

### 10.1 Asansör

Konu bittikten sonra hoca asansör örneğini tahtada birlikte düşünerek çizdi (ekrandan, 00:45:00). Çizim kabaca şöyleydi:

```text
start --> (S0)                         S0: asansörün kapısının önü
(S0) --kat değil, düğmeye bas--> (S0)  [asansör gelene kadar beklenir]
(S0) --kattaysa kapıyı aç, içine gir--> (S1)    S1: asansörün içi
(S1) --vazgeç, kapıyı aç, dışarı çık--> (S0)
(S1) --düğmeye bas, kata çık--> (S2)            S2: gidilen kat
(S2) --kapıyı aç, dışarı çık--> (S3)            S3: asansörden inildi
(S2) --vazgeç, düğmeye bas, geri in--> (S0)
```

<!-- BELİRSİZ: tahtadaki el yazısı etiketler tam okunamıyor; geçişler anlatımla birlikte kurulmuştur. -->

Hoca, böyle problemlerin kolayca uydurulabileceğini ve her günlük olayın bir durum diyagramıyla modellenebileceğini söyledi.

### 10.2 Değişken adı denetimi

İkinci örnek bir değişkene ad verme kuralıydı: değişken adı en fazla dört karakterden oluşacak ve ilk karakter kesinlikle rakam olmayacak. Gelen bir girişin bu kurala uyup uymadığını denetleyen bir makine tasarlanacaktı. Hocanın anlattığı yapı:

- Başlangıç durumunda rakam gelirse makine aynı durumda döner; ilk karakter rakam olamaz.
- Rakam dışında bir karakter (örneğin a-z arası bir harf; özel işaretler kabul edilmiyor) gelirse ilk karakter alınmış olur ve bir sonraki duruma geçilir.
- İkinci karakter için harf (a-z) ya da rakam (0-9) gelirse bir sonraki duruma geçilir. Bunların dışında bir karakter (soru işareti gibi özel işaretler) gelirse başa dönülür.
- Üçüncü karakter için de aynı kural geçerlidir.
- Dördüncü karakter de harf ya da rakamsa dört karakterli geçerli bir değişken adı oluşmuş olur; bu durum çift halkayla (sonlanma durumu) çizilir.
- Kabul edilen bir karakter yanlışlıkla girilmişse son karakter silinip bir önceki duruma dönülebilir ya da tamamen vazgeçilip başa dönülebilir.

<!-- BELİRSİZ: bu makinenin çizimi karelerde yalnız kısmen görünüyor (ekrandan, 00:45:00, üst kısım); geçiş etiketleri okunamıyor. -->

Hoca, otomatların kısaca bu amaçla, yani bir olayı simüle etmek için kullanıldığını söyleyerek konuyu bitirdi.

## Örnek Sorular

### Soru 1 (ekrandan, 00:15:00)

$I=\{a,b\}$, $O=\{0,1\}$, $S=\{\sigma_0,\sigma_1\}$ ve başlangıç durumu $\sigma_0$ olan makinenin $f$ ve $g$ değerleri aşağıdaki tabloda verilmiştir. Geçiş diyagramını çiziniz.

| Durum | $f$: $a$ | $f$: $b$ | $g$: $a$ | $g$: $b$ |
|---|---|---|---|---|
| $\sigma_0$ | $\sigma_0$ | $\sigma_1$ | 0 | 1 |
| $\sigma_1$ | $\sigma_1$ | $\sigma_1$ | 1 | 0 |

**Çözüm (derste verildi):** $\sigma_0$ üzerinde a/0 döngüsü; $\sigma_0 \to \sigma_1$ b/1; $\sigma_1$ üzerinde a/1 ve b/0 döngüleri; start oku $\sigma_0$'a.

### Soru 2 (derste sözlü, 00:15:41)

Beş durumlu ($S_0$-$S_4$) verilen makineye 101011 girişi uygulanırsa nasıl bir çıkış üretir? <!-- BELİRSİZ: makinenin diyagramı karelerde yok. -->

**Çözüm (derste verildi):** $S_0 \xrightarrow{1/0} S_3 \xrightarrow{0/0} S_1 \xrightarrow{1/1} S_2 \xrightarrow{0/0} S_3 \xrightarrow{1/0} S_0 \xrightarrow{1/0} S_3$; çıkış 001000.

### Soru 3 (ekrandan, 00:20:00)

Bölüm 6.1'deki durum diyagramı verilmiş olan işlem neyi gerçekleştirmektedir?

**Çözüm (derste verildi):** 1000 (8) girişi 0100 (4), 0100 (4) girişi 0010 (2) çıkışını verir. Makine sayıyı sağa kaydırır, yani ikiye böler.

### Soru 4 (ekrandan, 00:30:00)

Başlangıç durumu $S_0$ ise seri toplama yapan sonlu durum makinesi nasıl olur?

**Çözüm (derste verildi):** İki durum: $S_0$ elde yok, $S_1$ elde var. $S_0$: 00/0, 01/1, 10/1 döngü, 11/0 ile $S_1$'e. $S_1$: 01/0, 10/0, 11/1 döngü, 00/1 ile $S_0$'a. (Bölüm 8.5.)

### Soru 5 (derste sözlü, 00:34:05)

Bir bitlik iki sayıyı çıkaran (seri çıkarma yapan) bir otomat tasarlayınız.

> **Çözüm (derste verilmedi):** Girişler $xy$ bit çiftleri, her adımda $x - y$ hesaplanır; durumlar $S_0$ (borç yok) ve $S_1$ (borç var, yani bir önceki basamakta borç alındı). Sonuç biti $d = x \oplus y \oplus b$, yeni borç $x - y - b < 0$ ise 1'dir ($b$: o anki borç). Buna göre:
>
> - $S_0$: 00/0 döngü, 10/1 döngü, 11/0 döngü, 01/1 ile $S_1$'e.
> - $S_1$: 00/1 kalır, 01/0 kalır, 11/1 kalır, 10/0 ile $S_0$'a.
>
> Bitler en düşük basamaktan başlanarak verilir. Örneğin 0110 (6) eksi 0011 (3) en düşük basamaktan 01, 11, 10, 00 çiftleriyle girilir; çıkışlar 1, 1, 0, 0 olur, ters okununca 0011 (3) elde edilir (python ile kontrol edildi).

### Soru 6 (ekrandan, 00:35:00)

Öyle bir FSM/SDM tasarlayınız ki, gönderilen mesaj içerisinde arka arkaya tekrar eden 3 tane 1 varsa "hata mesajı" olarak dışarıya 1 değerini versin.

**Çözüm (derste verildi):** $S_0$: 0,0 döngü, 1,0 ile $S_1$'e. $S_1$: 0,0 ile $S_0$'a, 1,0 ile $S_2$'ye. $S_2$: 1,1 döngü, 0,0 ile $S_0$'a. Fazladan bir $S_3$ durumu gereksizdir. Arka arkaya dokuz tane 1 içeren bir giriş 7 hata çıkışı üretir.

### Soru 7 (derste sözlü, 00:43:00)

Bir değişken adı en fazla dört karakterden oluşacak ve ilk karakter rakam olmayacak. Gelen bir girişin bu kurala uyup uymadığını denetleyen makineyi tasarlayınız.

**Çözüm (derste kısmen verildi):** Bölüm 10.2'deki yapı: ilk karakter harf olmalı, sonraki karakterler harf ya da rakam olabilir, dördüncü karakterden sonraki durum sonlanma (çift halka) durumudur; geçersiz karakter başa döndürür.

## Dersin Toparlaması

Bu derste sonlu durum makinesinin sezgisel ve biçimsel tanımı işlendi. Makine $M=(I,O,S,f,g,\sigma)$ altılısıyla tanımlanır: giriş ve çıkış kümeleri, durumlar kümesi, sonraki durumu veren $f$, çıkışı veren $g$ ve başlangıç durumu. Durum tablosu ile geçiş diyagramı arasında iki yönlü dönüşüm, bir giriş dizisinin çıkışını adım adım bulma ve bilinmeyen bir makinenin ne yaptığını deneme girişleriyle anlama gösterildi; örnek makinenin sağa kaydırarak ikiye böldüğü bulundu.

Tasarım tarafında seri toplayıcı (elde yok / elde var), arka arkaya üç tane 1 algılayan makine, asansör ve değişken adı denetimi örnekleri kuruldu. Bütün örneklerde ortak ilke, problemi en az sayıda durumla modellemekti. Hoca bu makinelerin tasarım yöntemlerinin lojik dersinde daha ayrıntılı işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
