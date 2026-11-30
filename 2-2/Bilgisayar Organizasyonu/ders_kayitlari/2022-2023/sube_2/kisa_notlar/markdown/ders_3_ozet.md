# Ders 3 Çalışma Özeti

## Genel Konular

- Ardışıl (sequential) devrelerin genel mantığı
  - Ardışıl devre, kombinasyonel lojik ile durum tutan hafıza elemanlarının (flip-flop) birlikte kullanılmasıdır. Sayıcı tipik bir ardışıl devredir, çünkü bir önceki sayıyı bilmesi gerekir.
  - Ders, önceki dersteki flip-flop tanım tablolarının kısa tekrarıyla başlar (ekrandan, 00:10:00): D-FF'de yükselen kenarda $Q = D$; T-FF'de $T=0 \to q$, $T=1 \to \bar q$; JK-FF'de $00 \to q$, $01 \to 0$, $10 \to 1$, $11 \to \bar q$; kenar dışında eski durum korunur.
  - Küçük $q$ önceki (mevcut) durumu, büyük $Q$ saat kenarından sonraki durumu gösterir.
- Mealy ve Moore durum makineleri
  - Mealy makinesinde çıkış hem girişlere hem duruma bağlıdır. Durum diyagramında oklar "giriş/çıkış" diye etiketlenir.
  - Moore makinesinde çıkış yalnız duruma bağlıdır. Çıkış durumun içine yazılır.
  - Hangi makinenin kullanılacağına çıkışın neye bağlı olduğuna bakılarak karar verilir.
- Örnek 1: Seri toplayıcıyı T flip-flop ile tasarlama (Mealy)
  - Seri toplayıcıda iki sayının bitleri her saat aralığında birer birer (önce 0. bitler, sonra 1. bitler, ...) aynı toplayıcı bloğuna gelir. Bir sonraki bite aktarılacak elde bilgisinin saklanması gerekir.
  - Saklanacak tek bilgi "elde var / elde yok" olduğundan iki durum ve tek flip-flop yeter.
  - Çıkış $S$ hem $x, y$ girişlerine hem elde durumuna bağlıdır, bu yüzden Mealy makinesi kullanılır.
  - Durum diyagramı (ekrandan, 00:25:00): "elde yok (0)" durumunda $00/0$, $01/1$, $10/1$ kendine döner, $11/0$ "elde var (1)" durumuna gider; "elde var" durumunda $01/0$, $10/0$, $11/1$ kendine döner, $00/1$ "elde yok" durumuna gider.
  - T-FF ters (uyarma) tablosu (ekrandan, 00:35:00): $q \to Q$ için $00:0$, $01:1$, $10:1$, $11:0$. Durum değişiyorsa $T=1$, değişmiyorsa $T=0$ (XOR gibi).
  - Sonuç (ekrandan, 00:40:00): $T = \bar x \bar y q + x y \bar q$, $S = q \oplus x \oplus y$. Devrede $T$ için iki üç girişli AND ve bir OR, $S$ için üç girişli XOR kullanılır.
- Örnek 2: 1, 2, 3, 4, 1, 2, ... sayan senkron sayıcıyı JK flip-flop ile tasarlama (Moore)
  - Girişi yoktur; her durum bir öncekinden türetilir. Dört durum için $\log_2 4 = 2$ flip-flop gerekir.
  - Durum kodlaması (ekrandan, 00:45:00): $1 \to 00$, $2 \to 01$, $3 \to 11$, $4 \to 10$. Komşu durumlar arasında tek bit değişsin diye bu sıra seçilmiştir.
  - Çıkış 4'ü gösterebilmek için üç bitlik $Z_1 Z_2 Z_3$ gerekir: $00 \to 001$, $01 \to 010$, $10 \to 100$, $11 \to 011$ (ekrandan, 00:55:00).
  - JK ters tablosu: $00: 0X$, $01: 1X$, $10: X1$, $11: X0$.
  - Sonuç (ekrandan, 01:05:00): $J_1 = q_2$, $K_1 = \bar q_2$, $J_2 = \bar q_1$, $K_2 = q_1$, $Z_1 = q_1 \bar q_2$, $Z_2 = q_2$, $Z_3 = \bar q_1 \bar q_2 + q_1 q_2 = \overline{q_1 \oplus q_2}$ (XNOR).
  - Saatlerin hepsi aynı kaynağa bağlanır (senkron devre).
- Başlangıç durumu ve tasarım varyasyonları
  - Flip-flop'lardaki ilk değer rastgele olabilir. Sayıcının 1'den başlaması için saat verilmeden önce asenkron set/reset (preset/clear) uçlarıyla iki flip-flop da 0'a çekilir.
  - 2, 3, 4, 5 sayan sayıcıda durum geçişleri ve flip-flop bağlantıları aynı kalır, yalnız $Z$ çıkışları değişir.
  - 0'dan 5'e sayan (6 durumlu) sayıcı için 2 flip-flop yetmez, 3 flip-flop gerekir.
- Asenkron sayıcılar
  - Senkron sayıcıda bütün flip-flop'lar aynı saatle beslenir; asenkron sayıcıda her flip-flop'un saati farklı bir kaynaktan (önceki flip-flop'un çıkışından) gelir.
  - 0, 1, 0, 1 sayan en basit sayıcı: D-FF'de $\bar Q$ çıkışı $D$ girişine bağlanır; T-FF'de $T = 1$ verilir (ekrandan, 01:35:00). Her ikisi de çıkışta saat frekansını yarıya indirir.
  - 0-7 sayıcıda bitlerin değişme hızları 4 Hz, 2 Hz, 1 Hz gibi yarıya iner (ekrandan, 01:35:00); bu, flip-flop'ları zincirleme bağlama fikrini verir.
  - Üç D-FF zinciri (ekrandan, 01:45:00): ilk flip-flop 16 Hz saatle beslenir, her birinin $\bar Q$'su kendi $D$'sine, $Q$'su bir sonrakinin saatine bağlanır. Çıkışlar 8, 4, 2 Hz olur.
  - Hepsi 0'dan başlayınca, yükselen kenar tetiklemeli bu yapı 7, 6, 5, ... diye geri sayar. İleri saydırmak için çıkışlar $\bar Q$'dan alınır ya da düşen kenar tetiklemeli flip-flop kullanılır.
- Yazmaçlar (register)
  - Yazmaç, bir veri yolunu tutmak için kullanılan flip-flop topluluğudur. Bütün flip-flop'ların saatleri ortaktır (ekrandan, 01:50:00).
  - Paralel yüklemeli yazmaç: saat kenarında bütün bitler aynı anda $D$'den $Q$'ya yüklenir; diğer zamanlarda eski değer korunur.
  - Ötelemeli yazmaç (shift register): her flip-flop'un $Q$'su bir sonrakinin $D$'sine bağlıdır; her saat kenarında veri bir flip-flop ilerler (ekrandan, 01:55:00). Seri gelen veri $n$ saat sonra paralel olarak okunabilir.
  - İki 8 bitlik ötelemeli yazmaç arka arkaya bağlanıp ortak saatle sürülürse 16 bit saklanır (ekrandan, 02:35:00).
- Paralel yüklemeli ötelemeli yazmaç
  - Girişler: saat, seri giriş, 4 bitlik paralel giriş ve $\overline{\text{Shift}}/\text{Load}$ (ekrandan, 02:05:00).
  - $\overline{S}/L = 0$: sağa öteleme, $Q \leftarrow (S_{in}, q_3, q_2, q_1)$; $\overline{S}/L = 1$: paralel yükleme, $Q \leftarrow (D_3 D_2 D_1 D_0)$; saat kenarı yoksa değer korunur (ekrandan, 02:10:00).
  - Kapılı gerçekleme: her bitte iki AND ve bir OR; ilk flip-flop girişi $D = \bar C \cdot S_{in} + C \cdot D_i$ ($C$ = kontrol ucu).
  - Aynı yapı 2x1 MUX ve D-FF ile daha esnek kurulabilir: MUX'un 0 girişine seri giriş (ya da önceki bitin $Q$'su), 1 girişine paralel veri bağlanır, bütün seçim uçları ortaktır (ekrandan, 02:35:00).
- Senkron yukarı sayıcı bloğu
  - Uçlar: enable, load, $D_0$–$D_3$, saat, carry ve $Q_0$–$Q_3$ (ekrandan, 02:40:00). Enable ve load senkrondur.
  - Carry load'a bağlanıp $D = 0000$ verilirse 0–15 arası sürekli sayar. $D_0 D_1 D_2 D_3 = 1010$ (yani 5) verilirse taşmadan sonra 5'ten başlar.
  - 5, 6, 7, 8 sayması için $Q_3$ load'a bağlanır (8 = 1000, $Q_3$'ün 1 olduğu tek durum). Herhangi bir sayıda yükleme için o sayının minterm'i (10 için $Q_3 \bar Q_2 Q_1 \bar Q_0$) load'a bağlanır.
- RAM ve ROM'a giriş
  - RAM okunup yazılabilen, adreslenebilen bellektir. Yazmaçtan ucuzdur ve çok veri tutar ama erişimi daha yavaştır.
  - $2^m \times n$ RAM: $m$ bitlik adres, her gözde $n$ bit veri. Örnek: $32 \times 8$ bit RAM, 5 bit adres ve 8 bit veri (ekrandan, 02:50:00).
  - Adres seçimi $m \times 2^m$ dekoderle yapılır. Okumada çıkıştaki üç durumlu (tri-state) tamponlar açılır, yazmada veri seçilen göze paralel yüklenir.
  - ROM'da write ucu ve veri girişi yoktur, yalnız adres verilip okunur (ekrandan, 02:55:00). Enerji kesilince RAM'deki veri kaybolur, ROM'daki kalır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tasarım adımları sırası
  - Kaç flip-flop gerektiğini bulmak, durum diyagramını çizmek, ters tabloyla flip-flop girişlerini doldurmak, Karnaugh ile sadeleştirmek ve devreyi çizmek.
- Mealy/Moore seçimi
  - Çıkış girişlere ve duruma bağlıysa Mealy, yalnız duruma bağlıysa Moore kullanılır.
- Ters (uyarma) tablosunda don't care
  - JK'da $0 \to 0$ için $J=0$ yeter, $K$ ne olursa olsun durum korunur; bu yüzden $K = X$ yazılır. Bu kısım sık karıştırılır.
- Senkron/asenkron farkı
  - Sınavda "devre asenkron mu" sorulursa saatlerin aynı kaynaktan gelip gelmediğine bakılır.
- Flip-flop sayısı durum sayısına bağlıdır
  - Gösterilen sayıların büyüklüğüne değil, durum sayısına bakılır. 2, 3, 4, 5 sayan sayıcı için de 2 flip-flop yeter; 6 durum için 3 gerekir.
- Shift register'da kapı gecikmesi
  - Saat kenarında her flip-flop bir önceki flip-flop'un eski değerini alır; çıkış belirli bir gecikmeyle değiştiği için değerler "dinamik" güncellenmez.
- Sayıcıların önemi
  - Mikroişlemcilerdeki zamanlayıcılar (timer), watchdog timer ve PWM gibi yapılarda sayıcılar kullanılır.

## Kısa Tekrar Notları

- Ardışıl devre = kombinasyonel lojik + hafıza elemanı.
- Mealy: $Z = f(x, q)$; Moore: $Z = f(q)$.
- T ters tablosu: $00:0$, $01:1$, $10:1$, $11:0$.
- JK ters tablosu: $00: 0X$, $01: 1X$, $10: X1$, $11: X0$.
- Seri toplayıcı (T-FF): $T = \bar x \bar y q + x y \bar q$, $S = q \oplus x \oplus y$.
- 1-2-3-4 sayıcı (JK-FF): $J_1 = q_2$, $K_1 = \bar q_2$, $J_2 = \bar q_1$, $K_2 = q_1$, $Z_1 = q_1 \bar q_2$, $Z_2 = q_2$, $Z_3 = \overline{q_1 \oplus q_2}$.
- $n$ durum için $\lceil \log_2 n \rceil$ flip-flop.
- İlk durum asenkron preset/clear ile ayarlanır.
- D-FF'de $\bar Q \to D$ ya da T-FF'de $T=1$: frekans bölücü (0,1,0,1).
- Q'dan bir sonrakinin saatine bağlanan yükselen kenarlı asenkron zincir geri sayar.
- Shift register: $Q_i \to D_{i+1}$, ortak saat; paralel yüklemeli shift register'da seçim $\overline{S}/L$ ile yapılır.
- Senkron sayıcıda başlangıç değeri $D$ uçlarından, bitiş koşulu load'a bağlanan sinyalden belirlenir.
- $2^m \times n$ bellek: $m$ adres biti, $n$ veri biti.

## Detaylı Açıklamalar

- Seri toplayıcı örneğinde paralel bir toplayıcıdaki 32 tam toplayıcı yerine tek bir toplayıcı bloğu zaman içinde tekrar tekrar kullanılır. Her saat aralığında gelen $x_i$ ve $y_i$ bitleri, bir önceki adımdan saklanan elde ile toplanır. Elde bir flip-flop'ta tutulduğu için devre ardışıldır. Doğruluk tablosu $x, y, q$ girişlerinden yeni elde $Q$ ve toplam $S$'yi verir. Tam toplayıcı tablosuyla aynıdır (ekrandan, 00:40:00):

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

  $T$ sütunu $q$ ile $Q$ farklı olduğunda 1'dir. Karnaugh haritasında $T$'nin iki 1'i komşu olmadığından sadeleştirme yapılamaz ve iki minterm doğrudan yazılır. $S$ haritası satranç tahtası desenindedir, yani üç değişkenin XOR'udur.

- 1-2-3-4 sayıcısında durum tablosu şöyledir (ekrandan, 00:55:00 ve 01:00:00):

  ```text
  q1 q2 | Q1 Q2 | J1 K1 J2 K2 | Z1 Z2 Z3 | sayı
   0  0 |  0  1 |  0  X  1  X |  0  0  1 | 1
   0  1 |  1  1 |  1  X  X  0 |  0  1  0 | 2
   1  0 |  0  0 |  X  1  0  X |  1  0  0 | 4
   1  1 |  1  0 |  X  0  X  1 |  0  1  1 | 3
  ```

  Bütün fonksiyonlar yalnız $q_1, q_2$ cinsindendir, çünkü Moore makinesinde bir sonraki durum ve çıkış yalnız mevcut duruma bağlıdır. İki değişkenli haritalarda don't care'ler gruplanarak $J_1 = q_2$, $K_1 = \bar q_2$, $J_2 = \bar q_1$, $K_2 = q_1$ bulunur. Devrede $J_1$ ikinci flip-flop'un $Q$'suna, $K_1$ ikinci flip-flop'un $\bar Q$'suna, $J_2$ birinci flip-flop'un $\bar Q$'suna, $K_2$ birinci flip-flop'un $Q$'suna bağlanır. $Z_2$ doğrudan $q_2$'dir, $Z_1$ bir AND, $Z_3$ bir XNOR kapısıyla elde edilir (ekrandan, 01:10:00).

- Asenkron sayıcı zaman diyagramında (ekrandan, 01:45:00) bütün flip-flop'lar 0 ile başlatılır. İlk yükselen kenarda $Z_1 = 1$ olur; $Z_1$'in 0'dan 1'e geçişi ikinci flip-flop'u, onun geçişi de üçüncüyü tetikler, böylece $Z_3 Z_2 Z_1 = 111$ (7) elde edilir. Sonraki kenarlarda 110 (6), 101 (5) ... diye geri sayar. Çıkışlar $\bar Q$'dan alınırsa $000, 001, 010, \dots$ diye ileri sayar.

- Paralel yüklemeli ötelemeli yazmaçta tablo satırları ayrı ayrı durumları gösterir, arka arkaya uygulanmaz. Yazmaçta $q_3 q_2 q_1 q_0$ dururken $\overline{S}/L = 0, S_{in} = 0$ seçilirse sonuç $0\,q_3 q_2 q_1$, $S_{in} = 1$ seçilirse $1\,q_3 q_2 q_1$ olur (ekrandan, 02:10:00). Kapılı devrede her bit için soldaki AND $\bar C$ ile seri/önceki biti, sağdaki AND $C$ ile paralel biti geçirir; OR bunları birleştirip flip-flop'un $D$ girişine verir. MUX'lu tasarımda aynı iş 2x1 MUX'larla yapılır. Paralel girişlere sabit 0 verilirse $C = 1$ iken bütün yazmaç aynı anda sıfırlanır.

- RAM'de dekoder, adres bitlerinin ondalık karşılığına göre tek bir satırı (Sel$_i$) seçer. Örneğin adres $00\dots0$ ise yalnız Sel$_0$ = 1 olur. Okuma için read = 1, write = 0 yapılır; çıkıştaki üç durumlu tamponlar seçilen gözün bitlerini data out'a geçirir. Yazmada write = 1 iken giriş verisi seçilen göze paralel yüklenir. ROM'da yazma kısmı tamamen kaldırılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
