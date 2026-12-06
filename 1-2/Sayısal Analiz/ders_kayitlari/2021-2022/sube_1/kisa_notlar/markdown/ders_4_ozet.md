# Ders 4 Çalışma Özeti

## Genel Konular

- Dersin biçimi: sayısal yöntem programlarının test örnekleriyle denenmesi
  - Bu oturumda yeni konu anlatılmadı. Dönem boyunca görülen on yöntemin C programları, hocanın verdiği test girdileriyle çalıştırıldı ve kodların mantığı tartışıldı.
  - Denenen yöntemler: ikiye bölme (bisection), regula falsi, Newton-Raphson, matris tersi, Gauss eliminasyonu, Gauss-Seidel, sayısal türev (ileri, geri, merkezi fark), trapez ve Simpson integrali, değişken dönüşümsüz Gregory-Newton enterpolasyonu.
  - Programlar polinomu derece ve katsayılarla alıyor; polinomun değeri bir yardımcı fonksiyonla hesaplanıyor.
- Matris tersi (Gauss-Jordan)
  - Matrisin yanına birim matris konur, elementer satır işlemleriyle sol taraf birim matrise çevrilir; sağ tarafta ters matris kalır.
  - $3\times3$ test matrisi $\begin{bmatrix}1&2&3\\4&5&6\\7&2&9\end{bmatrix}$ için ilk satır $-0.92,\ 0.33,\ 0.08$ çıkar (ekrandan, 00:05:00).
  - $4\times4$ test matrisi $\begin{bmatrix}1&3&5&9\\1&3&1&7\\4&3&9&7\\5&2&0&9\end{bmatrix}$ birçok programda `-1.#IND00` (tanımsız) sonucu verdi (ekrandan, 02:25:00). İlk adımdan sonra köşegendeki eleman sıfır olur.
  - Ek matris (kofaktör, transpoz) ile determinanta bölme yöntemini kullanan programlar doğru sonucu verdi: ilk satır $-0.277,\ 0.043,\ 0.149,\ 0.128$, son eleman $0.096$.
- Newton-Raphson
  - $f(x)=x^2-4x-5$, $x_0=-3$, $\varepsilon=0.001$: dördüncü iterasyonda kök $-1$ bulunur.
  - Newton-Raphson alt-üst aralık istemez, tek başlangıç değeri yeter. Türev analitik ($2x-4$) ya da sayısal olarak alınabilir.
- Sayısal türev
  - Test fonksiyonu: $f(x)=-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$, $x=1$, $h=0.25$.
  - İleri fark $-2.52$, geri fark $-1.75$, merkezi fark $-2.13$; gerçek değer $f'(1)=-2.1$. Merkezi fark gerçeğe en yakın olanıdır.
  - $f(x)=x^3-x^2-x-1$ için $f'(1)=0$; merkezi fark $h=0.25$ ile $0.0625$ verir, $h$ küçüldükçe sıfıra yaklaşır.
- İkiye bölme ve regula falsi
  - Test polinomu: $x^3+x^2-9x-9=(x+1)(x-3)(x+3)$, kökler $-3,\ -1,\ 3$.
  - $[-5,-2]$ aralığında ikiye bölme $-3$ bulur; $[-2,0]$ aralığında $-1$ bulunur.
  - $[8,11]$ aralığında işaret değişmez, kök yoktur; program bunu söylemelidir (ekrandan, 01:10:00).
  - Uç noktalar kökse ($[-3,3]$) $f(a)f(b)=0$ olur. Kontrol $f(a)f(b)<0$ yerine $\le 0$ ile yapılmalı, çarpım sıfırsa o uç nokta kök diye bildirilmelidir.
  - $[-5,0]$ aralığında iki kök ($-3$ ve $-1$) vardır, uçlarda işaret aynıdır. Program yalnız "hata" dememeli, aralıkta birden fazla kök olabileceğini söyleyip aralığın değiştirilmesini istemelidir.
- Gauss eliminasyonu
  - $x+y+z=25,\ 5x+3y+2z=0,\ y-z=6$ sistemi üst üçgen hale getirilip geri yerine koyma ile çözülür: $x=-26.2,\ y=28.6,\ z=22.6$.
- Gauss-Seidel
  - Program önce satırları, köşegende mutlak değerce en büyük katsayı olacak şekilde yeniden sıralar.
  - İki denklemde en büyük katsayı aynı sütundaysa (eşit büyüklükte) sıralama bozulur. Bu durumu ayrıca kontrol etmek gerekir.
  - $5x-2y+3z=-1,\ -3x+9y+z=2,\ 2x-y-7z=3$, başlangıç $(0,0,0)$: $x=0.186120,\ y=0.331230,\ z=-0.422713$.
  - $2x+5y=16,\ 3x+y=11$: çözüm $(3,2)$.
  - Durma koşulu sabit iterasyon sayısı olmamalı. Art arda iki iterasyonun farkı $\varepsilon$'dan küçük olunca durulmalıdır.
- Gregory-Newton enterpolasyonu
  - Tablo: $x=0,\dots,6$; $y=-4,-2,14,62,160,326,578$. Fark tablosunda $\Delta^3$ sabit $18$, $\Delta^4=0$ (ekrandan, 00:35:00). $f(4)=160$ çıkmalıdır.
  - İkinci tablo: $x=1891,1901,1911,1921,1931$; $y=46,66,81,93,101$. $f(1895)\approx 54.85$.
- Sayısal integral
  - $f(x)=2x^5-3x^2+3$, $[1,4]$, $n=6$: Simpson 1/3 $1311.625$, trapez $1363.59$; $n=3$ ile trapez $1519.5$. Gerçek değer $1311$.
  - $f(x)=x^2+2x$, $[1,3]$, $n=6$: Simpson $16.667$, trapez $16.704$.
  - Simpson 1/3 kuralında aralık sayısı çift olmalıdır; program bunu kontrol etmelidir (ekrandan, 00:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Program esnek olmalı
  - Aynı veri için yeni bir $x$ değeri sorulabilmeli, kullanıcı bütün tabloyu yeniden girmek zorunda kalmamalı.
  - Aralığın hangi sırayla girildiğini program kendisi kontrol edip $a$ ve $b$'yi doğru atamalı.
- Hata mesajı açıklayıcı olmalı
  - "Hata" demek yerine nedeni söylenmeli (aralıkta kök yok, aralıkta birden fazla kök var, determinant sıfır gibi). Kullanıcı ancak böyle aralığını ya da girdisini düzeltebilir.
- Bir girdide çalışıp diğerinde çalışmayan kod doğru değildir
  - Hata adım adım izlenerek (trace) bulunmalı. Büyük $x$ değerlerinde tam sayı (int) değişkenlerin taşması gibi nedenler kontrol edilmeli.
- İterasyonlu yöntemlerde durma koşulu
  - Kullanıcıya iterasyon sayısı sormak yerine art arda bulunan kökler arasındaki fark $\varepsilon$ ile karşılaştırılmalıdır.
- Gerçek kökü kullanıcıdan istemenin anlamı yok
  - Gerçek kök bilinseydi yöntemi çalıştırmaya gerek kalmazdı.

## Kısa Tekrar Notları

- Newton-Raphson tek başlangıç değeriyle çalışır; ikiye bölme ve regula falsi işaret değiştiren bir aralık ister.
- Uç noktada $f(a)f(b)=0$ ise uç nokta köktür; kontrol $\le 0$ ile yapılır.
- Aralıkta çift sayıda kök varsa uçlarda işaret aynı çıkar; kapalı yöntemler bu aralıkta başlayamaz.
- Merkezi fark, ileri ve geri farktan daha doğrudur; $h$ küçüldükçe sonuç gerçeğe yaklaşır.
- Gauss-Jordan ile ters alırken köşegene sıfır gelirse satır değiştirmek gerekir; yoksa sıfıra bölme olur.
- Gauss-Seidel'de köşegen baskın sıralama ve $\varepsilon$ tabanlı durma koşulu gerekir.
- Simpson 1/3 için $n$ çift olmalı.
- Gregory-Newton'da fark tablosu, $\Delta^k$ sıfırlanınca polinomun derecesini gösterir.

## Detaylı Açıklamalar

- Matris tersinde sıfır pivot
  - Test edilen $4\times4$ matriste ilk sütun yok edildikten sonra ikinci satır $(0,\ 0,\ -4,\ -2)$ olur, yani $a_{22}=0$ gelir. Satır değiştirmeden yapılan Gauss-Jordan bu noktada sıfıra böler ve bütün sonuç tanımsız çıkar. Bazı programlar bu durumda "determinant sıfır" diye bildirdi. Oysa matrisin determinantı $-376$'dır, matris terslenebilir. Ek matris yöntemini kullanan programlar doğru sonucu buldu.
  - Hoca, bölme ile çıkarma işlemlerinin sırasının değiştirilmesini önerdi ve öğrencilerden kodu bu açıdan incelemelerini istedi.
  - Ders sonrası not: Derste bu matrisin tersinin elementer satır işlemleriyle bulunamadığı söylendi. Doğrusu: satır değiştirme (pivotlama) eklenirse Gauss-Jordan bu matrisin tersini de bulur. Sorun yöntemde değil, sıfır pivotun kontrol edilmemesindedir.
- Türev testindeki fark
  - Hoca bir programa $f$ yerine katsayıları $-0.4,\ -0.45,\ -1,\ -0.25$ olan $g(x)=-0.4x^3-0.45x^2-x-0.25$ polinomunu girdirdi. Bu, $f$'nin türevidir. $x=1$, $h=0.25$ için program geri fark $-2.7125$, merkezi fark $-3.125$, ileri fark $-3.5375$ verdi (ekrandan, 00:20:00). Hoca elindeki $-2.13$ değeriyle karşılaştırınca sonucu yanlış sandı.
  - Ders sonrası not: Hocanın elindeki değerler 4. dereceden $f$ içindir. $g$ için programların sonuçları doğrudur; $g'(1)=-1.2-0.9-1=-3.1$ olduğundan merkezi fark $-3.125$ beklenen değerdir. $h=0.1$ ile çıkan $-3.269,\ -2.939,\ -3.104$ değerleri de python ile doğrulandı.
- Merkezi fark hatası
  - $f(x)=x^3-x^2-x-1$ için $f'(x)=3x^2-2x-1$, $f'(1)=0$. Merkezi fark $h=0.25$ ile $0.0625$ verdi. Hoca $h$'yi küçülttürünce sonuç sıfıra çok yaklaştı.
  - Ek bilgi (derste anlatılmadı): Kübik bir polinomda merkezi farkın hatası tam olarak $\frac{h^2}{6}f'''$'tür. Burada $f'''=6$ olduğundan hata $h^2=0.0625$'tir.
- Gregory-Newton
  - Birinci tablodan elde edilen polinom $f(x)=3x^3-2x^2+x-4$ olup $f(4)=160$ verir.
  - Bir program fark tablosunu doğru kurduğu halde $f(4)$ için $448$ verdi (ekrandan, 00:35:00). Hata tabloda değil, polinomun hesaplandığı kısımdadır.
  - Bir denemede $x=1895$ yerine $1995$ girildi ve sonuç negatif çıktı. Ders sonrası not: $1995$ tablonun dışında kaldığı için bu bir ekstrapolasyondur; 4. dereceden polinomun baş katsayısı negatif olduğundan sonuç ($\approx -476.27$) negatif çıkar. Bu programın hatası değildir.
- Gauss-Seidel iterasyonu
  - $(0,0,0)$'dan başlayan iterasyon dördüncü adımda $(0.1864,\ 0.3312,\ -0.4226)$'ya, yedinci adımda 6 basamak doğrulukla sonuca ulaşır. Sonraki adımlar aynı değeri tekrar eder. Bu yüzden durma koşulu fark kontrolü ile konmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
