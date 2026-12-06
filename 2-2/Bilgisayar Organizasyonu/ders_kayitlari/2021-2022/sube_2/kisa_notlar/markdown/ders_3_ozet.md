# Ders 3 Çalışma Özeti

## Genel Konular

- Ardışıl lojik devrelere giriş
  - Ardışıl devrede kombinasyonel lojiğe ek olarak depolama elemanları (flip-flop'lar) bulunur. Çıkış, dış girişlerden ve depolanan durumdan üretilir; durum bir sonraki işlem için geri beslenir.
  - Uygulama örnekleri: hız ayarlama devresi, mikrodenetleyicilerdeki zamanlayıcı ve sayıcı devreleri (girişsiz çalışıp her saat kenarında 1, 2, 3, 4 diye artan yapı).
  - Ders kitabı olarak Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabı takip ediliyor (ekrandan, 00:10:00).
- Mealy ve Moore makineleri
  - Mealy makinesinde çıkış hem girişe hem duruma bağlıdır; geçiş okunun üstüne "giriş/çıkış" yazılır.
  - Moore makinesinde çıkış yalnız duruma bağlıdır; çıkış durumun içine yazılır.
  - $n$ durum için $\lceil \log_2 n \rceil$ flip-flop yeter.
- Örnek 1: T flip-flop ile seri toplayıcı (Mealy)
  - Seri toplayıcı $X$ ve $Y$ sayılarının bitlerini en düşük anlamlı bitten başlayarak her saat adımında birer birer toplar, toplam bitini $S$ olarak verir ve eldeyi bir sonraki adıma geri besler.
  - Durum, eldedir: "son işlemde elde yok" (0) ve "elde var" (1). İki durum olduğu için $\log_2 2 = 1$ flip-flop yeter.
  - Çıkış hem girişe hem duruma bağlı olduğu için Mealy makinesi kullanılır (ekrandan, 00:20:00 ve 00:30:00).
  - Durum tablosu tam toplayıcı tablosuyla aynıdır; $q$ önceki elde, $Q$ sonraki elde. T girişi, T ters tanım bağıntısından doldurulur (ekrandan, 00:35:00 ve 00:40:00).
  - Sonuç: $T = x\,y\,\bar{q} + \bar{x}\,\bar{y}\,q$ ve $S = x \oplus y \oplus q$.
- Flip-flop ters tanım (uyarma) bağıntıları
  - T: durum değişiyorsa $T=1$, değişmiyorsa $T=0$ ($q\,Q$: 00→0, 01→1, 10→1, 11→0) (ekrandan, 00:40:00).
  - JK: 00→$J=0, K=x$; 01→$J=1, K=x$; 10→$J=x, K=1$; 11→$J=x, K=0$ (ekrandan, 01:00:00).
  - D: $D = Q$ (yeni durum doğrudan girişe verilir).
  - Bu tablolar düz tanım tablosundan çıkarılabilir; ezberlenmesi gerekmez.
- Örnek 2: JK flip-flop ile 1, 2, 3, 4 sayan senkron sayıcı (Moore)
  - Dış giriş yoktur, çıkış yalnız duruma bağlıdır, bu yüzden Moore makinesidir. 4 durum için $\log_2 4 = 2$ flip-flop yeter (ekrandan, 00:50:00).
  - Durum kodlaması Karnaugh haritasında kolaylık olsun diye Gray sırasıyla seçildi: 1→00, 2→01, 3→11, 4→10.
  - 4 sayısı 3 bit gerektirdiği için çıkış $Z_1 Z_2 Z_3$ (üç bit, $Z_3$ en düşük anlamlı) olur.
  - Flip-flop girişleri (ekrandan, 01:10:00): $J_1 = q_2$, $K_1 = \bar{q}_2$, $J_2 = \bar{q}_1$, $K_2 = q_1$.
  - Çıkışlar (düzeltilmiş hali, ekrandan, 01:35:00): $Z_1 = q_1 \bar{q}_2$, $Z_2 = q_2$, $Z_3 = \bar{q}_1\bar{q}_2 + q_1 q_2 = q_1 \odot q_2$.
  - İki flip-flop'un saati ortaktır; senkron tasarımın en kritik şartı budur.
- İlk durum sorunu ve ilklendirme
  - 0-5 arası sayan bir sayıcıda 3 flip-flop gerekir ve kullanılmayan 6, 7 durumları oluşur. Enerji verildiğinde flip-flop içindeki değer bilinmez; sayıcı 6'dan başlarsa ne yapacağı belirsizdir.
  - Çözüm: saymaya başlamadan önce flip-flop'ları set/reset (preset/clear) uçlarıyla bilinen bir değere ilklendirmek. Kullanılmayan durumlara don't care vermek de tasarımda kullanılır.
- Asenkron (ripple) sayıcı
  - Senkron sayıcıda bütün flip-flop'lar aynı saati paylaşır; asenkron sayıcıda bir flip-flop'un saati başka bir flip-flop'un çıkışından gelir.
  - 0-7 sayan bir sayıcıda en düşük bit her adımda, ikinci bit iki adımda bir, üçüncü bit dört adımda bir değişir; her bit bir öncekinin yarı frekansındadır (ekrandan, 01:45:00).
  - $\bar{Q}$ çıkışı $D$ girişine bağlanan D flip-flop her saat kenarında durum değiştirir ve saat frekansını ikiye böler (16 Hz → 8 Hz). Aynı iş $T=1$ verilen T flip-flop ya da $J=K=1$ verilen JK flip-flop ile de yapılır.
  - Üç D flip-flop'u art arda bağlayıp her birinin $Q$ çıkışını bir sonrakinin saatine verince, yükselen kenarla tetiklenen flip-flop'larla devre aşağı doğru sayar (7, 6, 5, ...) (ekrandan, 01:55:00 ve 02:00:00).
  - Yukarı saydırmak için iki çözüm: çıkışları $\bar{Q}$'lardan okumak ya da düşen kenarla tetiklenen flip-flop kullanmak.
- Yazmaçlar (register)
  - Paralel yüklemeli yazmaç: saatleri ortak D flip-flop'lar alt alta dizilir; saat kenarında $D_3..D_0$ girişleri aynı anda $Q_3..Q_0$'a geçer (ekrandan, 02:05:00).
  - Kaydırmalı yazmaç (shift register): flip-flop'lar seri bağlanır, birinin $Q$'su bir sonrakinin $D$'sine gider; her saat kenarında bütün bitler bir sağa kayar (ekrandan, 02:10:00). Seri gelen veriyi $n$ saat sonunda paralel hale getirir.
  - İki adet 8 bitlik kaydırmalı yazmaç seri bağlanarak 16 bitlik kaydırmalı yazmaç elde edilir.
  - Paralel erişimli kaydırmalı yazmaç: $\overline{S}/L$ (shift/load) ucu 0 ise kaydırır, 1 ise paralel yükler (ekrandan, 02:15:00 ve 02:20:00). Her flip-flop'un girişi $D_i = \bar{C}\cdot SI + C \cdot DI$ biçimindedir.
  - Aynı yazmaç dört adet 2x1 MUX ile de kurulabilir: MUX'ların 0 girişleri kaydırma zincirine, 1 girişleri paralel girişlere bağlanır, seçim uçları ortak $\overline{S}/L$'ye gider (ekrandan, 02:30:00 ve 02:35:00).
- Yükleme uçlu 4 bitlik senkron yukarı sayıcı
  - Uçları: enable, load, $D_0..D_3$, clock; çıkışlar $Q_0..Q_3$ ve carry (ekrandan, 02:50:00). Enable 1 iken sayar, 0 iken değerini korur; load 1 iken $D$ değerlerini yükler; carry taşmayı gösterir.
  - 0-15 sayan sayıcıyı 0-10 sayan hale getirmek için sayı 10'a ($Q_3Q_2Q_1Q_0 = 1010$) gelince load etkinleştirilir ve $D$ uçlarına 0000 verilir. Algılama $\bar{q}_0 q_1 \bar{q}_2 q_3$ ile ya da yalnız $q_3 q_1$ ile yapılabilir (ekrandan, 02:55:00).
  - 5-12 arası saydırmak için 12'yi $q_3 q_2$ ile algılayıp load'a vermek ve $D$ uçlarına 5'i (0101) vermek yeterlidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mealy ile Moore arasındaki seçim
  - Çıkış hem girişe hem duruma bağlıysa Mealy, yalnız duruma bağlıysa Moore kullanılır. Seri toplayıcı Mealy, girişsiz sayıcı Moore örneğidir.
- Ters tanım bağıntıları ezberlenmez
  - Düz tanım tablosundan "önceki durumdan sonraki duruma hangi giriş götürür?" diye sorarak çıkarılır. Önemli olan flip-flop'un nasıl çalıştığını anlamaktır.
- Senkron devrede saatler ortak olmalı
  - Bütün flip-flop'ların saatleri aynı kaynaktan beslenmelidir; aksi halde işlemler aynı anda yürümez.
- İlk durumun önemi
  - Kullanılmayan durumlar olan sayıcılarda flip-flop'lar başlangıçta bilinen bir değere ilklendirilmelidir.
- Moore çıkışı mevcut duruma aittir
  - Hoca sayıcı örneğinde önce çıkışları sonraki duruma göre yazdı, aradan sonra bunu düzeltti: her satırdaki çıkış o satırdaki mevcut durumun gösterdiği sayıdır.
- Kaydırmalı yazmaçta kapı gecikmesi
  - Saat kenarında bütün flip-flop'lar aynı anda örnekler; önceki flip-flop'un yeni çıkışı, gecikme yüzünden aynı kenarda bir sonrakine geçmez. Bu sayede her kenarda veri tam bir bit kayar.

## Kısa Tekrar Notları

- $n$ durum → $\lceil \log_2 n \rceil$ flip-flop.
- Mealy: $Z = f(x, q)$; Moore: $Z = f(q)$.
- T uyarma: değişim varsa 1. JK uyarma: $0\to0$: $0x$, $0\to1$: $1x$, $1\to0$: $x1$, $1\to1$: $x0$. D uyarma: $D = Q$.
- Seri toplayıcı (T-FF): $T = x y \bar{q} + \bar{x}\bar{y} q$, $S = x \oplus y \oplus q$.
- 1-2-3-4 sayıcı (JK-FF, Gray kodlu durumlar): $J_1 = q_2$, $K_1 = \bar{q}_2$, $J_2 = \bar{q}_1$, $K_2 = q_1$; $Z_1 = q_1\bar{q}_2$, $Z_2 = q_2$, $Z_3 = q_1 \odot q_2$.
- $\bar{Q} \to D$ bağlı D-FF frekansı ikiye böler.
- Ripple sayıcı (yükselen kenar, $Q$ → sonraki saat) aşağı sayar; $\bar{Q}$'dan okumak ya da düşen kenar kullanmak yukarı saydırır.
- Paralel yazmaç: ortak saat, paralel $D$; kaydırmalı yazmaç: seri bağlı $Q \to D$.
- Paralel erişimli kaydırmalı yazmaç: $D_i = \bar{C}\,SI + C\,DI$; MUX ile de kurulur.
- Yükleme uçlu sayıcıda hedef değer algılanıp load'a verilerek sayma aralığı değiştirilir.

## Detaylı Açıklamalar

- Seri toplayıcının tasarımı
  - Seri toplayıcı bir kutu olarak düşünülür: her saat adımında $X$ ve $Y$'nin aynı sıradaki bitleri girer, toplam biti $S$ çıkar. Elde kutunun içinde saklanır ve bir sonraki bit toplamasında kullanılır. Saklanacak tek bilgi elde olduğu için tek bir flip-flop yeter.
  - Durum diyagramında iki durum vardır. Elde yokken (durum 0) girişler 00, 01, 10 ise toplam sırasıyla 0, 1, 1 olur ve durum değişmez; 11 gelince çıkış 0, elde 1 olur ve durum 1'e geçilir. Elde varken (durum 1) 01, 10, 11 girişleri sırasıyla 0, 0, 1 çıkışı verir ve durum 1'de kalır; 00 gelince çıkış 1 olur ve durum 0'a döner (ekrandan, 00:30:00).
  - Doğruluk tablosu $x, y, q$ sütunlarından ve $Q, S, T$ çıktılarından oluşur. $T$ sütunu, $q$ ile $Q$ farklıysa 1 yapılarak doldurulur: yalnız $x y q = 001$ ve $110$ satırlarında $T = 1$'dir (ekrandan, 00:35:00). Karnaugh haritasında iki 1 komşu olmadığından gruplama yapılamaz ve $T$ iki minterimin toplamı olarak kalır.
  - $S$ haritasında 1'ler çapraz dizildiği için $S = x \oplus y \oplus q$ yazılır.
  - Devre: $x$, $y$ ve $\bar{q}$ bir AND kapısına; $\bar{x}$, $\bar{y}$ ve $q$ ikinci bir AND kapısına girer; iki AND çıkışı bir OR kapısında birleşip $T$ girişine gider. $S$ ise $x$, $y$ ve $q$'nun XOR'udur.
- Senkron sayıcının tasarımı
  - Durum tablosunda giriş sütunu yoktur; yalnız önceki durum $q_1 q_2$, sonraki durum $Q_1 Q_2$, flip-flop girişleri $J_1 K_1 J_2 K_2$ ve çıkışlar $Z_1 Z_2 Z_3$ vardır (ekrandan, 01:00:00).
  - Geçişler: 00→01, 01→11, 10→00, 11→10. Her flip-flop için $q_i \to Q_i$ geçişi JK uyarma tablosundan okunur. Örneğin $q_1$: 0→0 ($J_1 K_1 = 0x$), 0→1 ($1x$), 1→0 ($x1$), 1→1 ($x0$).
  - İki değişkenli Karnaugh haritalarından $J_1 = q_2$, $K_1 = \bar{q}_2$, $J_2 = \bar{q}_1$, $K_2 = q_1$ bulunur. Devrede birinci flip-flop'un $J$ ucuna ikinci flip-flop'un $Q$'su, $K$ ucuna $\bar{Q}$'su bağlanır; ikinci flip-flop'un $J$ ucuna birincinin $\bar{Q}$'su, $K$ ucuna $Q$'su bağlanır.
  - Moore çıkışı, mevcut durumun temsil ettiği sayıdır: 00→001, 01→010, 11→011, 10→100. Bu tablodan $Z_1 = q_1\bar{q}_2$, $Z_2 = \bar{q}_1 q_2 + q_1 q_2 = q_2$ ve $Z_3 = \bar{q}_1\bar{q}_2 + q_1 q_2$ (XNOR) çıkar (ekrandan, 01:35:00).
  - Durumlar Gray sırasıyla değil de 00, 01, 10, 11 diye kodlansaydı tasarımın kalıbı benzer kalırdı, ama hangi ucun nereye bağlanacağı ve hangi değillerin kullanılacağı değişirdi.
- Asenkron sayıcının dalga şekli
  - Saatin her yükselen kenarında birinci flip-flop durum değiştirir ve bir sonraki yükselen kenara kadar değerini korur; bu yüzden $Q$'nun frekansı saatin yarısıdır. Bu çıkış ikinci flip-flop'un saatine verilince ikinci flip-flop'un frekansı bir yarıya daha düşer.
  - Dalga şekilleri okunduğunda ardışık aralıklarda 7, 6, ... değerleri görülür, yani devre geriye sayar. Başlangıç değeri değişse de sayma yönü değişmez; bu nedenle burada ilklendirme sorunu yönü düzeltmez.
  - $\bar{Q}$ çıkışları okunursa ya da flip-flop'lar düşen kenarda tetiklenirse sayıcı 1, 2, 3, ... diye yukarı sayar (ekrandan, 02:00:00).
  - Ders sonrası not: Hoca bir yerde "ripple counter senkron bir sayıcı", az önce tasarlanan JK sayıcı için de bir kez "asenkron sayıcı" dedi. Doğrusu tersidir: ortak saatli JK sayıcı senkron, ripple sayıcı asenkrondur. Hoca hemen ardından bu anlamda anlatmaya devam etti.
- Paralel erişimli kaydırmalı yazmacın doğruluk tablosu
  - Saat kenarında $\overline{S}/L = 0$ ve $SI = 0$ ise çıkış $0\,q_3\,q_2\,q_1$ olur ($q_0$ dışarı atılır); $SI = 1$ ise $1\,q_3\,q_2\,q_1$ olur. $\overline{S}/L = 1$ ise seri giriş ne olursa olsun paralel girişteki $a\,b\,c\,d$ değeri yüklenir. Saat kenarı yoksa önceki durum korunur (ekrandan, 02:20:00).
  - Her flip-flop'un önündeki iki AND ve bir OR kapısı aslında 2x1 MUX'tur. İlk flip-flop'ta $SI$ dışarıdan gelen seri giriştir; sonraki flip-flop'larda $SI$, bir önceki flip-flop'un çıkışıdır.
  - MUX'lu tasarımda $C = 1$ iken paralel girişlerin hepsi 0'a bağlanırsa yazmaç her yüklemede sıfırlanır; bu bir resetleme gibi kullanılabilir. Daha büyük MUX'larla (4x1 vb.) seçilebilecek kaynak sayısı artırılabilir; bu yüzden MUX'lu yapı daha genel ve kullanışlıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
