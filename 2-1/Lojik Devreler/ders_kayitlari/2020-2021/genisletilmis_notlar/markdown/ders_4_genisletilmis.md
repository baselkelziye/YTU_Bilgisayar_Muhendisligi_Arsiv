# Ders 4 Genişletilmiş Notu: Lojik Fonksiyonların İndirgenmesi, Karnaugh Haritaları ve Türetilmiş Kapılar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. İndirgeme Neden Gerekli?
- 2. Görüşe Dayalı İndirgeme
- 3. Karnaugh Haritasına Giriş
- 4. Hamming Uzaklığı ve Etiket Sırası
- 5. Dört Değişkenli Harita
- 6. Karnaugh Yönteminde Komşuluk Kavramı
- 7. Birden Toplamlar Çarpımına: 0'larla İndirgeme
- 8. Minterm Listesiyle Verilen Fonksiyon
- 9. Eksik Tanımlı Boole İşlevleri (Keyfi Durumlar)
- 10. Türetilmiş Kapılarla Temel Lojik Kapıların Yapılması
- Örnek Sorular
- Dersin Toparlaması

## 1. İndirgeme Neden Gerekli?

Bu haftanın konusu lojik fonksiyonların indirgenmesidir. Bir fonksiyonun çok sayıda giriş parametresi olabilir ve onu uzun bir lojik ifadeyle yazmış olabiliriz. Sorulan soru şudur: Aynı fonksiyonu daha basit, daha az terimle yazmak mümkün müdür?

Burada en önemli koşul, farklı giriş değerlerine karşılık gelen **çıkış değerlerinin hiç değişmemesidir**. Fonksiyonun doğruluk tablosundaki 0 ve 1'ler korunur; yalnız ifadedeki terim sayısı ve terimlerdeki değişken sayısı azaltılır. Hoca bunu bir örnekle sezdirdi: üç ayrı terimden oluşan uzun bir ifade üç girişli ve iki girişli AND kapıları, NOT kapıları ve bir OR kapısı ister. Aynı fonksiyon tek bir üç girişli terime indirgenebiliyorsa, devre tek bir üç girişli kapıyla kurulur. İki ifade aynı çıkışı ürettiği sürece, kısa olan hem tasarım hem maliyet bakımından daha uygundur.

Derste üç indirgeme yöntemi sayıldı (ekrandan, 00:15:00):

- Görüşe dayalı indirgeme: giriş değişken sayısı azken Boole cebri kurallarıyla elle yapılır.
- Karnaugh haritası (Karnaugh map) yöntemi.
- Quine-McCluskey yöntemi (tablo yöntemi).

## 2. Görüşe Dayalı İndirgeme

### 2.1 Dört değişkenli örnek

Tahtadaki örnek (ekrandan, 00:15:00 ve 00:25:00):

$$f(a,b,c,d) = a'bc' + ad + bc'd'$$

Adım adım indirgeme:

1. Birinci ve üçüncü terimde $bc'$ ortaktır, paranteze alınır: $f = bc'(a' + d') + ad$.
2. De Morgan kuralına göre $(ad)' = a' + d'$ ve $(a + d)' = a'd'$ olduğundan parantez $(ad)'$ olarak yazılır: $f = bc'(ad)' + ad$.
3. $x + yz = (x + y)(x + z)$ kuralı uygulanır ($x = ad$, $y = bc'$, $z = (ad)'$): $f = (ad + bc')\,(ad + (ad)')$.
4. İkinci parantezde bir ifade ile tümleyeni toplanıyor. Biri 1 ise öteki 0'dır, dolayısıyla toplam her zaman 1'dir: $ad + (ad)' = 1$.
5. Sonuç: $f = ad + bc'$.

**Soru:** Bir öğrenci ikinci satırdaki adımı anlamadığını, $bc'$ yerine başka bir terimin yazıldığını söyledi. **Cevap:** Hoca kontrol etti; tahtada $bc'$ yerine yanlışlıkla $ab'$ yazılmıştı. Düzeltildi ve sonuç $ad + bc'$ oldu. Python ile her 16 giriş için ilk ifade ile sonucun aynı olduğu kontrol edildi.

> **Hocanın vurgusu:** Görüşe dayalı indirgeme bizim bilgimize dayanır. İndirgeme yaptık, ama daha fazla indirgeyebilir miyiz, en sade hâline getirdik mi, bunu iyi araştırmak gerekir. Ara bir adımda (örneğin $bc'(ad)' + ad$ satırında) bırakılırsa ifade en sade hâline gelmemiş olur.

### 2.2 Minimum terimler biçiminden indirgeme

Bir fonksiyon minimum terimler (minterm) ya da maksimum terimler (maxterm) kanonik biçimiyle de verilebilir. Örnek (ekrandan, 00:25:00):

$$f(x,y,z) = \sum(0, 4)$$

Bu, minimum terimler kanonik biçimidir; fonksiyonun 1 olduğu satır numaraları verilmiştir. Üç değişken olduğu için her sayı üç bitle yazılır, 0 olan bit tümleyenli, 1 olan bit düz değişken olur:

- $0 = 000 \to x'y'z'$
- $4 = 100 \to xy'z'$

$$f = x'y'z' + xy'z' = y'z'(x' + x) = y'z'$$

Burada $x' + x = 1$ olduğu için etkisizdir. Bir adım daha atılabilir: $y'z'$ ifadesinin iki kez tümleyeni alınırsa (iki tane değil kendisidir) ve De Morgan uygulanırsa

$$y'z' = \big((y'z')'\big)' = (y + z)'$$

elde edilir. Bu bir NOR ifadesidir.

**Soru:** Hoca iki indirgenmiş hâlden ($y'z'$ ve $(y+z)'$) hangisinin tasarım ve maliyet açısından daha uygun olduğunu sordu. **Cevap (öğrenci):** İkincisi; birincide önce iki girişin tümleyeni alınıp sonra bir kapı kullanılıyor, ikincide tek bir kapı yetiyor. Hoca bunu onayladı ve açtı: $y'z'$ için iki NOT ve bir AND gerekir. NOT'ları bir NAND entegresinin girişleri birleştirilmiş kapılarıyla, AND'i ise başka bir entegreyle yaparsak iki ayrı çip kullanır, ikisini de ayrı ayrı besleriz (Vcc ve GND). $(y+z)'$ ise içinde NOR kapıları bulunan tek bir çipin tek bir kapısıyla gerçeklenir. Birincisi kesinlikle daha pahalıdır ve daha çok güç çeker.

## 3. Karnaugh Haritasına Giriş

İkinci yöntem Karnaugh haritası (Karnaugh map, Karnaugh diyagramı) yöntemidir. Tahtaya göre 1952'de Veitch'in önerdiği diyagram 1953'te Karnaugh tarafından geliştirilip algoritmik hâle getirilmiştir (ekrandan, 00:35:00). Çok fazla değişken için uygun değildir, ama görüşe dayalı yöntemden farklı olarak sistematik, gerçek anlamda bir indirgeme sunar.

<!-- BELİRSİZ: 00:31–00:34 arasında altyazı ardışık sayılardan oluşan bir Whisper halüsinasyonu; bu bölüm 00:35:00 karesinden kuruldu. -->

### 3.1 İki değişkenli harita

$f(x,y) = x + y$ için önce doğruluk tablosu kurulur (ekrandan, 00:35:00):

| $x$ | $y$ | $f$ |
| :-: | :-: | :-: |
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

Sonra bu değerler $2\times2$'lik bir matrise yerleştirilir: satırlar $x = 0, 1$, sütunlar $y = 0, 1$. Yalnız $x = 0, y = 0$ hücresi 0, diğer üç hücre 1'dir.

### 3.2 Üç değişkenli harita

$f(x,y,z) = x + y + z$ için doğruluk tablosunda yalnız $000$ satırı 0, diğer yedi satır 1'dir (ekrandan, 00:35:00 ve 00:40:00). Sekiz değer iki biçimde yerleştirilebilir:

- $2\times4$: satırlar $x = 0, 1$, sütunlar $yz = 00, 01, 11, 10$. $x = 0$ olan dört satır ilk satıra, $x = 1$ olan dört satır ikinci satıra gider. İlk satır $0, 1, 1, 1$, ikinci satır $1, 1, 1, 1$ olur.
- $4\times2$: satırlar $xy = 00, 01, 11, 10$, sütunlar $z = 0, 1$.

Yerleştirmede dikkat edilecek nokta, $yz = 11$ değerinin $10$'dan önce gelmesidir. Doğruluk tablosunda $011$ satırından sonra gelen $010$ satırının değeri haritada son sütuna yazılır.

## 4. Hamming Uzaklığı ve Etiket Sırası

Karnaugh haritasında art arda gelen satır ya da sütun etiketleri arasında yalnız **bir bit** değişmelidir. $00$'dan $01$'e geçerken bir bit değişir. $01$'den $10$'a geçseydik iki bit değişirdi; bunu istemediğimiz için $11$'i araya alırız: $00 \to 01 \to 11 \to 10$. $11$'den $10$'a geçerken de yalnız bir bit değişir.

Bu ölçüye **Hamming uzaklığı** (Hamming distance) denir. İki ikili sayının aynı basamaktaki bitleri karşılaştırılır; farklıysa sayaç bir artar, aynıysa artmaz (ekrandan, 00:40:00):

$$\text{hamm}(010,\ 111) = 2$$

Birinci ve üçüncü basamaklar farklı, ikinci basamak aynıdır.

İkinci örnek tahtada 8 bitlik iki sayıyla verildi: $10110101$ ve $11001110$. Aradaki Hamming uzaklığı sorusuna bir öğrenci "altı bit farklı olduğu için 6" diye cevap verdi; hoca farklı basamakları tek tek işaretleyerek sonucu doğruladı: $\text{hamm} = 6$. Python ile de doğrulandı ($10110101 \oplus 11001110 = 01111011$, altı tane 1).

> **Ek bilgi (derste anlatılmadı):** Komşu hücrelerin yalnız bir bitte farklı olduğu bu $00, 01, 11, 10$ sıralaması Gray kodu sıralamasıdır. Bu sayede haritada yan yana duran iki 1 hücresinin terimleri yalnız bir değişkende farklıdır ve $x + x' = 1$ kuralıyla o değişken düşer.

## 5. Dört Değişkenli Harita

Örnek: $f(x,y,z,w) = xy + wz$ (ekrandan, 00:45:00). Dört değişken olduğu için doğruluk tablosu 16 satırdır. Hoca tabloyu kolay doldurmak için satırları dörtlü gruplara ayırmayı önerdi: ilk iki sütun ($x, y$) dörtlü gruplar hâlinde $00, 01, 10, 11$ olur, son iki sütun ($z, w$) her grupta $00, 01, 10, 11$ diye tekrar eder.

Fonksiyonun değerleri: ilk üç dörtlüde $0, 0, 0, 1$ (yalnız $zw = 11$ satırı 1), son dörtlüde ($xy = 11$) hepsi 1.

16 değer $2\times8$'lik bir matrise de yerleştirilebilir, ama en kolayı $4\times4$'lük haritadır: satırlar $xy = 00, 01, 11, 10$, sütunlar $zw = 00, 01, 11, 10$. Doğruluk tablosu sırayla okunurken her satırın üçüncü değeri ($zw = 10$) son sütuna, dördüncü değeri ($zw = 11$) üçüncü sütuna gider. Satırlarda da aynı atlama vardır: tablodaki üçüncü dörtlü ($xy = 10$) haritanın son satırına, dördüncü dörtlü ($xy = 11$) üçüncü satırına yazılır. Sonuçta $zw = 11$ sütunu ve $xy = 11$ satırı tümüyle 1 olur.

## 6. Karnaugh Yönteminde Komşuluk Kavramı

Karnaugh yönteminde komşuluk, haritada yüzeysel olarak birbirine değen ve aynı değeri alan hücreleri anlatır. Tahtadaki genel tanım (ekrandan, 00:50:00):

> $n$ değişkenli bir fonksiyonda $2^k$ tane terim kısalıp $(n-k)$ çarpanlı bir tek terime dönüşürse, bu $2^k$ terim $k$'ıncı dereceden komşudur.

Harita bir düzlem değil, bir **soba borusu** (silindir) gibi düşünülmelidir: sağ kenar sol kenara, üst kenar alt kenara değer. Bu yüzden ilk sütundaki bir hücre son sütundaki hücreyle, ilk satırdaki bir hücre son satırdaki hücreyle komşudur.

### 6.1 Teorem 1: Birinci dereceden komşuluk

İki terimin birinci dereceden komşu olabilmesi için gerek ve yeter koşul, bunlara karşı düşen hücrelerin alan üzerinde komşu olmasıdır (ekrandan, 01:00:00). $2^k = 2$ olduğundan $k = 1$'dir; $n = 4$ ise $n - k = 3$ çarpanlı bir terim oluşur.

Gruptan terim yazma kuralı: grubun kapladığı alanda değeri değişmeyen değişkenler alınır. O değişken 0 ise tümleyenli, 1 ise düz yazılır; değişen değişken düşer.

Tahtadaki örnekte haritadaki 1'ler şu hücrelerdedir (ekrandan, 01:00:00 ve 01:05:00; satırlar $xy$, sütunlar $zw$):

| $xy \backslash zw$ | 00 | 01 | 11 | 10 |
| :-: | :-: | :-: | :-: | :-: |
| 00 | 1 | 1 | 0 | 1 |
| 01 | 0 | 1 | 1 | 0 |
| 11 | 0 | 0 | 1 | 0 |
| 10 | 0 | 1 | 0 | 1 |

Gruplar ve terimleri:

- $xy = 01$ satırında $zw = 01, 11$: satır ortak ($x'y$), sütunlarda yalnız $w = 1$ değişmiyor. Terim: $x'yw$ (3 çarpanlı; $4 - 1 = 3$).
- $zw = 11$ sütununda $xy = 01, 11$: $y = 1$, $z = 1$, $w = 1$ sabit. Terim: $yzw$.
- Üst iki köşe ($xy = 00$, $zw = 00$ ve $10$): soba borusu komşuluğu. Bir öğrenci bunu $x'y'w'$ olarak söyledi, hoca onayladı.
- $xy = 10$, $zw = 10$ hücresindeki 1 komşusu daha önce kullanılmış olsa da üstteki köşe 1'iyle (alt ve üst kenar komşuluğu) gruplanır: $y'zw'$. Tek başına alınsaydı $xy'zw'$ gibi dört değişkenli bir terim olacaktı.
- $zw = 01$ sütununda $xy = 00$ ve $10$ hücreleri (alt ve üst kenar komşuluğu): $y'z'w$.

$$f(x,y,z,w) = x'yw + yzw + x'y'w' + y'zw' + y'z'w$$

> **Hocanın vurgusu:** Olabildiğince bütün elemanların komşuluğunu bulup yazmak gerekir. Bir 1 yalnız kalmış gibi görünse bile, daha önce bir grupta kullanılmış bir komşusuyla tekrar gruplanabilir; tek başına bırakılırsa dört bileşenli bir minterm olarak toplama katılır.

**Soru:** Bu yaptığımız tablo minimum terimler için mi? **Cevap:** Evet. Şu anda haritalarda yalnız 1'ler üzerinde çalışıyoruz. Daha sonra 0'lar üzerinden maksimum terimlerle, yani toplamların çarpımı biçiminde de ifade edeceğiz. Bulunan ifade bir çarpımlar toplamıdır, ama terimleri minterm değildir: dört değişkenli bir fonksiyonda minterm bütün değişkenleri ($x, y, z, w$) içermek zorundadır. Burada mintermleri daha basit bir şekle indirgiyoruz. 1'leri tek tek yazsaydık mintermleri yazmış olurduk.

**Soru:** Bu, önceki konunun tablolaştırılmış, matrise dökülmüş hâli mi? **Cevap:** Evet, aynen öyle.

### 6.2 Teorem 2: İkinci dereceden komşuluk

Dört terimin ikinci dereceden komşu olabilmesi için gerek ve yeter koşul, bunlara karşı düşen hücrelerin alan üzerinde **bir sıra** şeklinde olması ya da **bir kare** oluşturmasıdır (ekrandan, 01:20:00). $2^k = 4$ olduğundan $k = 2$; dört değişkende $n - k = 4 - 2 = 2$ çarpanlı bir terim oluşur. Haritanın değişken sayısı fonksiyonun değişken sayısıyla aynı olmak zorundadır.

Örnekler ($ab$ satırlarda, $cd$ sütunlarda):

- Kare: $ab = 01, 11$ ve $cd = 01, 11$ hücreleri. Satırlarda $a$ değişiyor, $b = 1$ sabit; sütunlarda $c$ değişiyor, $d = 1$ sabit. Terim: $bd$ (ekrandan, 01:20:00).
- Sıra: $ab = 00$ satırının dört hücresi. Satır ortak, sütunlarda bütün bitler değişiyor. Terim: $a'b'$.
- Köşeler: $ab = 00, 10$ ve $cd = 00, 10$ hücreleri. Satırlarda $b = 0$, sütunlarda $d = 0$ sabit. Terim: $b'd'$.
- Üst ve alt kenar: $ab = 00, 10$ ve $cd = 01, 11$ hücreleri. Satırlarda $b = 0$, sütunlarda $d = 1$ sabit. Terim: $b'd$ (ekrandan, 01:25:00).

Hoca bir sınırlamaya da dikkat çekti: birinci dereceden komşulukta karşılıklı köşedeki iki hücre (çapraz) tek başına komşu sayılmaz. Dört köşe ancak ikinci dereceden komşuluk olarak, dördü birlikte alınabilir.

### 6.3 Teorem 3: Üçüncü dereceden komşuluk

Sekiz terimin üçüncü dereceden komşu olabilmesi için gerek ve yeter koşul, bunlara karşı düşen hücrelerin alan üzerinde **komşu iki sıra** oluşturmasıdır (ekrandan, 01:30:00). $2^k = 8$ terim şarttır; bu yüzden iki değişkenli fonksiyonlarda (toplam dört hücre) bu durum aranmaz. Dört değişkende $4 - 3 = 1$ değişkenli bir terim kalır.

Örnek (ekrandan, 01:30:00): $cd = 01$ ve $11$ sütunlarının sekiz hücresi 1 olsun. Satırlarda $a$ da $b$ de değişir; sütunlarda $c$ değişir, yalnız $d = 1$ sabit kalır. Terim: $d$.

Haritaya ayrıca $ab = 00$ ve $ab = 10$ satırlarının köşe hücrelerine ($cd = 00$ ve $10$) 1 eklensin. Bu köşeler yalnız kendi aralarında ikinci dereceden komşuluk olarak alınırsa

$$f = d + b'd'$$

çıkar. Ama daha önce kullanılmış 1'leri de hesaba katıp üst ve alt satırların tamamını (sekiz hücre, soba borusu komşuluğu) alırsak, sütunlarda her şey değişir, satırlarda $b = 0$ sabit kalır:

$$f = d + b'$$

İkinci ifade daha iyi indirgenmiştir, çünkü $d'$ çarpanı kalkmıştır. Python ile $d + b'd' = d + b'$ olduğu doğrulandı.

> **Hocanın vurgusu:** Karnaugh haritalarında bir 1 daha önce kullanılmış olsa bile, diğer 1'lerle daha büyük bir komşuluk oluşturuyorsa hesaba katılmalıdır. Böylece daha indirgenmiş bir fonksiyon elde edilir.

### 6.4 Teorem 4: Dördüncü dereceden komşuluk

On altı terimin dördüncü dereceden komşu olabilmesi için gerek ve yeter koşul, bunlara karşı düşen hücrelerin bütün alanı kaplamasıdır; üç değişkenli fonksiyonlarda bu durum mevcut değildir (ekrandan, 01:55:00). $k = 4$ için $2^4 = 16$, $n - k = 4 - 4 = 0$: hiç değişken kalmaz. Bütün hücreler 1 olduğundan, ne girilirse girilsin fonksiyon sürekli 1 üretir: $f(a,b,c,d) = 1$.

Değişken sayısı beşe çıkarsa harita 16 değil 32 hücreli olmalıdır; o zaman $8\times4$ ya da $4\times8$'lik bir matris kurulur.

## 7. Birden Toplamlar Çarpımına: 0'larla İndirgeme

### 7.1 Haritanın ifadeden doldurulması

Örnek (ekrandan, 01:35:00):

$$f(a,b,c,d) = a'b'c' + b'cd' + a'bcd' + ab'c'$$

Harita doğruluk tablosu kurularak doldurulabilir, ama ifadenin üzerinden okuyarak da doldurulabilir. Örneğin $a'b'c'$ teriminde $d$ yoktur; bu terim $a'b'c'(d + d') = a'b'c'd + a'b'c'd'$ demektir. Yani $ab = 00$, $c = 0$ olan iki hücreye ($d$ ne olursa olsun) 1 konur. Diğer terimler de aynı mantıkla yerleştirilir:

- $a'b'c'$: $ab = 00$, $cd = 00$ ve $01$.
- $b'cd'$: $cd = 10$ sütununda $b = 0$ olan satırlar, yani $ab = 00$ ve $10$.
- $a'bcd'$: $ab = 01$, $cd = 10$ (tek hücre).
- $ab'c'$: $ab = 10$, $cd = 00$ ve $01$.

Toplam yedi tane 1 vardır (hücre numaraları $0, 1, 2, 6, 8, 9, 10$); diğer dokuz hücre 0'dır.

> **Hocanın vurgusu:** İfadeden doğrudan yerleştirirken dikkatli olun; doğruluk tablosu yapmadan yerleştirirken yanılırsanız Karnaugh haritanız baştan yanlış kurulur.

### 7.2 1'lerden çarpımlar toplamı

En büyük komşuluklar seçilir (ekrandan, 01:45:00):

- Yeşil grup: $cd = 00, 01$ sütunlarında $ab = 00$ ve $10$ satırları (üst ve alt kenar komşuluğu). Bir öğrencinin cevabı: $b'c'$.
- Mavi grup: dört köşe. Bir öğrencinin cevabı: $b'd'$.
- Kırmızı grup: $ab = 01$, $cd = 10$ hücresindeki 1 tek alınmaz, üstündeki 1 ile birlikte alınır. Bir öğrencinin cevabı: $a'cd'$.

$$f(a,b,c,d) = b'c' + b'd' + a'cd'$$

Kırmızı hücre tek başına alınsaydı dört değişkenli bir terim çıkacaktı. Bu ifade, haritadaki 1'lerin gruplanmasıyla elde edilen çarpımlar toplamıdır.

### 7.3 0'lardan toplamlar çarpımı

Aynı haritada boş görünen yerler aslında 0'dır. Bu kez 0'lar aynı komşuluk kurallarıyla, olabildiğince büyük gruplar hâlinde toplanır, ama terimler ters mantıkla yazılır (ekrandan, 01:45:00 ve 01:50:00):

- Terimler çarpım değil **toplam** biçiminde yazılır.
- Grubun içinde 1 görülen sabit değişken **tümleyenli**, 0 görülen sabit değişken **düz** yazılır.

Gruplar:

- Mavi grup: $cd = 11$ sütununun tamamı. Bu hücreler 1 olsaydı $cd$ derdik; 0 olduğu için $c' + d'$.
- Yeşil grup: $ab = 01, 11$ ve $cd = 00, 01$ karesi. Bir öğrencinin cevabı: $b' + c$.
- Kırmızı grup: $ab = 11$ satırının tamamı. Bir öğrencinin cevabı: $a' + b'$.

$$f(a,b,c,d) = (c' + d')(b' + c)(a' + b')$$

**Soru:** Bir öğrenci mavi grup için "$c'd'$" dedi. **Cevap:** Değişkenler doğru, ama artık çarpım değil toplam yazılacak: $c' + d'$. Toplamların çarpımı biçimine geçiyoruz, ters bir mantık kullanıyoruz.

İki fonksiyon birbirine denktir: biri AND'lerle ve OR ile (çarpımlar toplamı), öbürü OR'larla ve AND ile (toplamlar çarpımı) kurulur. Tasarımlar farklıdır ama ürettikleri doğruluk tablosu aynıdır. Python ile iki ifadenin ve ilk ifadenin 16 girişte aynı sonucu verdiği doğrulandı. Hoca genellikle 1'lerle başladıklarını, aksi belirtilmedikçe 0'lardan da yararlanılabileceğini söyledi.

## 8. Minterm Listesiyle Verilen Fonksiyon

Örnek (ekrandan, 01:50:00):

$$f(a,b,c,d) = \sum(0, 3, 4, 5, 6, 7, 13, 14)$$

Haritayı kolay doldurmak için önce hücre numaraları yazılır ($ab$ satırlarda yüksek anlamlı bitler, $cd$ sütunlarda):

| $ab \backslash cd$ | 00 | 01 | 11 | 10 |
| :-: | :-: | :-: | :-: | :-: |
| 00 | 0 | 1 | 3 | 2 |
| 01 | 4 | 5 | 7 | 6 |
| 11 | 12 | 13 | 15 | 14 |
| 10 | 8 | 9 | 11 | 10 |

Sonra listedeki numaraların hücrelerine 1 konur: $ab = 00$ satırında $0$ ve $3$; $ab = 01$ satırının tamamı ($4, 5, 7, 6$); $ab = 11$ satırında $13$ ve $14$.

En büyük komşuluklar dört tane ikili gruptur:

- $0$ ve $4$ ($cd = 00$ sütunu, $ab = 00, 01$): $a'c'd'$
- $5$ ve $13$ ($cd = 01$ sütunu, $ab = 01, 11$): $bc'd$
- $3$ ve $7$ ($cd = 11$ sütunu, $ab = 00, 01$): $a'cd$
- $6$ ve $14$ ($cd = 10$ sütunu, $ab = 01, 11$): $bcd'$

$$f = a'c'd' + bc'd + a'cd + bcd'$$

$ab = 01$ satırı bir dörtlü (kırmızı) olarak da görülebilir, ama bütün 1'ler zaten kapsandığı için onu da yazarsak fonksiyona $a'b$ terimi eklenir; bu fonksiyonu büyütür, indirgeme yapmaz.

> **Hocanın vurgusu:** Her eleman için yapılabilecek en büyük komşuluğu bulduysanız, ekstradan bir büyük komşuluk görseniz bile onu yazmamanız gerekir. Büyük komşuluk, boşta kalmış bir elemanı en büyük gruba katmak için kullanılır.

## 9. Eksik Tanımlı Boole İşlevleri (Keyfi Durumlar)

Şimdiye kadar fonksiyonların eksiksiz tanımlı olduğu kabul edildi: her girişte fonksiyon ya 1 ya 0 alıyordu. Bazen bazı girişlerde çıkışın ne olduğu önemsizdir; 1 de olsa 0 da olsa fark etmez. Yalnız belirli girişlerde çıkışın gerçekten 1 ya da 0 olması gerekir. Bu durumlara **keyfi** ya da **don't care** (önemsiz) durumlar denir ve $\phi$ ile gösterilir (ekrandan, 02:05:00). Tahtadaki üç değişkenli küçük tabloda $011$ satırının çıkışı $\phi$ olarak işaretlenmişti.

Örnek (ekrandan, 02:05:00):

$$f(a,b,c,d) = \sum(3, 7, 11, 12, 15) + \sum_\phi(0, 10, 13, 14)$$

<!-- BELİRSİZ: Altyazıda minterm listesi "1, 2, 3, 7, 11, 12, 15" diye geçiyor; tahtada Σ(3,7,11,12,15) yazılı, not tahtaya göre yazıldı. -->

Harita doldurulur: 1'ler $3, 7, 11, 12, 15$; $\phi$'ler $0, 10, 13, 14$; geri kalan hücreler kesinlikle 0'dır.

**Soru:** Bir öğrenci 3'ün bir sağdaki kutucuğa yazılması gerekip gerekmediğini sordu. **Cevap:** Hayır, $ab$ yüksek anlamlı bitlerdir ve $00$'dır; 3, $c$ ve $d$'nin 1 olduğu yerdir, yani $cd = 11$ sütunudur. Hoca karışıklık olmasın diye hücre numaralarını ($0$'dan $15$'e) haritaya yazdı.

$\phi$ hücreleri istenirse 0, istenirse 1 alınır. En mantıklı seçim:

- $ab = 11$ satırındaki $13$ ve $14$ 1 alınırsa satır tümüyle 1 olur ve $12$ ile $15$ dörtlü bir komşuluğa girer: $ab$.
- $cd = 11$ sütunu zaten tümüyle 1'dir ($3, 7, 15, 11$): $cd$.
- Köşedeki $0$ ve $10$ 0 alınır.

$$f(a,b,c,d) = cd + ab$$

**Soru:** Sağ en alttaki $\phi$ (10) 1 yapılırsa oradan bir grup daha oluşmaz mı, dörtlü bir kutu gibi oluyor? **Cevap:** Hoca öğrencinin dediğini uyguladı: $10$ 1 alınınca $11, 10, 15, 14$ dörtlüsü bir grup olur ve öğrencinin bulduğu terim $ac$'dir. Ama sonuç $f = cd + ab + ac$ olur; bir terim artmıştır. $10$'u 0 almanın nedeni ekstradan bir komşuluk oluşturmamaktır; $13$ ve $14$'ü 1 almanın nedeni de 1'leri olabildiğince yüksek komşuluğa taşımaktır.

> **Hocanın vurgusu:** Burada ince bir mantık kurulacak: maksimum komşuluk, minimum terim. Sınavlarda bazen "şu durum kesinlikle oluşmamaktadır" denir. Belirli bir giriş kombinasyonu hiç oluşmuyorsa, o giriş de $\phi$ olarak alınıp 1 ya da 0 değerlendirilebilir; oluşmayan girdilerin durumu da keyfi olarak seçilebilir.

**Soru:** Önce 16'lı, sonra 8'li, sonra 4'lü grupları arıyoruz. Bizim için terim sayısı mı daha önemli, yoksa daha az grup oluşturmak mı? **Cevap:** Amaç, fonksiyonu daha az sayıda bileşenle ifade etmektir. Kesin olan 1'ler kapatılmalıdır. Bu örnekte bu 1'lerle daha büyük bir komşuluk yapılamıyor; yanındaki sütun tümüyle $\phi$ olsaydı sekizli bir grup kurulabilirdi. Bütün 1'ler kapandıysa fazladan $\phi$ almanın bir anlamı yoktur, çünkü fazladan terim getirir. 1'li mantıkla düşünülüyorsa 1'ler tamamlanınca durulur; 0'lı mantıkla düşünülüyorsa bu kez 0'lar en büyük komşuluklarla kapsanmaya çalışılır.

## 10. Türetilmiş Kapılarla Temel Lojik Kapıların Yapılması

Son bölümde NAND ve NOR (türetilmiş kapılar) kullanılarak temel kapıların nasıl kurulacağı gösterildi (ekrandan, 02:10:00 ve 02:15:00). Manipülasyonun tamamı De Morgan kuralıyla yapılır.

### 10.1 Tümleme (NOT)

NAND kapısının çıkışı $f = (ab)'$'dir. İki girişi birleştirip ikisine de $a$ verirsek:

$$f = (a \cdot a)' = a'$$

NOR kapısında da aynısı geçerlidir: $f = (a + b)'$ ve iki girişe de $a$ verilirse $f = (a + a)' = a'$.

**Soru:** Bir öğrenci tümlemede $ab$ yerine neden $a$ yazıldığını sordu. **Cevap:** Uçları birleştirmek, iki girişe aynı değeri vermek demektir. İçeriye yalnız $a$ girmiş olur; $a$ 1 ise iki giriş de 1, 0 ise ikisi de 0'dır. $a \cdot a = a$ ve $a + a = a$ olduğundan, girişe ne verilirse çıkışta onun tümleyeni oluşur.

### 10.2 VE (AND)

Birinci yol (NAND ile): $f = ab = \big((ab)'\big)'$. İçteki $(ab)'$ bir NAND'dir. Dıştaki tümleme için girişleri birleştirilmiş ikinci bir NAND kullanılır. $a$ ve $b$ birinci NAND'e girer, çıkışı ikinci NAND'in birleştirilmiş girişine verilir; sonuç $f = ab$ olur.

İkinci yol (NOR ile): De Morgan ile $\big((ab)'\big)' = (a' + b')'$. Bu ifade iki terimi toplayıp tümleyenini alıyor, yani bir NOR'dur. $a'$ ve $b'$ de girişleri birleştirilmiş NOR'larla elde edilir. $a$ birinci NOR'dan $a'$, $b$ ikinci NOR'dan $b'$ olarak çıkar; bunlar üçüncü NOR'a verilince $f = (a' + b')' = ab$ olur.

### 10.3 VEYA (OR)

Birinci yol (NOR ile): $f = a + b = \big((a + b)'\big)'$. $a$ ve $b$ bir NOR'a girer, $(a + b)'$ çıkar; girişleri birleştirilmiş ikinci NOR ile tümlenince $f = a + b$ olur.

İkinci yol (NAND ile): De Morgan ile $\big((a+b)'\big)' = (a'b')'$. Bu, $x = a'$ ve $y = b'$ için $(xy)'$ biçiminde bir NAND'dir. $a'$ ve $b'$ girişleri birleştirilmiş NAND'lerle elde edilir, sonra bir NAND'e verilir: $f = (a'b')' = a + b$.

Böylece üç yapı (tümleme, VE, VEYA) yalnız NAND ve yalnız NOR kapılarıyla kurulmuş oldu.

> **Ek bilgi (derste anlatılmadı):** NAND ya da NOR tek başına tümleme, VE ve VEYA kapılarının hepsini kurabildiği için bu iki kapıya "evrensel kapı" denir. Bu yüzden bir devrenin tamamı tek tür kapı içeren entegrelerle gerçeklenebilir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): $f(a,b,c,d) = a'bc' + ad + bc'd'$ ifadesini görüşe dayalı yöntemle indirgeyin.

> **Çözüm (derste verildi):** $f = bc'(a' + d') + ad = bc'(ad)' + ad = (ad + bc')(ad + (ad)') = ad + bc'$.

**Soru 2** (derste sözlü, 00:22:15): $f(x,y,z) = \sum(0,4)$ hangi kanonik biçimdedir, açılımı ve indirgenmiş hâli nedir?

> **Çözüm (derste verildi):** Minimum terimler kanonik biçimi. $f = x'y'z' + xy'z' = y'z' = (y + z)'$. Tek NOR kapısıyla gerçeklenen ikinci biçim daha ucuzdur.

**Soru 3** (ekrandan, 00:40:00): $10110101$ ile $11001110$ arasındaki Hamming uzaklığı nedir?

> **Çözüm (derste verildi):** Altı basamak farklıdır, Hamming uzaklığı 6'dır.

**Soru 4** (ekrandan, 01:35:00): $f(a,b,c,d) = a'b'c' + b'cd' + a'bcd' + ab'c'$ fonksiyonunu Karnaugh haritasıyla hem çarpımlar toplamı hem toplamlar çarpımı biçiminde indirgeyin.

> **Çözüm (derste verildi):** 1'lerden $f = b'c' + b'd' + a'cd'$; 0'lardan $f = (c' + d')(b' + c)(a' + b')$.

**Soru 5** (ekrandan, 01:50:00): $f(a,b,c,d) = \sum(0,3,4,5,6,7,13,14)$ fonksiyonunu indirgeyin.

> **Çözüm (derste verildi):** $f = a'c'd' + bc'd + a'cd + bcd'$.

**Soru 6** (ekrandan, 02:05:00): $f(a,b,c,d) = \sum(3,7,11,12,15) + \sum_\phi(0,10,13,14)$ fonksiyonunu indirgeyin.

> **Çözüm (derste verildi):** $13$ ve $14$ 1, $0$ ve $10$ 0 alınır: $f = cd + ab$.

**Soru 7** (ekrandan, 01:55:00; ödev olarak verildi): Soru 4'teki $f(a,b,c,d) = a'b'c' + b'cd' + a'bcd' + ab'c'$ fonksiyonunu Quine-McCluskey (tablo) yöntemiyle indirgeyin; sonuç Karnaugh haritasıyla bulunanla aynı çıkmalıdır.

> **Çözüm (derste verilmedi):** Mintermler $\sum(0,1,2,6,8,9,10)$: $0000, 0001, 0010, 0110, 1000, 1001, 1010$.
>
> 1. Birleştirme (bir bitte farklı çiftler): $000-$ (0,1), $00-0$ (0,2), $-000$ (0,8), $-001$ (1,9), $0-10$ (2,6), $-010$ (2,10), $100-$ (8,9), $10-0$ (8,10).
> 2. Birleştirme: $-00-$ (0,1,8,9) ve $-0-0$ (0,2,8,10). $0-10$ (2,6) başka hiçbir terimle birleşmez.
> 3. Asal bileşenler: $-00- = b'c'$, $-0-0 = b'd'$, $0-10 = a'cd'$.
> 4. Asal bileşen tablosu: 1 ve 9 yalnız $b'c'$ ile, 10 yalnız $b'd'$ ile, 6 yalnız $a'cd'$ ile kapsanır; üçü de zorunludur ve birlikte bütün mintermleri kapsar.
>
> Sonuç: $f = b'c' + b'd' + a'cd'$. Adımlar python ile kontrol edildi.

## Dersin Toparlaması

Bu derste bir lojik fonksiyonun doğruluk tablosunu değiştirmeden daha az terimle yazılmasının yolları işlendi. Önce Boole cebri kurallarıyla görüşe dayalı indirgeme yapıldı ve bu yöntemin en sade sonucu garanti etmediği vurgulandı. Ardından Karnaugh haritası kuruldu: doğruluk tablosunun değerleri, etiketleri Hamming uzaklığı 1 olacak biçimde ($00, 01, 11, 10$) sıralanmış bir matrise yerleştirildi. $2^k$ hücrelik komşulukların $(n-k)$ değişkenli tek bir terime indiği, haritanın kenarlarının bir soba borusu gibi birbirine değdiği ve grupların her zaman en büyük seçilip fazladan grup eklenmemesi gerektiği dört teoremle ve örneklerle gösterildi.

Aynı harita 1'lerden çarpımlar toplamı, 0'lardan toplamlar çarpımı olarak okundu; keyfi ($\phi$) durumların "maksimum komşuluk, minimum terim" ilkesine göre 0 ya da 1 alınması örneklendi. Son olarak tümleme, VE ve VEYA kapıları De Morgan kuralı kullanılarak yalnız NAND ve yalnız NOR kapılarıyla kuruldu. Derste sayılan üçüncü yöntem olan Quine-McCluskey (tablo) yöntemi, bir sonraki derse kadar çalışılmak üzere öğrencilere bırakıldı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
