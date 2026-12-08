# Ders 4 Çalışma Özeti: Lojik Fonksiyonların İndirgenmesi, Karnaugh Haritaları ve Türetilmiş Kapılar

## Genel Konular

- Lojik fonksiyonların indirgenmesi
  - Amaç, fonksiyonun doğruluk tablosunu (çıkış değerlerini) hiç değiştirmeden ifadeyi daha az terimle ve daha az değişkenle yazmaktır.
  - Daha kısa ifade daha az kapı, daha az giriş ve daha az entegre (çip) demektir; tasarım ve maliyet açısından daha uygundur.
  - Üç yöntem sayıldı: görüşe dayalı indirgeme, Karnaugh haritası (Karnaugh map) yöntemi ve Quine-McCluskey (tablo) yöntemi.
- Görüşe dayalı indirgeme
  - Boole cebri kuralları (ortak paranteze alma, De Morgan, $x + x' = 1$, $x + yz = (x+y)(x+z)$) sezgiyle uygulanır.
  - Örnek: $f(a,b,c,d) = a'bc' + ad + bc'd' = ad + bc'$ (ekrandan, 00:25:00).
  - Örnek: $f(x,y,z) = \sum(0,4) = x'y'z' + xy'z' = y'z' = (y+z)'$ (ekrandan, 00:25:00).
- Karnaugh haritası
  - 1952'de Veitch'in önerdiği diyagramı 1953'te Karnaugh geliştirmiştir (ekrandan, 00:35:00).
  - Doğruluk tablosundaki değerler bir matrise yerleştirilir: 2 değişken için $2\times2$, 3 değişken için $2\times4$ ya da $4\times2$, 4 değişken için $4\times4$.
  - Satır ve sütun etiketleri $00, 01, 11, 10$ sırasıyla yazılır; komşu iki hücre arasında yalnız bir bit değişir (Hamming uzaklığı 1).
- Hamming uzaklığı
  - İki ikili sayının aynı basamaklarında farklı olan bit sayısıdır.
  - $\text{hamm}(010, 111) = 2$; $\text{hamm}(10110101, 11001110) = 6$ (ekrandan, 00:40:00).
- Karnaugh yönteminde komşuluk kavramı
  - $n$ değişkenli bir fonksiyonda $2^k$ tane terim kısalıp $(n-k)$ çarpanlı tek bir terime dönüşürse bu $2^k$ terim $k$'ıncı dereceden komşudur (ekrandan, 00:50:00).
  - Teorem 1: iki terim, haritada yan yana (komşu) ise birinci dereceden komşudur; 4 değişkende 3 çarpanlı terim kalır.
  - Teorem 2: dört terim, haritada bir sıra ya da bir kare oluşturuyorsa ikinci dereceden komşudur; 4 değişkende 2 çarpanlı terim kalır.
  - Teorem 3: sekiz terim, haritada komşu iki sıra oluşturuyorsa üçüncü dereceden komşudur; 4 değişkende tek değişken kalır.
  - Teorem 4: on altı terim bütün alanı kaplıyorsa dördüncü dereceden komşudur; 4 değişkende $f = 1$ olur.
  - Harita "soba borusu" gibi düşünülür: sağ ve sol kenarlar, üst ve alt kenarlar, dört köşe birbirine komşudur.
- Çarpımlar toplamı ve toplamlar çarpımı
  - Haritadaki 1'ler gruplanırsa çarpımlar toplamı (SOP) elde edilir; 1 olan değişken düz, 0 olan değişken tümleyenli yazılır.
  - Haritadaki 0'lar gruplanırsa toplamlar çarpımı (POS) elde edilir; bu kez 0 olan değişken düz, 1 olan değişken tümleyenli yazılır ve terimler toplam biçimindedir.
  - İki gösterim farklı devrelerle gerçeklenir ama aynı doğruluk tablosunu üretir.
- Eksik tanımlı Boole işlevleri (keyfi / don't care durumları)
  - Bazı girişlerde çıkışın 0 ya da 1 olması önemsizdir; bu hücreler $\phi$ ile gösterilir ve $\sum_\phi(\dots)$ olarak ayrıca verilir.
  - Hiç oluşmayan giriş kombinasyonları da keyfi durum olarak alınabilir.
  - $\phi$ hücreleri, en büyük komşuluğu sağlıyorsa 1, yeni terim doğuruyorsa 0 kabul edilir.
- Türetilmiş kapılarla temel lojik kapıların yapılması
  - Tümleme: NAND ya da NOR kapısının iki girişi birleştirilirse çıkış $a'$ olur.
  - VE: $ab = ((ab)')'$, yani NAND ardından girişleri birleştirilmiş NAND; ya da $ab = (a' + b')'$, yani iki NOR tümleyici ardından NOR.
  - VEYA: $a + b = ((a+b)')'$, yani NOR ardından girişleri birleştirilmiş NOR; ya da $a + b = (a'b')'$, yani iki NAND tümleyici ardından NAND.

## Hocanın Özellikle Vurguladığı Kısımlar

- İndirgemede fonksiyonun çıkış tablosu asla değişmez.
  - Sadeleşmiş ifade ile ilk ifade her giriş için aynı değeri üretmelidir.
- Görüşe dayalı indirgemede ara bir adımda durmamak gerekir.
  - Bulunan ifadenin daha da indirgenip indirgenemeyeceği her zaman kontrol edilmelidir; yöntem en sade sonucu garanti etmez.
- Karnaugh haritasında etiket sırası $00, 01, 11, 10$ olmalıdır.
  - $01$'den $10$'a geçilirse iki bit değişir; komşuluk bozulur.
- Gruplar olabildiğince büyük seçilmelidir.
  - Tek kalan bir 1, daha önce kullanılmış bir 1 ile tekrar gruplanabilir; tek başına bırakılırsa 4 değişkenli uzun bir terim çıkar.
  - Bütün 1'ler en büyük gruplarla kapsandıysa ayrıca bir grup eklenmez; her ek grup ifadeye fazladan bir terim katar.
- Keyfi durumlarda amaç en çok komşuluk, en az terimdir.
  - Bir $\phi$'yi 1 almak yeni bir terim doğuruyorsa o $\phi$ 0 kabul edilmelidir.
- Daha az kapı ve daha az çip daha az maliyet ve daha az güç tüketimi demektir.
  - $y'z'$ iki NOT ve bir AND isterken $(y+z)'$ tek bir NOR kapısıyla gerçeklenir.

## Kısa Tekrar Notları

- İndirgeme yöntemleri: görüşe dayalı, Karnaugh haritası, Quine-McCluskey.
- $x + x' = 1$, $xx' = 0$, $x + yz = (x+y)(x+z)$.
- De Morgan: $(ad)' = a' + d'$, $(a+d)' = a'd'$.
- Komşu hücreler arasındaki Hamming uzaklığı 1'dir; etiket sırası $00, 01, 11, 10$.
- $2^k$ terimlik komşuluk $(n-k)$ değişkenli tek bir terim verir.
- Harita kenarları ve köşeleri birbirine komşudur.
- 1'lerin gruplanması çarpımlar toplamını, 0'ların gruplanması toplamlar çarpımını verir.
- $\phi$ (don't care) hücreleri işine yaradığı kadar 1, gerisi 0 alınır.
- NAND ve NOR tek başına tümleme, VE ve VEYA kapılarını kurabilir.

## Detaylı Açıklamalar

- Görüşe dayalı indirgeme örneği (ekrandan, 00:20:00 ve 00:25:00)
  - $f(a,b,c,d) = a'bc' + ad + bc'd'$ ifadesinde önce $bc'$ paranteze alınır: $bc'(a' + d') + ad$.
  - De Morgan ile $a' + d' = (ad)'$ yazılır: $bc'(ad)' + ad$.
  - $x + yz = (x+y)(x+z)$ kuralıyla $(ad + bc')(ad + (ad)')$ olur. İkinci parantez $1$ olduğundan sonuç $f = ad + bc'$ olur.
  - Tahtada ilk yazımda $bc'$ yerine $ab'$ yazılmıştı; bir öğrencinin uyarısıyla derste düzeltildi.
- Minterm açılımı örneği (ekrandan, 00:25:00)
  - $f(x,y,z) = \sum(0,4)$ minimum terimler kanonik biçimidir. $0 = 000 \to x'y'z'$, $4 = 100 \to xy'z'$.
  - $x'y'z' + xy'z' = y'z'(x' + x) = y'z'$. De Morgan ile $y'z' = (y+z)'$, yani tek NOR kapısı.
- Karnaugh haritasının kurulması (ekrandan, 00:35:00 ve 00:45:00)
  - $f(x,y) = x + y$ için doğruluk tablosu $0,1,1,1$; $2\times2$ haritada yalnız $x=0, y=0$ hücresi 0'dır.
  - $f(x,y,z) = x + y + z$ için yalnız $000$ satırı 0'dır; harita $x$ satırlara, $yz$ sütunlara ($00, 01, 11, 10$) yazılarak $2\times4$ ya da $xy$ satırlara, $z$ sütunlara yazılarak $4\times2$ kurulabilir.
  - $f(x,y,z,w) = xy + wz$ için $4\times4$ harita kurulur: $zw = 11$ sütunu tümüyle 1, $xy = 11$ satırı tümüyle 1, diğer hücreler 0'dır.
  - Doğruluk tablosunu hızlı yazmak için satırlar dörtlü gruplara ayrılabilir.
- Birinci dereceden komşuluk örneği (ekrandan, 01:00:00 ve 01:05:00)
  - Haritadaki 1'ler $\sum(0,1,2,5,7,9,10,15)$ hücrelerindedir.
  - Gruplar: $x'yw$ (5, 7), $yzw$ (7, 15), $x'y'w'$ (0, 2; köşeler komşu), $y'zw'$ (2, 10; üst ve alt kenar komşu), $y'z'w$ (1, 9).
  - $10$ numaralı 1 tek başına bırakılsaydı $xy'zw'$ gibi dört değişkenli bir terim gelecekti; daha önce kullanılmış 2 ile gruplanınca $y'zw'$ olur.
  - Sonuç: $f = x'yw + yzw + x'y'w' + y'zw' + y'z'w$.
- İkinci ve üçüncü dereceden komşuluk örnekleri (ekrandan, 01:20:00, 01:25:00 ve 01:30:00)
  - Ortadaki kare ($ab \in \{01, 11\}$, $cd \in \{01, 11\}$) $bd$ verir.
  - $ab = 00$ satırının tamamı $a'b'$ verir.
  - Dört köşe $b'd'$; $ab \in \{00, 10\}$ ve $cd \in \{01, 11\}$ dörtlüsü $b'd$ verir.
  - Teorem 3 örneğinde orta iki sütun ($cd = 01, 11$) sekizli komşuluk olarak $d$ verir. Üst ve alt satırdaki 1'ler yalnız köşelerle alınırsa $d + b'd'$ çıkar; daha önce kullanılan 1'ler de katılıp üst ve alt satırların tamamı alınırsa $f = d + b'$ olur. İkincisi daha indirgenmiştir.
- Çarpımlar toplamı ve toplamlar çarpımı örneği (ekrandan, 01:35:00, 01:45:00 ve 01:50:00)
  - $f(a,b,c,d) = a'b'c' + b'cd' + a'bcd' + ab'c'$; 1'ler $0, 1, 2, 6, 8, 9, 10$ numaralı hücrelerdedir (yedi tane).
  - 1'lerden: $f = b'c' + b'd' + a'cd'$.
  - 0'lardan: $f = (c' + d')(b' + c)(a' + b')$.
  - İki ifade aynı doğruluk tablosunu üretir (python ile kontrol edildi).
- Minterm listesiyle verilen örnek (ekrandan, 01:50:00)
  - $f(a,b,c,d) = \sum(0,3,4,5,6,7,13,14)$.
  - Hücre numaraları: $ab=00$ satırı $0,1,3,2$; $ab=01$ satırı $4,5,7,6$; $ab=11$ satırı $12,13,15,14$; $ab=10$ satırı $8,9,11,10$.
  - Sonuç: $f = a'c'd' + bc'd + a'cd + bcd'$. Bütün 1'ler bu dört grupla kapsandığı için $ab = 01$ satırının tamamını ($a'b$) ayrıca almak gereksizdir; fazladan terim ekler.
- Keyfi durumlu örnek (ekrandan, 02:05:00 ve 02:10:00)
  - $f(a,b,c,d) = \sum(3,7,11,12,15) + \sum_\phi(0,10,13,14)$.
  - $13$ ve $14$ 1 kabul edilirse $ab = 11$ satırı $ab$ terimini verir; $cd = 11$ sütunu $cd$ terimini verir; $0$ ve $10$ 0 kabul edilir.
  - Sonuç: $f = cd + ab$. $10$ da 1 alınırsa fazladan $ac$ terimi gelir; bu yüzden 0 alınır.
- Türetilmiş kapılarla temel kapılar (ekrandan, 02:10:00 ve 02:15:00)
  - NAND: $(aa)' = a'$; NOR: $(a + a)' = a'$.
  - VE (1. yol, NAND): $f = ((ab)')'$; birinci NAND $(ab)'$ üretir, girişleri birleştirilmiş ikinci NAND tümler.
  - VE (2. yol, NOR): $f = (a' + b')'$; $a$ ve $b$ girişleri birleştirilmiş NOR'larla tümlenir, sonra bir NOR'a verilir.
  - VEYA (1. yol, NOR): $f = ((a + b)')'$; NOR ardından girişleri birleştirilmiş NOR.
  - VEYA (2. yol, NAND): $f = (a'b')'$; $a$ ve $b$ birer NAND ile tümlenir, sonra bir NAND'e verilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
