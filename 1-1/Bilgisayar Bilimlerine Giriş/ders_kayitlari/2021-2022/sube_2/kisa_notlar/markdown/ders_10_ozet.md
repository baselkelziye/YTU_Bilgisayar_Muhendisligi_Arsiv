# Ders 10 Çalışma Özeti

## Genel Konular

- Oturumun yapısı
  - Bu kayıt bir uygulama (problem çözümü) oturumudur. Beş soru için akış diyagramı birlikte çizildi. Her soruda önce öğrencilere birkaç dakika süre verildi, sonra çözüm draw.io (diagrams.net) üzerinde adım adım kuruldu. Kısa ara hesaplar ve değişken izlemeleri Paint üzerinde gösterildi.
  - Kullanılan simgeler: başlangıç/bitiş (Start/Stop) için oval, kullanıcıya mesaj ya da çıktı için belge simgesi, kullanıcıdan girdi almak için sol üst köşesi kesik dikdörtgen, işlem için dikdörtgen (process), karar için altıgen biçimli if bloğu. Karar bloğunun iki kolu True (T) ve False (F) diye etiketlenir (ekrandan, 00:45:00).
- Soru 1: Kenarları verilen üçgenin tipini bulma
  - Kullanıcıdan `a, b, c` kenarları alınır. Önce `a = b` sorulur.
    - True kolunda `a = c` sorulur: True ise "Eşkenar üçgen", False ise "İkizkenar üçgen".
    - False kolunda `a = c` sorulur: True ise "İkizkenar üçgen"; False ise `b = c` sorulur: True ise "İkizkenar üçgen", False ise "Çeşitkenar üçgen" (ekrandan, 00:45:00 ve 00:50:00).
  - Aynı kontroller tek bir if içinde AND/OR ile de yazılabilir.
  - Girilen üç kenarın gerçekten üçgen oluşturup oluşturmadığı bu örnekte kontrol edilmedi; gerçek bir uygulamada önce bu tür hatalar kontrol edilmelidir.
- Soru 2: Kütüphanede gecikme cezası
  - Tarife: ilk 10 gün için günlük 40 kuruş, 11-20. günler için 60 kuruş, 20 günden fazlası için 80 kuruş (ekrandan, 00:55:00). Girdi: geciken gün sayısı `N`.
  - Çözüm iki if ile kuruldu: `N <= 10` ise `ceza = N * 0.4`; değilse `N <= 20` ise `ceza = 10 * 0.4 + (N - 10) * 0.6`; değilse `ceza = 10 * 0.4 + 10 * 0.6 + (N - 20) * 0.8`. Sonunda `'CEZA:', ceza` yazdırılır (ekrandan, 01:15:00).
  - Örnek: 23 gün için $10 \cdot 0.4 + 10 \cdot 0.6 + 3 \cdot 0.8 = 12.4$ TL; 5 gün için $5 \cdot 0.4 = 2$ TL; 15 gün için $4 + 5 \cdot 0.6 = 7$ TL.
- Soru 3: Üç sayıyı artan sırada sıralama (döngü ve dizi kullanmadan)
  - Yöntem: değiş tokuş (swapping). `a >= b` ise a ile b'nin içerikleri değiştirilir; sonra `b >= c` ise b ile c değiştirilir; sonra yeniden `a >= b` ise a ile b değiştirilir. Sonunda `a,'<=',b,'<=',c` yazdırılır (ekrandan, 01:30:00).
  - Değiş tokuş için geçici değişken gerekir: `temp = a`, `a = b`, `b = temp`. Yalnız `a = b; b = a` yazılırsa a'nın ilk değeri kaybolur, ikisi de aynı değeri alır.
  - İzleme (3, 2, 1): ilk swap sonrası 2, 3, 1; ikinci swap sonrası 2, 1, 3; üçüncü swap sonrası 1, 2, 3.
- Soru 4: En fazla 3 basamaklı sekizlik bir sayıyı onluğa çevirme
  - Kullanıcıdan tek bir `N` girdisi alınır (1, 12 ya da 123 gibi); basamak sayısı kullanıcıya sorulmaz, if bloklarıyla belirlenir.
  - Basamaklar `r = N % 10` ile ayrılır, `N = N / 10` (tam sayı bölmesi) ile sayı kısaltılır. Toplam `tb` önce 0 yapılır ve her basamakta `tb = tb + r * 8^k` ile biriktirilir ($8^0 = 1$, $8^1 = 8$, $8^2 = 64$). Her adımdan sonra `N > 0` sorulur; 0 ise basamaklar bitmiştir (ekrandan, 01:50:00).
  - Örnek: $(123)_8 = 3 \cdot 1 + 2 \cdot 8 + 1 \cdot 64 = 83$.
- Soru 5: Artık yıl
  - Kural: 4'ün katı olan yıllar artık yıldır; ancak 100'ün katı olan yıllardan yalnız 400'e kalansız bölünenler artık yıldır. Örnek: 1200, 1600, 2000 artık yıl; 1700, 1800, 1900 değil (ekrandan, 02:05:00).
  - Akış: `(N % 4) = 0` False ise artık yıl değildir. True ise `(N % 100) ≠ 0` sorulur: True ise "Artık yıl"; False ise `(N % 400) = 0` sorulur: True ise "Artık yıl", False ise "Artık yıl değildir" (ekrandan, 02:00:00 ve 02:15:00).
    <!-- BELİRSİZ: Derste diyagram birkaç kez değiştirildi; 02:15:00 karesinde en üstteki karar geçici olarak "(N % 400) = 0" görünüyor. Burada sözlü olarak doğrulanan son yapı verildi; ilk karar 4'e bölünmeyi denetler. -->

## Hocanın Özellikle Vurguladığı Kısımlar

- Tam sayı bölmesi
  - Akış diyagramında (ve C'de) tam sayı bölü tam sayı her zaman tam sayıdır: `7 / 2 = 3`, 3.5 değil. Sınavda buna dikkat edilmeli. Ondalıklı sonuç istenirse bölen `10.0` gibi ondalıklı yazılır ya da değişken tipi float/double yapılır.
- Değişkeni değiştirince eski değer kaybolur
  - Bir değişkene yeni değer atandıktan sonra eski değeri yeniden kullanılamaz. Swapping'de geçici değişken bu yüzden gerekir; ceza sorusunda da `N` değiştirilirse sonraki adımlarda doğru gün sayısı kaybedilebilir.
- Toplamı biriktiren değişken başta sıfırlanmalı
  - `tb = tb + ...` biçimindeki bir atamada `tb` sağ tarafta kullanıldığı için önceden bir değeri olmalıdır; bu yüzden en başta `tb = 0` yapılır. Her adımda `tb`'ye eklenmezse önceki basamakların katkısı kaybolur.
- Akış diyagramında tanımlama bloğu kullanılmaz
  - Değişken tanımlama bloğu programlama diline bağlıdır (C'de başta tanımlanır, Python'da gerekmez). Bu derste değişkenin ilk kullanıldığı yerde tanımlanmış sayıldığı kabul edilir.
- Mesaj ve çıktı yazımı
  - Ekrana sabit bir metin yazdırmak için metin tırnak (ya da kesme) içine alınır; tırnaksız yazılan ad değişken olarak algılanır. Kullanıcıya ne gireceğini söyleyen mesajlar ihmal edilmemeli.
- Simgelere dikkat
  - Girdi simgesinin kesik köşesi solda olmalıdır; sınavda derste öğrenilen simgeler kullanılmalıdır. Karar bloğunun True ve False kolları mutlaka etiketlenmelidir.
- Algoritmayı deneyerek doğrulama
  - Bir algoritmanın doğru olup olmadığı farklı girdilerle (ceza için 3, 5, 15, 25 gibi) izlenerek kontrol edilir.

## Kısa Tekrar Notları

- Üçgen tipi: `a = b`, `a = c`, `b = c` karşılaştırmalarıyla eşkenar, ikizkenar, çeşitkenar ayrılır.
- Kademeli ceza: önce alt sınır (`N <= 10`), sonra `N <= 20` sorulur; böylece iki if üç aralığı ayırır.
- Swapping: `temp = a; a = b; b = temp`.
- Üç sayıyı sıralamak için üç karşılaştırma yeterlidir: (a, b), (b, c), yeniden (a, b).
- Basamak ayırma: `r = N % 10`, `N = N / 10`; `N > 0` iken devam.
- Sekizlikten onluğa: $(d_2 d_1 d_0)_8 = d_0 \cdot 1 + d_1 \cdot 8 + d_2 \cdot 64$.
- Artık yıl: 4'e bölünür ve (100'e bölünmez ya da 400'e bölünür).
- Tam sayı bölmesi: `7 / 2 = 3`.
- Biriktirici değişken başta 0'lanır.

## Detaylı Açıklamalar

- Üçgen sorusunda kontrol sırası, eşkenar durumunu ancak ilk karşılaştırmanın True kolunda bırakır. `a = b` değilse eşkenar olasılığı kalmamıştır; bu kolda yalnız ikizkenar ve çeşitkenar ayrılır. Üç karşılaştırmanın hepsi False ise üçgen çeşitkenardır. Tek bir if içinde `a = b AND a = c` gibi bileşik koşullar da kullanılabilir. Açılara göre sınıflandırma (dar, dik, geniş açılı) istenseydi Pisagor bağıntısı $a^2 = b^2 + c^2$ kullanılabilirdi; bu, öğrencilere kendi denemeleri için bırakıldı.
- Ceza sorusunda bir öğrencinin ilk çözümü `N`'den doğrudan 20 çıkarıyordu; 5 gün gibi küçük bir girdi için bu negatif sonuç verir. Bu nedenle aralıkları ayıran if blokları şarttır. İkinci if yalnız ilk if'in False kolunda yer aldığı için, `N <= 20` True olduğunda sayının 11-20 aralığında olduğu bilinir; False kolu ise 20'den büyük durumdur. Koşul `N > 20` biçiminde de sorulabilir; o zaman True ve False kollarının yeri değişir.
- Sıralama sorusunda amaç ek değişken kullanmadan `a`'da en küçük, `b`'de ortanca, `c`'de en büyük değeri toplamaktır. İkinci karşılaştırmayı yalnız ilk if'in False koluna koymak yetmez; çünkü True kolundan gelindiğinde de b ile c'nin karşılaştırılması gerekir. Bu yüzden kollar birleştirilip karşılaştırma her iki durumda da yapılır. b ile c değiştirildiğinde a ile b'nin sırası yeniden bozulabileceği için son bir (a, b) karşılaştırması gerekir. Yalnız en büyüğü bulup `max` değişkenine atmak soruyu çözmez; üç sayının tamamı sıralı yazdırılmalıdır.
- Sekizlik sayı sorusunda kullanıcının sayıyı sekizlik tabanda girdiği varsayılır; girilen rakamlar onluk sayı gibi `% 10` ve `/ 10` ile ayrılır, ama basamak değerleri 8'in kuvvetleriyle çarpılır. 123 örneğinde: `123 % 10 = 3`, `123 / 10 = 12`; `12 % 10 = 2`, `12 / 10 = 1`; `1 % 10 = 1`, `1 / 10 = 0`. Böylece $3 + 16 + 64 = 83$ bulunur. Tek basamaklı bir girdi (örneğin 3) için ilk bölmeden sonra `N = 0` olur ve `N > 0` False koluyla doğrudan sonuca gidilir.
- Artık yıl sorusunda karar sırası önemlidir. 12 gibi küçük bir yıl 4'e bölünür ve 100'e bölünmez, bu yüzden "100'e bölünmüyor mu" sorusunun True kolundan artık yıl olarak çıkar. 1200 ve 1700 her ikisi de 100'e bölünür; ayrım ancak üçüncü karar olan 400'e bölünebilmeyle yapılır. Derste "eşit değildir" işareti çizim aracında bulunamadığı için `=` işaretinin üzerine çizgi konarak gösterildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
