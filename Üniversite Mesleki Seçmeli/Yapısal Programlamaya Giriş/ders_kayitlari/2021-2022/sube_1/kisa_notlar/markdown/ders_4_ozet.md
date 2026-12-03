# Ders 4 Çalışma Özeti

## Genel Konular

- Ders, tahtada (Zoom beyaz tahtası) çizilen akış diyagramlarıyla ilerleyen bir problem çözme dersidir. Her problemde önce akla gelen ilk çözüm kurulur, sonra karmaşıklığı hesaplanır ve problemin yapısı kullanılarak daha hızlı bir çözüm aranır.
- İki değişkenin değerlerini yer değiştirme (swap)
  - Standart çözüm geçici bir değişken kullanır: `temp = a`, `a = b`, `b = temp` (ekrandan, 00:15:00).
  - Doğrudan `a = b` yazılırsa `a`'nın eski değeri kaybolur; bu yüzden önce saklanması gerekir.
  - Ek değişken kullanmadan çözüm: `a = a + b`, `b = a - b`, `a = a - b`. Tahtada çubuklarla gösterildi: `a` 2, `b` 4 birim iken önce `a` 6 olur, sonra `b` 2, en sonda `a` 4 olur (ekrandan, 00:20:00).
  - Bu yöntem yalnız toplanabilen türlerde çalışır; örneğin iki metin (string) için kullanılamaz.
  - Zaman-bellek ödünleşimi: standart çözüm 3 atama yapar; toplama yöntemi 3 aritmetik işlem ve 3 atama yapar. Zamandan kaybedilir, bellekten kazanılır.
- Toplamı 1000 olan Pisagor üçlüsü
  - Problem: $a + b + c = 1000$, $a^2 + b^2 = c^2$, $a, b, c > 0$ tam sayı olan üçlüleri bul (ekrandan, 00:25:00).
  - İlk çözüm: `i`, `j`, `k` için 1'den 1000'e üç iç içe döngü ve `i + j + k == 1000 && i*i + j*j == k*k` sorgusu (ekrandan, 00:30:00). Sorgu $1000^3 = 10^9$ kez çalışır.
  - Bir öğrenci önerisi: $c$ hem $a$'dan hem $b$'den büyük olacağı için ikinci döngü `i`'den, üçüncü döngü `j`'den başlatılabilir. Bu, küpün tamamı yerine yaklaşık yarısının taranması demektir.
  - İyileştirilmiş çözüm: yalnız `i` ve `j` döngüsü kurulur, `k = 1000 - i - j` hesaplanır (ekrandan, 00:35:00). Geriye yalnız `i*i + j*j == k*k` sorgusu kalır. Karmaşıklık $n^3$'ten $n^2$'ye iner, yani 1000 kat hızlanma.
- Sayı üçgeninde n'inci satırın son elemanı
  - Üçgen: 1; 2 3; 4 5 6; 7 8 9 10; 11 12 13 14 15; ... (ekrandan, 00:40:00). Her satırda eleman sayısı bir artar. Soru: 1000'inci (genel olarak n'inci) satırın son elemanı nedir?
  - Doğrudan çözüm: `t = 0`; dış döngü `i = 1..n`, iç döngü `j = 1..i`, içeride `t = t + 1`; sonunda `t` yazılır (ekrandan, 00:45:00). İç işlem yaklaşık $n^2/2$ kez çalışır.
  - Bir öğrenci her adımda sayıyı `i` kadar artıran $O(n)$ bir çözüm önerdi.
  - Satır sonları 1, 3, 6, 10, 15, ... yani 1'den n'e kadar sayıların toplamıdır: $\dfrac{n(n+1)}{2}$. Bu çözüm $O(1)$'dir.
- Diziyi ters çevirme
  - Örnek: `7 3 5 6 2` dizisi `2 6 5 3 7` olur (ekrandan, 01:05:00).
  - 1 ile n, 2 ile n-1, 3 ile n-2, genel olarak `i` ile `n - i + 1` swap edilir.
  - Döngü n'e kadar giderse ikinci yarıda yapılan swap'lar ilk yarıdakileri geri alır ve dizi eski haline döner. Döngü $\lfloor n/2 \rfloor$'ye kadar gitmelidir (8 elemanda 4, 9 elemanda yine 4; ortadaki eleman yerinde kalır).
- Palindrom dizi
  - Ters çevrildiğinde aynı kalan dizidir: `1 2 3` palindrom değil, `1 3 1`, "aka", "akka" palindromdur (ekrandan, 01:10:00).
  - A yöntemi: orijinal diziyi sakla, kopyasını ters çevir, iki diziyi eleman eleman karşılaştır. Maliyet $n/2 + n$, yani mertebe olarak $n$.
  - B yöntemi (bir öğrenci önerisi): yeni dizi oluşturmadan `while` döngüsüyle `a[i]` ile `a[n-i+1]` karşılaştırılır; eşit olduğu sürece `i` artar, eşitsizlik bulununca döngüden çıkılır. Çıkışta, eşitsizlik yüzünden mi yoksa $\lfloor n/2 \rfloor$ sınırı aşıldığı için mi çıkıldığı sorulur. Maliyet $n/2$.
- 6 basamaklı palindrom sayıları yazdırma
  - Arama yaklaşımı: 100000 ile 999999 arasındaki her sayının basamakları bir diziye atılır ve palindrom olup olmadığı kontrol edilir. Maliyet $10^5$ mertebesinde (n basamak için $10^{n-1}$).
  - Üretme yaklaşımı: `i = 100..999` döngüsünde `i` basamaklarına `a b c` diye ayrılır ve `a b c c b a` yazdırılır (ekrandan, 01:20:00). Maliyet $10^3$, genel olarak $10^{\lfloor n/2 \rfloor}$.
  - Tek basamak sayısında (örneğin 7) ortaya 0-9 arası bir rakam eklenir; bu sabit 10 kat bir iştir, mertebe değişmez.
- n basamaklı palindrom sayılarının adedi
  - Sayma, üretme döngüsünde yazdırmak yerine bir sayaç artırarak yapılabilir.
  - Tablo (ekrandan, 01:30:00): $P(1) = 9$, $P(2) = 9$, $P(3) = 90$, $P(4) = 90$, $P(5) = 900$, $P(6) = 900$. Baştaki sıfır sayılmaz, 0 pozitif olmadığı için alınmaz.
  - Her (n-1) basamaklı palindromun ortasına 10 farklı rakam konabilir; örneğin 22'den 202, 212, ..., 292 üretilir.
  - Genel formül: $P(k) = 9 \times 10^{\lfloor (k-1)/2 \rfloor}$. Kontrol: $k=5$ için $9 \times 10^2 = 900$, $k=6$ için $\lfloor 5/2 \rfloor = 2$, yine 900.
  - Formülün maliyeti $O(1)$ değildir: $10^x$ döngüyle hesaplanırsa yaklaşık $(k-1)/2$ çarpma gerekir, yani mertebe $n$. Bu yine $10^{n/2}$'ye göre çok büyük bir iyileşmedir.
- Kendi başına çalışılacak iki problem
  - Toplamı çarpımına eşit n tane pozitif tam sayı bul: n = 2 için 2, 2; n = 3 için 1, 2, 3; n = 7 için 4, 3, 1, 1, 1, 1, 1 (toplam = çarpım = 12) (ekrandan, 01:40:00).
  - $a(0) = 0$; $a(n-1) > n$ ve $a(n-1) - n$ dizide yoksa $a(n) = a(n-1) - n$, değilse $a(n) = a(n-1) + n$ (ekrandan, 01:45:00). İlk terimler 0, 1, 3, 6, 2, 7, 13, 20. Soru: n sonsuza giderken dizi bütün pozitif tam sayıları içerir mi?

## Hocanın Özellikle Vurguladığı Kısımlar

- Zaman ve bellek çoğu zaman birbirine karşıdır
  - Birinden kazanırken diğerinden kaybedilir; ikisini birden iyileştiren çözüm iyi ama bulması zordur.
- n'den bağımsız sabit sayıda işlem en iyi durumdur
  - İşlem sayısının 3 ya da 5 olması fark etmez; n değiştikçe işlem sayısı değişmiyorsa çözüm $O(1)$'dir.
- Toplanan terimlerde en büyük terim belirleyicidir
  - $n/2 + n$ karmaşıklık açısından $n$ sayılır.
- Aramak yerine üretmek
  - Palindrom sayıların kuralı bilindiği için bütün sayılar taranmaz, palindromlar doğrudan oluşturulur.
- Neden iyi algoritma?
  - Küçük n'de $n^2$ ile $n \log_2 n$ arasındaki fark hissedilmez. Gerçek hayattaki veri büyüklükleri sürekli arttığı için iyi algoritmanın etkisi büyük verilerde ortaya çıkar. Bilgisayarın hızına güvenmek yetmez; analiz ve matematik kullanılmalıdır.
- Problemi önce kendin çöz
  - Çözümü hemen internette aramak yerine önce kendi başına uğraşmak problem çözme becerisini geliştirir; mühendislikte karşılaşılan problemlerin çözümü çoğu zaman hazır bulunmaz.

## Kısa Tekrar Notları

- Swap: `temp` ile 3 atama; ek değişkensiz yöntem `a=a+b; b=a-b; a=a-b;` yalnız toplanabilir türlerde.
- Pisagor üçlüsü (toplam 1000): üç döngü $10^9$; `k = 1000 - i - j` ile iki döngü $10^6$.
- Sayı üçgeni: n'inci satırın sonu $n(n+1)/2$; iç içe döngü $n^2/2$, tek döngü $n$, formül $O(1)$.
- Ters çevirme: `i` ile `n-i+1` swap, döngü $\lfloor n/2 \rfloor$'ye kadar.
- Palindrom kontrolü: A yöntemi (kopya + karşılaştırma) $n/2 + n$; B yöntemi (`while` ile uçlardan karşılaştırma) $n/2$.
- n basamaklı palindromları üretmek $10^{\lfloor n/2 \rfloor}$; aramak $10^{n-1}$.
- n basamaklı palindrom adedi $9 \times 10^{\lfloor (n-1)/2 \rfloor}$.
- Bir sayının üssü ileride $\log_2 n$ işlemle de hesaplanabilecek.

## Detaylı Açıklamalar

Dersin ortak fikri, bir problemi önce en doğrudan biçimde çözmek, sonra bu çözümün kaç işlem yaptığını sayıp problemin içindeki yapıyı kullanarak işlem sayısını azaltmaktır. Swap probleminde bu zaman yerine bellekten kazanç biçiminde görüldü: `a = a + b` işleminden sonra `a`, `b` kadar artmıştır ve `b` hâlâ elde olduğu için `a`'nın eski değerine geri dönülebilir. `b = a - b` ile `b`'ye `a`'nın ilk değeri, `a = a - b` ile `a`'ya `b`'nin ilk değeri yazılır. Bu yöntem ek bir değişken gerektirmez ama ek aritmetik işlemler yapar.

Pisagor üçlüsü probleminde kaba çözüm, üç değişkenin 1-1000 aralığındaki bütün birleşimlerini dener. Toplam koşulu bir denklem olduğu için üçüncü değişken serbest değildir: `k = 1000 - i - j` ile doğrudan hesaplanır. Böylece bir döngü ortadan kalkar ve sorguda yalnız Pisagor koşulu kalır. Bu tür bir değişiklik, n'li genel problemde karmaşıklığı $n^3$'ten $n^2$'ye düşürür.

Sayı üçgeni probleminde iç içe döngü her satırda satır numarası kadar işlem yapar; toplam işlem $1 + 2 + \dots + n \approx n^2/2$'dir. Satır sonlarının o satıra kadarki toplam eleman sayısı olduğu fark edilince sonuç $n(n+1)/2$ formülüyle tek adımda bulunur. Hoca bunu, n'e bağlı bir toplamı sabit sayıda işleme indirgeyen ve önceki haftada anlatılan toplama hikâyesine benzetti <!-- BELİRSİZ: altyazıda "Galsuk" geçiyor; büyük olasılıkla Gauss'un 1'den n'e toplam hikâyesi kastediliyor -->.

Diziyi ters çevirmede ana tuzak döngü sınırıdır. `i` ile `n-i+1` yer değiştirildiğinde, döngü n'e kadar giderse ikinci yarıda aynı çiftler yeniden yer değiştirir ve dizi başlangıç haline döner. Doğru sınır $\lfloor n/2 \rfloor$'dir. Aynı yapı palindrom kontrolünde swap yerine karşılaştırma yapılarak kullanılır; kaç adım gidileceği önceden bilinmediği için (ilk eşitsizlikte durulur) `while` döngüsü seçilir.

Palindrom sayılarda önemli fikir "aramak yerine üretmek"tir. 6 basamaklı bir palindromun ilk üç basamağı son üç basamağını belirler; bu yüzden yalnız 100-999 arasındaki sayılar dolaşılır ve her biri aynalanarak palindrom oluşturulur. Adet sorusu ise tablodan genelleştirilir: iki basamak eklendikçe ortaya 10 seçenek gelir, adet 10 kat artar. Bu formülün maliyeti üs alma işleminin maliyetidir; döngüyle yaklaşık $(k-1)/2$ çarpma yapılır.

Ders sonunda verilen iki problem öğrencilerin kendi başına çalışması içindir; çözümleri derste verilmedi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
