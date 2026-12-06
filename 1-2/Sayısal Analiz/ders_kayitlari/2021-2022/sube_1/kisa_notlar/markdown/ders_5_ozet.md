# Ders 5 Çalışma Özeti

## Genel Konular

- Bu derste yeni konu işlenmedi. Kaydın tamamı dönem projesi gösterimlerinden oluşuyor.
  - Projede on yöntem vardı: ikiye bölme (bisection), regula falsi, Newton-Raphson, $n\times n$ matrisin tersi, Gauss eliminasyonu, Gauss-Seidel, sayısal türev, Simpson, trapez ve Gregory-Newton enterpolasyonu (ekrandan, 00:20:00 ve 02:05:00).
  - Hoca her programa kendi girdisini verdi ve sonucu önceden bildiği değerle karşılaştırdı. Aşağıdaki girdiler kendi kodunuzu sınamak için kullanılabilir.
- Kök bulma
  - $f(x)=x^3+x^2-9x-9=(x+1)(x-3)(x+3)$ polinomunun kökleri $-3$, $-1$, $3$'tür. Newton-Raphson'da başlangıç $x_0=-5$ (00:09:17), ikiye bölmede $[-4,-2]$ aralığı ve $\varepsilon=0.001$ (00:31:04) verildi; sonuç $-3$.
  - Hoca, verilen aralıkta iki kök olduğunda bazı programların sorun yaşadığını söyledi (00:08:04). $[-5,0]$ aralığında hem $-3$ hem $-1$ vardır ve $f(-5)=-64$, $f(0)=-9$ aynı işaretlidir.
  - $x^2-4x-5$ (kökler $5$ ve $-1$): $[4,7]$ ve $[2,6]$ aralıklarında kök $5$ bulundu (00:57:03, 01:24:38). $[-5,-2]$ aralığında kök yoktur, program bunu doğru söyledi (01:03:40).
- Matrisin tersi
  - Sınama matrisi $A=\begin{bmatrix}1&2&3\\4&5&6\\7&2&9\end{bmatrix}$, $\det A=-36$. Hoca sonucun $-0.92$, $0.083$, $0.75$, $0.17$ gibi elemanlarına baktı (00:02:59, 01:11:04).
  - $4\times4$ matris $B=\begin{bmatrix}1&3&5&9\\1&3&1&7\\4&3&9&7\\5&2&0&9\end{bmatrix}$ tekil değildir ($\det B=-376$), ama satır değiştirmeyen programlarda sıfıra bölmeye yol açtı (01:08:50-01:09:40, 02:05:49).
- Lineer denklem sistemleri
  - Gauss eliminasyonu: $5x-2y+3z=-1$, $-3x+9y+z=2$, $2x-y-7z=3$; çözüm $x\approx0.186$, $y\approx0.331$, $z\approx-0.423$ (00:12:35).
  - $2x+5y=16$, $3x+y=11$; çözüm $x=3$, $y=2$ (00:52:24, 01:35:36).
  - $x+y+z=25$, $5x+3y+2z=0$, $y-z=6$; çözüm $x=-26.2$, $y=28.6$, $z=22.6$ (Python ile kontrol edildi; 01:56:12).
- Sayısal türev
  - $3x^2-2x-1$, $x=1$, $h=0.25$, merkezi fark: $4$ (ekrandan, 00:05:00).
  - $-0.1x^4-0.15x^3-0.5x^2-0.25x+1.2$, $x=1$, $h=0.25$: merkezi fark $-2.134375$ (ekrandan, 00:40:00), ileri fark $\approx-2.52$ (01:59:18).
- Sayısal integral
  - $\int_1^3 (x^2+2x)\,dx = 50/3 \approx 16.67$, $n=6$ (00:07:16).
  - $\int_1^4 (2x^5-3x^2+3)\,dx$, $n=6$: trapez $\approx1363$, Simpson $\approx1311$ (00:28:17, 00:29:08, 01:47:39).
  - $\int_1^2 x^2\,dx$, $n=6$, trapez: $\approx2.33$ (00:45:23).
- Gregory-Newton enterpolasyonu
  - Tablo: $x=0,1,\dots,6$ için $f=-4,\,-2,\,14,\,62,\,160,\,326,\,578$. Üçüncü farklar sabit (18) olduğu için polinom üçüncü derecedendir: $f(x)=3x^3-2x^2+x-4$. $f(4)=160$, $f(7)=934$ (02:02:26).
  - Nüfus tablosu: $1891,1901,1911,1921,1931$ yılları için $46,66,81,93,101$; $f(1895)\approx54.85$ (ekrandan, 00:50:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Fark tablosunda farkların sabitlendiği sütun polinomun derecesini verir (00:18:02).
- Gregory-Newton'da $x$ aralıkları sabit olmak zorunda değildir. Formülün basitleştirilmemiş hali kullanılırsa her aralıkta çalışır; artım sabitse $(x-x_0)/h$ dönüşümü yeterlidir (00:21:05, 00:49:42, 01:07:04, 01:15:45).
  - Aralık sabit değilse tek bir $h$ istenemez; ardışık $x$ farkları ilgili yere yazılmalıdır (01:19:45).
  - İstenen $x$ değeri tamsayı olarak okunmamalıdır; $x=3.5$ istenince tamsayıya yuvarlayan program $f(3)=62$ verdi (01:16:50-01:17:04).
- Programlar özel duruma göre yazılmaz (00:26:02). Fonksiyonu kodun içine gömmek kabul edilmez; fonksiyon kullanıcıdan alınmalıdır (01:00:05, 01:04:08).
- İteratif yöntemlerde durma ölçütü olarak sabit iterasyon sayısı yerine ardışık iki kök arasındaki farka bakmak en doğrusudur (00:57:10, 01:49:39).
- Hata payı küçük verilmelidir; $0.1$ "büyük" bulundu, $0.001$ kullanıldı (00:31:22).

## Kısa Tekrar Notları

- Sıfır pivot matrisin tekil olduğu anlamına gelmez; önce satır değiştirilir. Tekillik determinantla kontrol edilir.
- Gauss eliminasyonunda başlangıç değeri gerekmez; başlangıç değeri Jacobi ve Gauss-Seidel gibi iteratif yöntemlerde istenir (00:12:25-00:12:30).
- Gregory-Newton: fark tablosu → sabit sütun → derece; ara değer için $x$ ondalıklı okunmalı.
- Simpson ve trapez sonuçları farklı çıkar; $n=6$ ile $2x^5-3x^2+3$ için trapez yaklaşık $1363.6$, Simpson 1/3 yaklaşık $1311.6$, gerçek değer $1311$.
- Durma ölçütü: $|x_{k+1}-x_k|<\varepsilon$.

## Detaylı Açıklamalar

- **Sıfır pivot ve $4\times4$ matris:** $B$ matrisinde ilk iki satır $1, 3$ ile başlar. İkinci satırdan birinci çıkarılınca $[0,\,0,\,-4,\,-2]$ kalır ve ikinci pivot sıfır olur. Hoca bunu "aynı kolonda aynı değerler vardı, işlem yaparken orada sıfıra bölme çıkıyor" diye açıkladı (01:09:31). Bir öğrenci determinant sıfırsa ters alınamayacağını söyledi (01:26:30), ama bu matrisin determinantı $-376$'dır (Python ile hesaplandı); sorun determinant değil, satır değiştirilmemesidir. Python ile bulunan $B^{-1}$'in ilk satırı yaklaşık $[-0.277,\;0.043,\;0.149,\;0.128]$'dir.
- **Satır mı sütun mu:** Bir programda katsayılar sütun sütun okunuyordu. Hoca $x+y+z=25$, $5x+3y+2z=0$, $y-z=6$ sistemini satır satır verince program devrik matrisi çözdü ve $x_1=-19$, $x_2=8.8$, $x_3=-7.4$ verdi (ekrandan, 01:45:00). Bu değerler ilk denklemi sağlamaz ($-19+8.8-7.4\ne25$). Doğru çözüm $(-26.2,\;28.6,\;22.6)$'dır.
- **Gauss-Seidel:** $x+y+z=25$, $5x+3y+2z=0$, $y-z=6$ sisteminde üçüncü denklemde $x$ yoktur. Bir program bu durumda hata verdi (00:25:44-00:26:02). Hoca böyle özel durumlara göre program yazılmayacağını söyledi.
  - Ders sonrası not: Bu sistem köşegen baskın değildir. Python ile denendiğinde Gauss-Seidel sıfır başlangıçtan ıraksadı. $2x+5y=16$, $3x+y=11$ sistemi de bu sırayla ıraksar; satırlar $3x+y=11$, $2x+5y=16$ biçiminde yer değiştirilince $(3,2)$'ye yakınsar.
- **Gregory-Newton sınaması:** $f(x)=3x^3-2x^2+x-4$ için hoca $f(7)=3\cdot343-2\cdot49+7-4=934$ hesabını yaptı (02:02:26). $x=7$ tablonun dışında kaldığı için bu bir dış değer kestirimidir; hoca sonucun $578$'den büyük çıkması gerektiğini söyledi (01:21:05).
- **İntegralin elle kontrolü:** Bir programın $\int_1^3(x^2+2x)\,dx$ için $21.4$ vermesi üzerine hoca integrali elle hesapladı (00:43:56-00:44:46).
  - Ders sonrası not: Altyazıya göre hoca büyük olasılıkla ikinci terimin alt sınır katkısını $1/2$ aldı ve $103/6$ buldu (altyazı bu kısımda bozuk). Doğrusu $\left[\tfrac{x^3}{3}+x^2\right]_1^3=18-\tfrac43=\tfrac{50}{3}\approx16.67$'dir. Hoca aynı integral için 3/8 Simpson sonucunu da "16 virgül bir şey" olarak bekledi (00:07:46). $21.4$ her iki durumda da yanlıştır.
- **Kod okuma soruları:** Hoca birçok programda formülün hesaplandığı yeri, elemanter satır işlemlerinin yapıldığı yeri ve bitirme koşulunu sordu. Gregory-Newton girişinde $x$ için $99$ girilince veri girişini bitiren bir program (ekrandan, 00:15:00) için hoca bunun ne işe yaradığını sordu; öğrenci $99$'u bitiş işareti olarak kullandığını açıkladı.
- **C'de çarpma işareti:** Bir programda fonksiyon `2x*x*x*x*x` biçiminde yazıldığı için derleyici "invalid suffix x on integer constant" hatası verdi (ekrandan, 01:00:00). C'de katsayı ile değişken arasına `*` konmalıdır: `2*x*x*x*x*x`.
- **Ondalık ayırıcı:** Bir türev programı seçim ekranında girdi almadan çıkıyordu. Öğrenci sonradan sorunun hata payının ondalık virgülle girilmesinden kaynaklandığını buldu (01:38:33). <!-- BELİRSİZ: altyazıda "0 nokta olarak şey yapıyormuş, 0 virgül yerine" deniyor; hatanın tam nedeni ekranda görülmedi. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
