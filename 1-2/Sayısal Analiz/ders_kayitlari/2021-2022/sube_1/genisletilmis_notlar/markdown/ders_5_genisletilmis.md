# Ders 5 Genişletilmiş Notu: Proje Gösterimleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bu Kayıttan Ne Öğrenilir?
- 2. Kök Bulma
- 3. Matrisin Tersi ve Sıfır Pivot
- 4. Gauss Eliminasyonu
- 5. Gauss-Seidel
- 6. Sayısal Türev
- 7. Sayısal İntegral
- 8. Gregory-Newton Enterpolasyonu
- 9. Hocanın Kod Beklentileri ve Görülen Programlama Hataları

## 1. Bu Kayıttan Ne Öğrenilir?

Bu derste yeni konu işlenmedi. Kayıt, dönem projesi gösterimlerinden oluşuyor ve bir önceki gösterim oturumunun devamı. Her öğrenci ekranını paylaşıp önce kodunu, sonra çalışan programını gösterdi. Hoca da yöntemlerden birini seçip kendi girdisini verdi ve sonucu önceden bildiği değerle karşılaştırdı.

Projede on yöntem vardı. Bir öğrencinin proje klasöründe ve bir başka öğrencinin menüsünde bunlar şöyle sıralanıyor (ekrandan, 00:20:00 ve 02:05:00):

- 1. İkiye bölme (bisection)
- 2. Regula falsi
- 3. Newton-Raphson
- 4. $n\times n$ matrisin tersi
- 5. Gauss eliminasyonu
- 6. Gauss-Seidel
- 7. Sayısal türev
- 8. Simpson
- 9. Trapez
- 10. Gregory-Newton enterpolasyonu

Bu notta yalnız hocanın gösterimlerde verdiği sınama örnekleri, sorduğu sorular ve yaptığı açıklamalar yer alıyor. Kayıtta aynı yöntemlere defalarca dönüldüğü için örnekler yönteme göre gruplandı. Sonuçlar Python ile yeniden hesaplandı. Bu örnekler kendi kodunuzu sınamak için de kullanılabilir.

## 2. Kök Bulma

### 2.1 Üçüncü Dereceden Polinom: $x^3+x^2-9x-9$

Hocanın kök bulma için en sık verdiği fonksiyon şu oldu (00:08:53, 00:30:34, 01:13:42):

$$f(x)=x^3+x^2-9x-9$$

Bu polinom çarpanlarına kolayca ayrılır: $x^2(x+1)-9(x+1)=(x+1)(x^2-9)=(x+1)(x-3)(x+3)$ (ara adım eklendi). Kökleri $-3$, $-1$ ve $3$'tür. Derste üç yöntemle denendi:

- **Newton-Raphson:** Başlangıç değeri $x_0=-5$, hata payını öğrenci seçti (00:09:17). Python ile yinelendiğinde iterasyonlar $-3$'e yakınsar.
- **İkiye bölme:** Aralık $[-4,-2]$ (00:31:04). $f(-4)=-21$, $f(-2)=5$; işaret değişiyor, aralıkta tek kök $-3$ var. Program $-3$ buldu (00:31:29).
- **Aralık isteyen bir Newton programı:** Aralık $[-5,0]$, hata değeri $0.01$; sonuç $-3$ (01:14:05-01:14:27).

Hoca kök bulmaya geçerken önceki oturumda yaşanan bir sorunu hatırlattı: Verilen başlangıç ve bitiş noktaları arasında iki kök varsa bazı programlar sorun yaşıyordu (00:08:04). $[-5,0]$ aralığı bunun örneğidir: içinde hem $-3$ hem $-1$ vardır. Üstelik $f(-5)=-64$ ve $f(0)=-9$ aynı işaretlidir. Yalnız $f(a)\cdot f(b)<0$ şartına bakan bir kapalı yöntem bu aralıkta "kök yok" der.

Hata payı konusunda da kısa bir konuşma geçti. Öğrenci hata payı olarak $0.1$ vermeyi önerince hoca bunun büyük olduğunu söyledi; $0.001$ kullanıldı (00:31:18-00:31:23).

### 2.2 İkinci Dereceden Polinom: $x^2-4x-5$

İkinci sık kullanılan fonksiyon $x^2-4x-5=(x-5)(x+1)$ oldu; kökleri $5$ ve $-1$'dir.

- Aralık isteyen bir Newton programında aralık $[4,7]$, durma ölçütü $0.001$: kök $5$ (00:56:40-00:57:10). Öğrenci aralığın içinde kök olup olmadığını kontrol ettiğini ve başlangıç noktası olarak aralığın ortasını seçtiğini anlattı (00:55:49).
- Regula falsi, aralık $[2,6]$: kök $5$ (01:24:00-01:24:39). Hoca "köklerden biri 5" diye onayladı.
- Fonksiyonu koda gömülü bir programda aralık $[-5,-2]$ verildi. Program "bu aralıkta kök yok" dedi; hoca bunun doğru olduğunu söyledi (01:03:23-01:03:40). Gerçekten $f(-5)=40$ ve $f(-2)=7$ ikisi de pozitiftir ve $-1$ bu aralığın dışındadır.

### 2.3 Durma Ölçütü

Hoca iki gösterimde iterasyon sayısı soran programlardan hoşlanmadığını söyledi. Bir programın "maksimum iterasyon" istemesi üzerine "en sevmediğim şey" dedi ve bulunan iki kök arasındaki farka bakılmasını istedi (00:57:03-00:57:10). Gauss-Seidel gösteriminde de aynı şeyi tekrarladı (01:49:39).

> **Hocanın vurgusu:** İterasyonu durdurmak için en doğrusu ardışık iki kök arasındaki farka bakmaktır: $|x_{k+1}-x_k|<\varepsilon$.

Bir Newton programında hoca formülün hesaplandığı yeri sordu ve programın durmak için ardışık iki kök arasındaki farkı mı kontrol ettiğini teyit etti (01:12:31).

## 3. Matrisin Tersi ve Sıfır Pivot

### 3.1 Üçe Üçlük Sınama Matrisi

Hoca ters alma için şu matrisi verdi (00:02:59, 01:09:12, 01:10:46, 02:05:07):

$$A=\begin{bmatrix}1&2&3\\4&5&6\\7&2&9\end{bmatrix},\qquad \det A=-36$$

Python ile bulunan ters:

$$A^{-1}\approx\begin{bmatrix}-0.9167&0.3333&0.0833\\-0.1667&0.3333&-0.1667\\0.75&-0.3333&0.0833\end{bmatrix}$$

Hoca sonucu kontrol ederken birkaç elemana baktı: $-0.92$, $0.083$, $0.75$ ve $0.17$ (mutlak değerce $0.1667$) (00:02:59, 01:10:58-01:11:04, 01:32:57).

Bir öğrenci, sıfır içeren matrislerde sıfıra bölme oluştuğu için elemanter satır işlemleri yerine kofaktör yöntemini kullandığını söyledi (00:02:12-00:02:18). Hoca da sonucu görelim dedi. Bir başka öğrenci de kofaktörle hesapladığını belirtti (00:32:58).

### 3.2 Dörde Dörtlük Matris ve Sıfır Pivot

Hoca dörde dörtlük ters için şu matrisi verdi (00:34:12-00:34:28, 01:08:32-01:08:44, 02:05:49):

$$B=\begin{bmatrix}1&3&5&9\\1&3&1&7\\4&3&9&7\\5&2&0&9\end{bmatrix}$$

Kofaktör kullanan bir programda sonuç doğru çıktı; hoca ilk elemanlara ve en alt satıra bakıp onayladı (00:34:36-00:34:44). Python ile bulunan tersin ilk satırı yaklaşık $[-0.277,\;0.043,\;0.149,\;0.128]$'dir.

Satır değiştirme (swap) kullanan başka bir programda ise aynı matris programı çökertti (01:08:50). Hoca nedenini şöyle açıkladı: Aynı kolonda aynı değerler vardı; işlem yapılırken orada sıfıra bölme çıkıyor (01:09:31). Gerçekten ilk iki satır $1, 3$ ile başlar. İkinci satırdan birinci çıkarılınca (ara adım eklendi)

$$R_2-R_1=[0,\;0,\;-4,\;-2]$$

kalır ve ikinci köşegen eleman (pivot) sıfır olur. Hoca aynı programa $A$ matrisini verince program doğru çalıştı.

Bir öğrenci, "determinant sıfırsa olabilir" diyerek bu sorunu determinanta bağladı (01:26:30). Son gösterimde de determinant hesaplatan bir program, $B$ için hata verdi; öğrenci determinantın sıfır çıkması gerektiğini düşündü (02:05:49-02:06:12).

> **Ders sonrası not:** $B$ tekil değildir: $\det B=-376$ (Python ile hesaplandı). Sorun determinant değil, sıfır pivotta satır değiştirilmemesidir. Sıfır pivot görüldüğünde altındaki satırlardan sıfırdan farklı elemanı olan biriyle yer değiştirilir. Bütün aday satırlar sıfırsa matris tekildir.

Bir başka gösterimde hoca, satır değiştirme fonksiyonunun neden gerektiğini sordu. Öğrenci "ters alırken bazen denk gelmiyor" diye cevap verdi (01:07:58-01:08:04). Bir Gauss-Seidel programında da sütundaki en büyük elemanı bulup o satırı yukarı taşıyan bir fonksiyon vardı (01:48:59-01:49:05).

## 4. Gauss Eliminasyonu

### 4.1 Üç Bilinmeyenli Sistem

Hocanın ilk Gauss eliminasyonu sınaması şu sistemdi (00:11:38-00:12:05):

$$\begin{aligned}5x-2y+3z&=-1\\-3x+9y+z&=2\\2x-y-7z&=3\end{aligned}$$

Hoca beklenen sonucu "0.18, 0.33, eksi 0.42" diye okudu ve programın sonucunu doğru buldu (00:12:35). Python ile çözüm: $x\approx0.1861$, $y\approx0.3312$, $z\approx-0.4227$.

Bu gösterimde hoca bir an başlangıç değerlerini kendisi vermek istedi. Öğrenci eliminasyonda böyle bir şey olmadığını, başlangıç değerini Seidel'de aldığını söyledi. Hoca da Jacobi ile karıştırdığını belirtti (00:12:20-00:12:30). Gauss eliminasyonu doğrudan (direkt) bir yöntemdir ve başlangıç değeri istemez; başlangıç değeri Jacobi ve Gauss-Seidel gibi iteratif yöntemlerde gerekir.

Hoca bu öğrenciye elemanter işlemlerin kodda nerede yapıldığını da sordu: satırın köşegen elemana bölündüğü ve sonra çıkarma yapıldığı yer (00:11:02-00:11:12).

### 4.2 İki Bilinmeyenli Sistem

Daha kısa sınamalarda hoca şu sistemi verdi (00:52:01-00:52:25, 01:34:58-01:35:36):

$$\begin{aligned}2x+5y&=16\\3x+y&=11\end{aligned}$$

İkinci denklemden $y=11-3x$; birinciye konunca $2x+55-15x=16$, $x=3$, $y=2$ (ara adım eklendi). İki programda da sonuç $3$ ve $2$ çıktı.

### 4.3 Satır mı Sütun mu?

Bir gösterimde hoca şu sistemi verdi (01:42:33-01:46:06):

$$\begin{aligned}x+y+z&=25\\5x+3y+2z&=0\\y-z&=6\end{aligned}$$

Program katsayıları sütun sütun istiyordu ("A matrisinin 1. sütun 2. satırdaki elemanı..."). Hoca değerleri satır satır okuyunca program, aslında sistemin katsayı matrisinin devriğini çözdü. Ekranda şu çıktı göründü (ekrandan, 01:45:00):

```text
[A:B] matrisi
1  5  0 | 25
1  3  1 |  0
1  2 -1 |  6

COZUM: x1 = -19, x2 = 8.8, x3 = -7.4
```

Hoca sonucun kendisindeki değerle uyuşmadığını söyledi. Öğrenci sonucu kontrol etmek için $x=-19$, $y=8.8$, $z=-7.4$ değerlerini yerine koydu ve $5\cdot8.8=44$, $44-19=25$ diye hesapladı (01:44:47-01:45:08). Hoca da bunun ekrandaki (devrik) ilk satırı sağladığını, ama kendi verdiği $x+y+z=25$ denklemini sağlamadığını belirtti: $-19+8.8-7.4=-17.6\neq25$ (ara adım eklendi). Bunun üzerine öğrenci değerleri satır satır aldı ve program doğru sonucu verdi (01:45:47-01:46:06).

Aynı sistem başka bir programda da çözüldü; hoca sonucu "eksi yirmi altı, ... yirmi iki buçuk" gibi okudu (01:56:12). Python ile doğru çözüm:

$$x=-26.2,\qquad y=28.6,\qquad z=22.6$$

Kontrol: $-26.2+28.6+22.6=25$, $5(-26.2)+3(28.6)+2(22.6)=-131+85.8+45.2=0$, $28.6-22.6=6$.

<!-- BELİRSİZ: 01:56:12'de altyazı "eksi yirmi altı yirmi dokuz yirmi iki buçuk" diyor; Python ile y = 28.6, z = 22.6 bulundu. Hocanın okuduğu değerler altyazıda net değil. -->

Bu programın kodunda hoca, 59. satırda matrisin hep sıfırıncı kolonunun kullanılmasının nedenini sordu (01:54:43-01:55:02). Kodda (ekrandan, 01:55:00) sıfır pivot görülünce `swap_rows` ile bir alttaki satırla yer değiştiriliyor, sonra pivot satırı köşegen elemana bölünüyor ve alt satırlardan çıkarılıyor; en sonda geri yerine koyma yapılıyor. Eliminasyon başlamadan önce de `determinant(matrix, size)` ile tekillik kontrol ediliyor.

## 5. Gauss-Seidel

### 5.1 Köşegeni Zayıf Sistem

Bir öğrencinin Gauss-Seidel programına hoca şu sistemi verdi (00:25:13-00:25:44):

$$\begin{aligned}x+y+z&=25\\5x+3y+2z&=0\\y-z&=6\end{aligned}$$

Program hata verdi. Hoca nedenin üçüncü denklemde $x$'in olmaması olup olmadığını sordu, öğrenci de evet dedi (00:25:56-00:26:00). Hoca bunun üzerine şunu söyledi:

> **Hocanın vurgusu:** Program böyle özel bir duruma göre yazılmaz (00:26:02).

> **Ders sonrası not:** Bu sistemde köşegen elemanlar ($1$, $3$, $-1$) sıfır değildir, ama sistem köşegen baskın değildir. Python ile sıfır başlangıçtan Gauss-Seidel denendiğinde değerler büyüyerek ıraksadı (büyük olasılıkla programın hatası da bu ıraksamadan ya da sıfır katsayının özel işlenmesinden geldi). Gauss eliminasyonuyla çözüm $(-26.2,\;28.6,\;22.6)$'dır.

### 5.2 İterasyon Sayısı Soran Program

Bir başka programa hoca $2x+5y=16$, $3x+y=11$ sistemini verdi (01:50:05-01:50:13). Program iterasyon sayısı istedi. Hoca bunun en sevmediği soru olduğunu, ardışık iki kök arasındaki farka bakmanın en doğrusu olduğunu söyledi ve "bine kadar mı dönecek?" diye sordu (01:49:39). Programın ayrıca başlangıç değeri istemesinin ne anlama geldiğini öğrenci açıklayamadı.

> **Ek bilgi (derste anlatılmadı):** Gauss-Seidel'in yakınsaması için yeterli bir koşul, her satırda köşegen elemanın mutlak değerinin o satırdaki diğer elemanların mutlak değerleri toplamından büyük olmasıdır (köşegen baskınlık). $2x+5y=16$, $3x+y=11$ sırasıyla bu koşulu sağlamaz ve Python denemesinde ıraksadı. Denklemlerin yeri değiştirilip $3x+y=11$, $2x+5y=16$ yazılınca sistem köşegen baskın olur ve iterasyon $(3,\,2)$'ye yakınsar. Bu yüzden programlar, sütunda en büyük elemanı köşegene getiren bir satır değiştirme adımı içerebilir.

## 6. Sayısal Türev

### 6.1 İkinci Dereceden Polinom, Merkezi Fark

İlk türev sınamasında hoca şu değerleri verdi (00:04:28-00:05:03): $x=1$, $h=0.25$, en yüksek üs $2$, katsayılar $3$, $-2$, $-1$. Yani

$$f(x)=3x^2-2x-1$$

Program merkezi farkla türevi $4.000000$ buldu (ekrandan, 00:05:00). Hesap (ara adım eklendi):

$$f'(1)\approx\frac{f(1.25)-f(0.75)}{2h}=\frac{1.1875-(-0.8125)}{0.5}=4$$

Gerçek türev $f'(x)=6x-2$, $f'(1)=4$'tür. Merkezi fark ikinci dereceden polinomlarda tam sonuç verir.

### 6.2 Dördüncü Dereceden Polinom

Hocanın ikinci türev örneği şu polinomdu (00:39:00-00:39:53, 01:57:59-01:59:05):

$$f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2,\qquad x=1,\quad h=0.25$$

Bir programda sonuç $-2.134375$ çıktı (ekrandan, 00:40:00); hoca "eksi 2.13" diye onayladı (00:40:11). Bu, merkezi fark sonucudur (ara adım eklendi):

$$f(1.25)\approx-0.43086,\quad f(1)=0.2,\quad f(0.75)\approx0.63633$$

$$\text{Merkezi: }\frac{f(1.25)-f(0.75)}{2h}=\frac{-0.43086-0.63633}{0.5}=-2.134375$$

Başka bir öğrenci ileri farkı seçti; hoca sonucu "eksi iki" diye onayladı (01:59:18). Python ile ileri fark:

$$\text{İleri: }\frac{f(1.25)-f(1)}{h}=\frac{-0.43086-0.2}{0.25}\approx-2.5234$$

Gerçek türev $f'(x)=-0.4x^3-0.45x^2-x-0.25$, yani $f'(1)=-2.1$'dir. Merkezi fark gerçek değere ileri farktan çok daha yakın çıktı.

> **Ek bilgi (derste anlatılmadı):** İleri ve geri farkların hatası $h$ ile, merkezi farkın hatası $h^2$ ile orantılıdır. Bu yüzden aynı $h$ için merkezi fark genellikle daha doğrudur. Geri fark burada yaklaşık $-1.745$ verir; ileri ve geri farkın ortalaması merkezi farka eşittir.

### 6.3 Üçüncü Dereceden Polinom

Son gösterimlerde hoca katsayıları $1$, $-1$, $-1$, $-1$ olan üçüncü dereceden polinomu verdi (01:39:26-01:39:46, 02:06:42-02:07:02):

$$f(x)=x^3-x^2-x-1,\qquad x=1$$

Gerçek türev $f'(x)=3x^2-2x-1$, $f'(1)=0$'dır. Son gösterimde sonuç sıfır çıktı ve hoca onayladı (02:07:02).

<!-- BELİRSİZ: 01:39:49-01:40:00 arasındaki gösterimde altyazı "Nokta. Bir. ... Bir. Doğru." diyor; bunun x noktası mı sonuç mu olduğu net değil. Ekranda görülmedi. -->

Bu gösterimlerden birinde polinom, terim sayısı ve her terim için (katsayı, üs) çifti olarak giriliyordu. Hoca "bazı üslerin katsayısı yok, onları nasıl ayarlayacağım, bu katsayının hangi üsse ait olduğunu nereden bileceksin?" diye sordu; öğrencinin her terim için önce katsayıyı sonra üssü istediğini görünce anladı (01:27:19-01:27:53).

## 7. Sayısal İntegral

### 7.1 $\int_1^3 (x^2+2x)\,dx$

İlk integral sınaması 3/8 Simpson ile yapıldı: sınırlar $1$ ve $3$, $n=6$, polinom $x^2+2x$ (00:07:16-00:07:48). Hoca "16 virgül bir şey çıkacak" dedi. Gerçek değer (ara adım eklendi):

$$\int_1^3(x^2+2x)\,dx=\left[\frac{x^3}{3}+x^2\right]_1^3=(9+9)-\left(\frac13+1\right)=\frac{50}{3}\approx16.667$$

$n=6$ ile 3/8 Simpson ve 1/3 Simpson ikinci dereceden polinomda tam sonucu verir. Trapez yaklaşık $16.704$ verir (Python ile hesaplandı).

Bir başka öğrencinin trapez programı aynı integral için $21.4$ verdi (00:43:42). Hoca integrali elle hesapladı ve sonucun yanlış olduğunu söyledi (00:43:56-00:44:46).

> **Ders sonrası not:** Altyazıya göre hoca elle hesapta büyük olasılıkla $x^2$ teriminin alt sınır katkısını $1/2$ aldı ve $103/6\approx17.17$ buldu (altyazı bu kısımda bozuk). Doğrusu yukarıdaki gibi $50/3\approx16.67$'dir. $21.4$ her iki durumda da yanlıştır.

Hoca bunun üzerine daha basit bir trapez sınaması istedi (00:44:46-00:45:23):

$$\int_1^2 x^2\,dx=\left[\frac{x^3}{3}\right]_1^2=\frac83-\frac13=\frac73\approx2.33$$

$n=6$ ile program "2.33" verdi (Python ile trapez sonucu $2.3380$). Hoca bu basit örnekte programın çalıştığını, ama diğerlerinde neden çalışmadığını sordu.

### 7.2 $\int_1^4 (2x^5-3x^2+3)\,dx$

Hocanın asıl integral sınaması beşinci dereceden bir polinomdu (00:27:50-00:29:08, 00:59:05-01:01:43, 01:47:12-01:47:39). Katsayılar sıfırıncı dereceden başlanarak $3$, $0$, $-3$, $0$, $0$, $2$ diye verildi:

$$f(x)=2x^5-3x^2+3,\qquad a=1,\; b=4,\; n=6,\; h=0.5$$

Düğüm değerleri (ara adım eklendi):

| $x$ | 1 | 1.5 | 2 | 2.5 | 3 | 3.5 | 4 |
|---:|---:|---:|---:|---:|---:|---:|---:|
| $f(x)$ | 2 | 11.4375 | 55 | 179.5625 | 462 | 1016.6875 | 2003 |

Trapez:

$$T=h\left[\frac{f_0+f_6}{2}+f_1+\dots+f_5\right]=0.5\,[1002.5+1724.6875]\approx1363.59$$

Hoca trapez için $1363$, Simpson için $1311$ bekledi. Bir öğrencinin programında sonuçlar ters çıktı (trapez seçilince $1311$, Simpson seçilince $1363$); hoca "belki ben ters yazdım, önemli değil" dedi (00:28:17-00:29:37). Python ile 1/3 Simpson $\approx1311.63$, 3/8 Simpson $\approx1312.41$ verir. Gerçek değer:

$$\int_1^4(2x^5-3x^2+3)\,dx=\left[\frac{x^6}{3}-x^3+3x\right]_1^4=\frac{4095}{3}-63+9=1311$$

Bir programda fonksiyon kodun içine yazılmıştı. Hoca bunu sert biçimde eleştirdi (bkz. Bölüm 9). Program ilk denemede $1363$ vermedi; hoca fonksiyondaki terimleri saydı, öğrenci fonksiyonu düzeltince sonuç $1363$ civarında çıktı (01:01:04-01:01:43).

## 8. Gregory-Newton Enterpolasyonu

### 8.1 Üçüncü Dereceden Veri Tablosu

Hocanın enterpolasyon için en sık kullandığı tablo (00:16:20-00:17:13, 00:22:08, 00:45:38-00:46:32, 01:16:00-01:16:27, 01:20:09-01:20:38, 02:01:32-02:01:59):

| $x$ | $f$ | $\Delta f$ | $\Delta^2 f$ | $\Delta^3 f$ | $\Delta^4 f$ |
|---:|---:|---:|---:|---:|---:|
| 0 | -4 | 2 | 14 | 18 | 0 |
| 1 | -2 | 16 | 32 | 18 | 0 |
| 2 | 14 | 48 | 50 | 18 | 0 |
| 3 | 62 | 98 | 68 | 18 | |
| 4 | 160 | 166 | 86 | | |
| 5 | 326 | 252 | | | |
| 6 | 578 | | | | |

(Fark sütunları ara adım olarak eklendi; Python ile kontrol edildi.)

Bir öğrenci fark tablosunu yazdırıyor ama fonksiyonu yazdırmıyordu. Hoca bu tabloya bakarak fonksiyonun kaçıncı dereceden olduğunu sordu. Öğrenci söyleyemeyince hoca şunu hatırlattı (00:17:49-00:18:14):

> **Hocanın vurgusu:** Fark tablosunu açtığımızda farkların sabitlendiği nokta fonksiyonun derecesini verir. Burada üçüncü farklar sabittir (18), yani fonksiyon üçüncü dereceden. "Unutma."

Hocanın kontrol hesabından (02:02:26-02:02:53) polinom $f(x)=3x^3-2x^2+x-4$ olarak çıkıyor. Kontrol: $f(0)=-4$, $f(1)=-2$, $f(2)=24-8+2-4=14$.

Derste istenen değerler:

- $x=4$: $f(4)=160$ (00:17:26-00:17:30).
- $x=6$: $578$ (00:22:34).
- $x=1$: $-2$ (00:46:32).
- $x=3$ (beş noktalı tablo, $x=0,\dots,4$): $62$ (01:05:29-01:05:54).
- $x=3.5$: Bir program, $x$'i tamsayı olarak okuduğu için $3$'e yuvarladı ve $62$ verdi. Hoca bunu yakaladı: "ben illa tamsayı vermek istemeyebilirim, arada bir değer verebilirim" (01:16:42-01:17:04). Doğru değer $f(3.5)=103.625$'tir (Python ile hesaplandı).
- $x=7$: $934$ (01:21:05, 02:01:59). Bu nokta tablonun dışındadır (dış değer kestirimi). Hoca önce sonucun $578$'den büyük çıkması gerektiğini söyledi (01:21:05), sonra elle kontrol etti:

$$f(7)=3\cdot7^3-2\cdot7^2+7-4=1029-98+7-4=934$$

### 8.2 Başlangıç Değeri ve Veri Girişi

Bir programda $x$ değerleri tek tek alınıyor, veri girişi $x$ için $99$ girilince bitiyordu (ekrandan, 00:15:00): `while (x[i] != 99)`. Programda ayrıca "x ler arası artım miktarı (h) sabit olmalıdır" uyarısı vardı ve $h$, `x[1] - x[0]` olarak hesaplanıyordu. Hoca $99$'un neyin kontrolü olduğunu sordu; öğrenci bunun girişin bittiğini gösteren bir işaret olduğunu açıkladı (00:13:50-00:17:21). Hoca da "sen benden eleman sayısı istemiyorsun, bitti deyince 99 giriyorsun" diye özetledi.

Hoca bu sırada tablonun sıfırdan başlaması gerekip gerekmediğini de sordu; $x$'in örneğin $52$'den başlayabileceğini söyledi (00:16:33).

Başka bir programda ileri fark matrisi hesaplanıp yazdırılıyor, $h$ yine `diziInput[1] - diziInput[0]` ile bulunuyor ve sonuç ilk terim `fxMatris[0][0]` ile çarpanların toplamı olarak hesaplanıyordu (ekrandan, 01:05:00). Bu program "kökleri eşit aralıkla giriniz" diye uyarıyordu; hoca öğrencinin değişken dönüşümsüz (sabit artımlı) çözdüğünü fark etti (01:05:12).

### 8.3 Eşit Olmayan Aralıklar ve Değişken Dönüşümü

Hocanın ikinci tablosu nüfus verisi gibi görünen şu tabloydu (00:20:54-00:20:59, 00:48:57-00:49:27, 01:18:23-01:19:19, 02:00:58):

| $x$ | 1891 | 1901 | 1911 | 1921 | 1931 |
|---:|---:|---:|---:|---:|---:|
| $f$ | 46 | 66 | 81 | 93 | 101 |

Bir öğrenci "$x$ değerler arasındaki farkı" isteyince hoca farkın sabit olmayabileceğini söyledi: aralıklar sabit de olabilir, her biri farklı da olabilir (00:21:02-00:21:19). Öğrenci, değişken dönüşümü yapılmasının istenmediğini hatırlattı. Hoca da bu tabloda aralıkların gerçekten eşit olduğunu görüp girişe devam etti, sonra yedi noktalı tabloya geçti.

$x=1895$ için bir programın çıktısı $54.852798$ oldu (ekrandan, 00:50:00). Hesap (ara adım eklendi): $h=10$, $s=(1895-1891)/10=0.4$; ileri farklar $\Delta f_0=20$, $\Delta^2 f_0=-5$, $\Delta^3 f_0=2$, $\Delta^4 f_0=-3$.

$$f(1895)\approx46+0.4(20)+\frac{0.4(-0.6)}{2!}(-5)+\frac{0.4(-0.6)(-1.6)}{3!}(2)+\frac{0.4(-0.6)(-1.6)(-2.6)}{4!}(-3)$$

$$=46+8+0.6+0.128+0.1248=54.8528$$

Hoca bu gösterimin sonunda şu açıklamayı yaptı (00:49:32-00:49:42):

> **Hocanın vurgusu:** Formülün basitleştirilmemiş ilk halini kullandığımızda artımlar herhangi bir aralıkta olabilir; sabit olması gerekmez. Artımları bir $h$'ye bölerek kullanırsak her türlü işlemi yapabiliriz.

Bir başka gösterimde hoca öğrenciye neden orijinal formülü kullanmadığını sordu ve bunu derste defalarca söylediğini belirtti (01:06:47-01:07:04). Sabit artımlı bir programı genelleştirmek için ne yapılacağını da şöyle anlattı (01:15:31-01:15:53): hesaplanan formülde $x$'ten $x_0$ çıkarılacak, çünkü tablo sıfırdan başlamıyor, bir de $h$'ye bölünecek; değişiklik yalnız orada.

$$s=\frac{x-x_0}{h}$$

Orijinal formülle yazdığını söyleyen bir öğrencinin programı nüfus tablosu için tek bir $h$ istedi (01:19:19). Hoca $h$'nin burada sabit olmadığını varsaydığını, bu durumda tek bir $h$ istenemeyeceğini söyledi (01:19:45):

> **Hocanın vurgusu:** $h$ sabit değilse her yerde aynı $h$ kullanılmaz; ardışık iki $x$ arasındaki farka bakılıp ilgili yere o yazılır.

> **Ek bilgi (derste anlatılmadı):** Eşit aralıklı olmayan noktalarda genellikle Newton bölünmüş farklar formülü kullanılır: $f(x)\approx f_0+(x-x_0)f[x_0,x_1]+(x-x_0)(x-x_1)f[x_0,x_1,x_2]+\dots$ Burada her bölünmüş fark, farkın ilgili $x$ aralığına bölünmesiyle bulunur. Aralıklar eşit olduğunda bu formül Gregory-Newton ileri fark formülüne indirgenir.

## 9. Hocanın Kod Beklentileri ve Görülen Programlama Hataları

### 9.1 Fonksiyon Koda Gömülmemeli

Bir öğrencinin trapez ve kök bulma programlarında fonksiyon kodun içine yazılmıştı ve hoca her denemede öğrencinin kodu değiştirmesini beklemek zorunda kaldı (00:58:32-01:04:08). Hoca bunu kabul etmediğini açıkça söyledi: "hiç yakışmıyor, böyle sakın yapmayın" (01:00:05), "böyle yazılmaz" (01:02:24, 01:04:08).

> **Hocanın vurgusu:** Fonksiyon kullanıcıdan alınmalıdır; program her yeni fonksiyon için yeniden derlenmemelidir.

Aynı şekilde bir öğrencinin Gauss-Seidel programı özel bir durumda hata verince hoca, programın özel duruma göre yazılmayacağını söyledi (00:26:02). Hoca, eksik ve çalışmayan yöntemlerin de yazılmasını, böylece algoritmanın geliştirilmesini istedi (00:26:34).

Buna karşılık bir öğrenci, fonksiyonu metin olarak (örneğin "x kare artı iki x") alıp çözümleyen bir program yazmıştı; hoca bunu ilgiyle karşıladı (00:53:07-00:53:19).

### 9.2 C'de Çarpma İşareti ve İşlem Önceliği

Fonksiyonu koda gömülü programda fonksiyon önce şöyle yazılmıştı (ekrandan, 01:00:00):

```c
return( (2x*x*x*x*x) - (3x*2*x) + 3);
```

Derleyici "invalid suffix "x" on integer constant" hatası verdi. C'de `2x` geçerli bir ifade değildir; katsayıyla değişken arasına `*` konmalıdır: `2*x*x*x*x*x - 3*x*x + 3`. Hoca terimlerin etrafına parantez koymanın gerekip gerekmediğini sordu. Öğrenci derleyicinin işlem önceliğini kendisinin bildiğini kabul etti (00:59:17-00:59:44).

### 9.3 Tamsayı Okuma

Gregory-Newton'da istenen $x$ değerini `int` olarak tanımlayan program $3.5$'i $3$'e yuvarladı (01:16:50-01:17:04). Sayısal yöntemlerde girdi ve ara değerler ondalıklı tipte (`float`, `double`) tutulmalıdır.

### 9.4 Ondalık Ayırıcı

Bir türev programı seçim ekranında girdi almadan çıkıyordu. Hoca fonksiyonun içine girilip girilmediğini görmek için bir "hello" yazdırılmasını önerdi; yazı çıkmadı, yani program o fonksiyona hiç girmiyordu (01:30:24-01:31:42). Öğrenci sonradan sorunun hata payının ondalık virgülle girilmesinden kaynaklandığını buldu (01:38:33) ve düzeltilmiş programı gösterdi (01:39:16-01:40:00).

<!-- BELİRSİZ: altyazıda "0 nokta olarak şey yapıyormuş, 0 virgül yerine, float alırken hata payını" deniyor; hatanın tam nedeni ekranda görülmedi. -->

> **Ek bilgi (derste anlatılmadı):** C'de `scanf("%f", ...)` ondalık ayırıcı olarak noktayı bekler. `0,1` girilirse yalnız `0` okunur, `,1` girdi tamponunda kalır ve sonraki `scanf` çağrıları bu karakterlere takılıp değer okuyamaz. Bu yüzden program, kullanıcıya soru sorduğu halde girdi almıyormuş gibi görünür.

### 9.5 Kodu Okuyabilmek

Hoca hemen her gösterimde önce kodun ilgili kısmını görmek istedi: formülün hesaplandığı yer, elemanter satır işlemlerinin yapıldığı yer, ikiye bölmede aralığın yarıya bölündüğü yer (00:30:24), türevde $x_0$, $x_1$ değerlerinin nereden geldiği (00:36:32). Öğrencinin kendi kodunu açıklayabilmesi, programın doğru sonuç vermesi kadar önemsendi. Hoca birkaç kez programın ne istediğini ekrandan okuyamadığını söyledi (00:42:21).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:08:53 ve 00:31:04): $f(x)=x^3+x^2-9x-9$ fonksiyonunun kökünü (a) Newton-Raphson ile $x_0=-5$ başlangıcından, (b) ikiye bölme ile $[-4,-2]$ aralığında, $\varepsilon=0.001$ ile bulun.

> **Çözüm:** $f(x)=(x+1)(x-3)(x+3)$. (a) Newton-Raphson $-3$'e yakınsar. (b) $f(-4)=-21$, $f(-2)=5$; aralıktaki tek kök $-3$'tür. Derste iki programda da $-3$ bulundu.

**Soru 2** (derste sözlü, 00:02:59): $A=\begin{bmatrix}1&2&3\\4&5&6\\7&2&9\end{bmatrix}$ matrisinin tersini bulun.

> **Çözüm:** $\det A=-36$, $A^{-1}\approx\begin{bmatrix}-0.9167&0.3333&0.0833\\-0.1667&0.3333&-0.1667\\0.75&-0.3333&0.0833\end{bmatrix}$ (Python ile hesaplandı; hoca $-0.92$, $0.083$, $0.75$, $0.17$ elemanlarına baktı).

**Soru 3** (derste sözlü, 00:34:12): $B=\begin{bmatrix}1&3&5&9\\1&3&1&7\\4&3&9&7\\5&2&0&9\end{bmatrix}$ matrisinin tersini bulun. Satır değiştirmeyen bir Gauss-Jordan programı neden başarısız olur?

> **Çözüm (derste kısmen verildi):** $\det B=-376$, matris terslenebilir. $R_2-R_1=[0,0,-4,-2]$ olduğu için ikinci pivot sıfırdır; satır değiştirilmezse sıfıra bölme oluşur (hoca 01:09:31'de bunu söyledi). Python ile $B^{-1}$'in ilk satırı yaklaşık $[-0.277,\;0.043,\;0.149,\;0.128]$.

**Soru 4** (derste sözlü, 00:11:38): $5x-2y+3z=-1$, $-3x+9y+z=2$, $2x-y-7z=3$ sistemini Gauss eliminasyonuyla çözün.

> **Çözüm:** $x\approx0.186$, $y\approx0.331$, $z\approx-0.423$ (hoca "0.18, 0.33, eksi 0.42" diye okudu; Python ile kontrol edildi).

**Soru 5** (derste sözlü, 01:42:33; ekrandan, 01:45:00): $x+y+z=25$, $5x+3y+2z=0$, $y-z=6$ sistemini çözün.

> **Çözüm (derste verilmedi):** Python ile $x=-26.2$, $y=28.6$, $z=22.6$. Katsayılar sütun sütun okunursa devrik sistem çözülür ve yanlış olarak $(-19,\;8.8,\;-7.4)$ bulunur (ekrandan, 01:45:00).

**Soru 6** (derste sözlü, 00:04:28; ekrandan, 00:05:00): $f(x)=3x^2-2x-1$ için $x=1$'de $h=0.25$ ile merkezi farkla türevi hesaplayın.

> **Çözüm:** $\dfrac{f(1.25)-f(0.75)}{0.5}=\dfrac{1.1875+0.8125}{0.5}=4$ (ekranda $4.000000$).

**Soru 7** (derste sözlü, 00:39:00; ekrandan, 00:40:00): $f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$ için $x=1$'de $h=0.25$ ile türevi merkezi ve ileri farkla hesaplayın.

> **Çözüm:** Merkezi fark $-2.134375$ (ekranda), ileri fark yaklaşık $-2.5234$ (Python ile hesaplandı). Gerçek değer $-2.1$.

**Soru 8** (derste sözlü, 00:27:50 ve 01:47:12): $\int_1^4(2x^5-3x^2+3)\,dx$ integralini $n=6$ ile trapez ve Simpson yöntemleriyle hesaplayın.

> **Çözüm:** Trapez $\approx1363.59$, 1/3 Simpson $\approx1311.63$ (Python ile hesaplandı; hoca $1363$ ve $1311$ bekledi). Gerçek değer $1311$.

**Soru 9** (derste sözlü, 00:07:16): $\int_1^3(x^2+2x)\,dx$ integralini $n=6$ ile 3/8 Simpson yöntemiyle hesaplayın.

> **Çözüm:** $50/3\approx16.667$. Simpson ikinci dereceden polinomda tam sonuç verir.

**Soru 10** (derste sözlü, 00:16:20 ve 01:20:09): $x=0,1,\dots,6$ için $f=-4,-2,14,62,160,326,578$ tablosunda polinomun derecesini bulun ve $f(4)$, $f(3.5)$, $f(7)$ değerlerini Gregory-Newton enterpolasyonuyla hesaplayın.

> **Çözüm:** Üçüncü farklar sabit (18), polinom üçüncü dereceden: $f(x)=3x^3-2x^2+x-4$. $f(4)=160$, $f(3.5)=103.625$ (Python ile hesaplandı), $f(7)=934$ (hoca 02:02:26'da elle doğruladı).

**Soru 11** (derste sözlü, 00:48:57; ekrandan, 00:50:00): $1891,1901,1911,1921,1931$ için $46,66,81,93,101$ tablosunda $f(1895)$'i bulun.

> **Çözüm:** $s=0.4$; $46+8+0.6+0.128+0.1248=54.8528$ (ekranda $54.852798$).

**Soru 12** (derste sözlü, 00:56:40 ve 01:03:23): $x^2-4x-5$ fonksiyonunun $[4,7]$ aralığındaki kökünü bulun. $[-5,-2]$ aralığında kök var mıdır?

> **Çözüm:** $[4,7]$ aralığında kök $5$'tir. $[-5,-2]$ aralığında $f(-5)=40$, $f(-2)=7$; kökler $5$ ve $-1$ bu aralığın dışında, kök yoktur.

## Dersin Toparlaması

Bu kayıtta yeni konu anlatılmadı. Proje gösterimleri, dönem boyunca işlenen on yöntemin pratikte nerede zorlandığını gösterdi. Matris tersinde ve Gauss eliminasyonunda sıfır pivot, determinant sıfır olmasa da programı çökertebiliyor; çözüm satır değiştirmektir. Gauss-Seidel'de köşegen baskın olmayan sistemler ıraksayabilir. Sayısal türevde merkezi fark, ileri farktan daha doğru sonuç verdi. Sayısal integralde trapez ile Simpson arasındaki fark beşinci dereceden polinomda açıkça göründü. Gregory-Newton'da hoca iki şeyi tekrar tekrar vurguladı: fark tablosunda sabitlenen sütun polinomun derecesini verir, formülün basitleştirilmemiş hali ise eşit olmayan aralıklarda da kullanılabilir.

Hocanın kod beklentileri de netleşti: Fonksiyon kodun içine gömülmemeli, program özel durumlara göre yazılmamalı, iteratif yöntemler sabit iterasyon sayısıyla değil ardışık iki kök arasındaki farkla durdurulmalı, ara değerler ondalıklı tipte tutulmalı. Öğrencinin kendi kodunu açıklayabilmesi de programın doğru sonuç vermesi kadar önemli.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
