# Ders 1 Çalışma Özeti

## Genel Konular

- Mantığın amacı ve kullanım alanları
  - Mantık, doğru çıkarımı (inference) elde etme çalışmasıdır (ekrandan, 00:10:00).
  - Matematikte teoremleri ispatlamakta, bilgisayar bilimlerinde ise programların kendilerinden beklenen sonucu üretip üretmediğini kontrol etmekte kullanılır.
  - Örnek olarak $1+2+\dots+n = \frac{n(n+1)}{2}$ formülü ele alındı. Toplamı tersten yazıp alt alta toplamak ($n$ tane $n+1$, iki kez sayıldığı için 2'ye bölünür) bir ispat yoludur.
  - Deneme yanılma bir ifadenin yanlışlığını göstermekte çok etkilidir (tek karşı örnek yeter), ama doğruluğunu göstermek için kümedeki bütün elemanların denenmesi gerekir.
  - Programlamadaki `if`, `while`, `for` şart ifadeleri birer mantık ürünüdür; uzun bir şart yerine onun daha kısa değilini kontrol etmek daha iyi algoritma demektir.
- Önerme (proposition)
  - Sonucu kesinlikle doğru (true) ya da yanlış (false) olan ifadedir (ekrandan, 00:15:00). Hoca slayttaki "veya" sözcüğünü "ya da" diye düzeltti: bir önerme aynı anda hem doğru hem yanlış olamaz.
  - Öznel ifadeler ("Antalya güzel bir şehirdir"), emir cümleleri ("Pencereyi aç") ve dilek cümleleri ("Keşke bilge kişi olsaydım") önerme değildir.
  - $x < 5$ tek başına önerme değildir, çünkü $x$ bilinmeden kesin bir yargı yoktur. $x = 10$ bilgisiyle birlikte yanlış bir önerme olur.
  - "Dikdörtgenin köşegen uzunlukları eşittir" doğru bir önermedir; "dikdörtgenin kenar uzunlukları eşittir" yanlıştır.
  - Uzun bir sayının asal olduğunu söyleyen önerme, rakamları toplamı 3'e bölündüğü için yanlış bir önermedir: doğruluğunu göstermek zor, yanlışlığını göstermek kolaydır. <!-- BELİRSİZ: sayının rakamları karede ve altyazıda net okunmuyor -->
- Gösterimler ve bağlaçlar (connectives)
  - Önermeler $p, q, r, s, t$ gibi değişkenlerle gösterilir. "$p:$" yazımındaki iki nokta "öyle ki" anlamındadır.
  - $\therefore$ "sonuç olarak" (therefore), $\because$ "çünkü" (since, because) anlamındadır.
  - Bağlaçlar (ekrandan, 00:25:00): AND $\land$ (lojik devrelerde $\cdot$), OR $\lor$ (lojik devrelerde $+$), XOR $\veebar$ (lojik devrelerde $\oplus$), değil $\sim p$ (ayrıca $\bar p$, $p'$), ima $\rightarrow$, çift yönlü ima $\leftrightarrow$.
  - AND, OR ve NOT temel (basic) bağlaçlardır; diğerleri bunlardan türetilir.
- Doğruluk tablosu (truth table)
  - $n$ önerme için $2^n$ durum vardır. Doğru için 1, yanlış için 0 yazılır; bunlar sayı değil, doğruluk göstergesidir.
  - Tablo 0'dan başlatılır ve ikili sayma mantığıyla doldurulur: en sağdaki sütun birer birer, bir soldaki ikişer ikişer, sonraki dörder dörder değişir (ekrandan, 00:35:00).
- AND (conjunction)
  - Bütün operandlar 1 ise sonuç 1, en az biri 0 ise sonuç 0. Üç önermede 8 durumdan yalnız 1'i doğrudur ($1/2^3$).
  - Devre karşılığı seri bağlı iki anahtardır.
  - Programlamada kısa devre değerlendirme: AND'de ilk operand yanlışsa ikincisine bakılmaz.
  - Özellikler: $p \cdot 1 \equiv p$, $p' \cdot 1 \equiv p'$, $p \cdot 0 \equiv 0$, $p \cdot p' \equiv 0$ (ekrandan, 00:55:00).
- OR (inclusive disjunction)
  - En az bir operand 1 ise sonuç 1, ikisi de 0 ise 0. Küme karşılığı birleşimdir.
  - Devre karşılığı paralel bağlı iki anahtardır.
  - Özellikler: $p + 0 \equiv p$ (0 etkisiz eleman), $p + 1 \equiv 1$ (1 yutan eleman), $p + p' \equiv 1$, $p' + 0 \equiv p'$.
- XOR (exclusive or, "ya da")
  - Girişler aynıysa 0, farklıysa 1 (ekrandan, 01:00:00). Küme karşılığı simetrik farktır.
  - İki yönlü (iki konumlu) anahtarlarla kurulan devre ile gerçeklenir (ekrandan, 01:05:00).
  - Temel işlemlerle: $p \oplus q \equiv (\bar p \cdot q) + (p \cdot \bar q)$.
  - Kriptolojide çok kullanılır.
- Mantıksal denklik (logical equivalence)
  - İki önermenin doğruluk tablosundaki bütün değerleri aynıysa önermeler denktir ($\equiv$); "eşittir" denmez.
  - Örnek: $p \lor \sim p \equiv 1$.
- Değil (negation)
  - Tablodaki her değeri tersine çevirir. Küme karşılığı tümleyendir: evrensel küme eksi $p$.
  - Devrede anahtarın 0 ve 1 konumları yer değiştirir.
  - "3 pozitif sayıdır" önermesinin değili "3 pozitif sayı değildir"dir, "3 negatif sayıdır" değildir (sıfır da vardır).
  - "Not all my friends speak Spanish" cümlesi "arkadaşlarımın bir kısmı İspanyolca konuşur, bir kısmı konuşmaz" anlamına gelir.
- Birleşik önermeler
  - $((p \lor q) \land r)'$ için 8 satırlık tablo kuruldu (ekrandan, 01:35:00).
  - $(\sim p) \lor (\sim q)$ için tablo kuruldu: $1, 1, 1, 0$.
- Havuz örneği (lojik tasarıma giriş)
  - Dört seviye sensörlü bir havuzda "boşsa sinyal üret", "doluysa sinyal üret" gibi kurallardan 4 girişli, 1 çıkışlı bir sistem tanımlandı ve 16 satırlık tablo kuruldu (ekrandan, 01:45:00).
  - Fiziksel olarak imkânsız durumlar (üst sensör ıslak, alt sensör kuru) "don't care" (çarpı) olarak işaretlenir.
  - Çıkışı 1 olan satırlar AND terimleri olarak yazılıp OR ile birleştirilir; örneğin hepsi kuru satırı $S_1' S_2' S_3' S_4'$ olur.
- Bulanık mantık (fuzzy logic)
  - Klasik (Aristo) mantıkta üyelik %0 ya da %100'dür. Bulanık mantıkta bir değer birden fazla sınıfa, derecelerle ait olabilir (ekrandan, 01:55:00).
  - Kontrol sistemleri, çamaşır ve bulaşık makineleri gibi uygulamalarda kullanılır.
- Koşullu bağlaçlara giriş
  - "ise" (if) ve "ancak ve ancak" (if and only if, iff) bağlaçlarına kısaca değinildi; ayrıntısı sonraki derse kaldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Doğruluk tablosunu hızlı ve sistematik doldurmak
  - Satırlar ezberlenmez; ikili sayma mantığıyla 0'dan başlanarak yazılır. 4 değişkende 16 satırı ezberlemek mümkün değildir.
  - Hoca T/F yerine 0/1 kullanılmasını istedi, çünkü lojik devreler dersinde de bu gösterim kullanılır.
- Önerme olup olmamanın önce kontrol edilmesi
  - Önerme olmayan bir ifade için doğru ya da yanlış denmez. Önce kesin bir yargı olup olmadığına bakılır.
- Mantıksal işlemlerde cebirsel sadeleştirme yapılmaz
  - $p \cdot 0 \equiv p' \cdot 0$ olduğundan $p \equiv p'$ sonucu çıkarılamaz; "sıfırlar birbirini götürür" diye bir işlem yoktur.
- Değil alırken dikkat
  - "Pozitif değil" ile "negatif" aynı şey değildir; sıfır durumu unutulmamalıdır.
- Devre çiziminde anlamı korumak
  - OR devresinde anahtarın yanlış yere konması kısa devreye ve anlamın bozulmasına yol açar.

## Kısa Tekrar Notları

- Önerme: sonucu kesinlikle doğru ya da yanlış olan ifade.
- Öznel, emir ve dilek cümleleri önerme değildir; $x<5$ tek başına önerme değildir.
- $n$ önerme $\Rightarrow 2^n$ satır.
- AND: hepsi 1 ise 1 (seri devre, kesişim).
- OR: en az biri 1 ise 1 (paralel devre, birleşim).
- XOR: girişler farklıysa 1 (simetrik fark); $p \oplus q \equiv \bar p q + p \bar q$.
- NOT: tümleyen; "pozitif değil" $\neq$ "negatif".
- $p\cdot1\equiv p$, $p\cdot0\equiv0$, $p\cdot p'\equiv0$, $p+0\equiv p$, $p+1\equiv1$, $p+p'\equiv1$.
- Denklik: bütün satırlar aynı ise $\equiv$.
- Bulanık mantıkta üyelik derecelidir, klasik mantıkta 0 ya da 1'dir.

## Detaylı Açıklamalar

- Mantık ve ispat
  - Bir ifadenin doğruluğu ya da yanlışlığı ispat edilebilir. $1+\dots+n$ için yanlışlıkla $\frac{n(n+2)}{2}$ verilseydi, $n=3$ için sol taraf $6$, sağ taraf $\frac{3\cdot5}{2}=7{,}5$ çıkar ve tek karşı örnekle formülün yanlış olduğu gösterilir. Doğruluğu ise her $n$ için gösterilmelidir; bu yüzden deneme yanılma doğruluk ispatında yetersizdir.
  - Bilgisayar bilimlerinde iyi algoritma, işi daha hızlı ya da daha az bellekle yapan algoritmadır. Bütün durumlarla doğruluk göstermek yerine tek bir değerle yanlışlık göstermek bu doğaya daha uygundur.
- Doğruluk tablosunun kuruluşu
  - Onluk sistemde birler, onlar, yüzler basamağı nasıl varsa, ikili sistemde de 1'ler, 2'ler, 4'ler basamağı vardır. Üç değişkenli tabloda en sağdaki sütun $0,1,0,1,\dots$; ortadaki $0,0,1,1,\dots$; soldaki dört 0 ve dört 1 ile doldurulur. Satırların onluk karşılıkları 0'dan 7'ye kadar gider.
  - Tablodaki satırların sırası sonucu değiştirmez, ama sistematik yazmak hatayı azaltır.
- AND örnekleri
  - "Devamsızlık 10 saatin altında ve not ortalaması 60'ın üzerinde ise başarılı" kuralında $p$: devamsızlık $<10$, $q$: ortalama $>60$ alınır; $p \land q = 1$ başarılı, $0$ başarısız demektir. Program kodunda bu `if (d < 10 && N > 60)` biçimine karşılık gelir (ekrandan, 00:40:00).
  - "Kaplan vahşi bir hayvandır" (1) ve "Balina bir sürüngendir" (0) önermelerinin AND'i 0'dır.
  - Birleşik önermede yalnız operatörün bağladığı operandlara bakılır; tabloda başka değişken sütunları olsa da sonuç onlardan etkilenmez.
- OR örnekleri
  - "Devamsızlık 10'dan büyük veya ortalama 60'tan küçükse öğrenci kalır" kuralı OR ile kurulur. Kanun ve yönetmelik maddeleri "ve" ile bağlıysa şart sıkı, "veya" ile bağlıysa daha gevşektir.
  - Slayttaki örnek: "Cüneyt programcıdır veya Zeynep avukattır" önermesi, bileşenlerden en az biri doğruysa doğrudur.
- XOR'un devresi ve ifadesi
  - İki konumlu iki anahtar kullanılır. $p=0, q=1$ ya da $p=1, q=0$ olduğunda devre tamamlanır, lamba yanar; $p=q$ olduğunda devre açık kalır.
  - Tablodaki 1 olan satırlar ($p=0,q=1$ ve $p=1,q=0$) AND terimleri olarak yazılıp OR ile birleştirilir: $(\bar p \cdot q) + (p \cdot \bar q)$. Hoca bunu sayma kurallarına bağladı: "ve" çarpma kuralına, "veya" toplama kuralına benzer. Bu ifade iki AND, iki NOT ve bir OR gerektirir; bu yüzden elektronikte ve şifrelemede XOR kapısı pratiktir.
- Bulanık mantık örneği
  - Bir meyve suyunda şeker 80 gramın üzerinde ise "şekerli", altında ise "şekersiz" kuralında üyelik keskindir: 79 gram %100 şekersiz, 81 gram %0 şekersiz sayılır.
  - Bulanık mantıkta "az", "orta", "çok" şekerli gibi örtüşen üçgen üyelik fonksiyonları tanımlanır (ekrandan, 01:55:00). Örtüşme bölgesindeki bir değer (örneğin 25) hem "az" hem "orta" sınıfına belli yüzdelerle aittir; 35 gibi bir değer yalnız "orta" sınıfına bir yüzdeyle aittir. Hoca sınır değerlerinin uydurma olduğunu belirtti.
  - Bulanık mantık klasik mantığı dışlamaz, onu kapsar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
