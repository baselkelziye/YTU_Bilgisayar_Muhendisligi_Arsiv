# Ders 1 Çalışma Özeti

## Genel Konular

- Sayısal türevin amacı
  - Sayısal türev birçok hesaplamanın içinde bir ön işlemdir. Örneğin Newton-Raphson yönteminde $x_{t+1} = x_t - \frac{f(x_t)}{f'(x_t)}$ formülü türevi ister.
  - Karmaşık bir fonksiyonun analitik türevini alıp değişkeni yerine koymak zor olabilir. Bunun yerine fonksiyon değerleriyle yaklaşık türev hesaplanır. Fonksiyon sinüs, üstel ya da logaritmik olsun, yalnız değer hesaplamak yeter.
  - Yaklaşım türevin tanımından gelir: $f'(x) = \lim_{h \to 0} \frac{f(x+h) - f(x)}{h}$. $h$ küçük seçilir (genelde 0.01 ya da 0.001) ve kullanıcıdan alınır.
- Geri, ileri ve merkezi farklarla türev (ekrandan, 00:05:00 ve 00:10:00)
  - Geri farklar: $f'(x_i) \approx \frac{f(x_i) - f(x_{i-1})}{x_i - x_{i-1}} = \frac{f(x_i) - f(x_i - h)}{h}$.
  - İleri farklar: $f'(x_i) \approx \frac{f(x_i + h) - f(x_i)}{h}$.
  - Merkezi farklar: $f'(x_i) \approx \frac{f(x_{i+1}) - f(x_{i-1})}{x_{i+1} - x_{i-1}} = \frac{f(x_i + h) - f(x_i - h)}{2h}$.
  - Hangisinin her zaman daha iyi olduğuna dair matematiksel bir kanıt yoktur. Merkezi fark çoğu zaman daha iyi sonuç verir, ama bazı fonksiyonlarda ileri ya da geri fark daha başarılı olabilir.
- Ayrık verinin türevi
  - Bilgisayarda bir sinyal (örneğin ses kaydı) sonlu sayıda örnekten oluşan bir dizidir. Ayrık dizide $h$ en az 1 seçilebilir, bu yüzden türev ardışık elemanların farkıdır.
  - Örnek dizi 4, 3, 7, 18, 6 için farklar −1, 4, 11, −12'dir (ekrandan, 00:10:00).
  - Örüntü örneği 1, 4, 9, 16, 25 ($x^2$): birinci farklar 3, 5, 7, 9 ($\approx 2x + 1$, yani $2x$'e benzer), ikinci farklar sabit 2, üçüncü farklar 0. Ayrık fark gerçek türevle birebir değil, yaklaşık örtüşür.
  - Kural mantıksal bir işlemse (örneğin "karesini al, rakamları ters çevir": 1, 4, 9, 61, 52) fark almak işe yaramaz.
- Yapay zekâdan sezgi örneği (hocanın benzetmesi)
  - Metni sayısal tabloya çevirmenin basit yolu: sözlükteki her kelime için metinde geçiyorsa 1, geçmiyorsa 0 yazmak. Bu yöntem kelimelerin sırasını ve komşuluk ilişkisini kaybettiği için çok başarılı değildir.
  - Hoca, günümüz dil modellerinin bir kelimenin önceki ve sonraki kelimelerle ilişkisine (komşuluğuna) bakmasını, çok noktalı türev fikrine benzetti.
- Taylor serisiyle sayısal türev (ekrandan, 00:25:00)
  - $f(x_i + \Delta x) = f(x_i) + \frac{\Delta x}{1!}f'(x_i) + \frac{\Delta x^2}{2!}f''(x_i) + \frac{\Delta x^3}{3!}f'''(x_i) + \ldots + \frac{\Delta x^n}{n!}f^{(n)}(x_i)$.
  - Seri bir noktada kesilir. Oluşan hata kesme hatasıdır. Kesilen noktadan sonraki hatanın mertebesi, kesilen noktadaki $\Delta x$'in mertebesine eşittir.
  - Taylor serisiyle çok noktalı türev formülleri elde edilir.
- Çok noktalı (üç noktalı) ileri fark formüllerinin türetilmesi (ekrandan, 00:30:00)
  - $f(x_i + h)$ ve $f(x_i + 2h)$ ikinci kuvvete kadar açılır. Birinci denklem $-4$ ile çarpılıp ikinciyle toplanınca $f''$ terimleri yok olur.
  - Sonuç: $f'_i = \frac{1}{2h}\left[-3f_i + 4f_{i+1} - f_{i+2}\right]$.
  - Birinci denklem $-2$ ile çarpılıp toplanınca $f'$ terimleri yok olur ve birinci türev hesaplanmadan ikinci türev bulunur: $f''_i = \frac{1}{h^2}\left[f_i - 2f_{i+1} + f_{i+2}\right]$ (katsayılar ajan tarafından python ile doğrulandı).
  - Geri farklarla $x_i - h$ ve $x_i - 2h$ kullanılır; birinci türev katsayıları $3, -4, 1$ olur: $f'_i = \frac{1}{2h}\left[3f_i - 4f_{i-1} + f_{i-2}\right]$.
  - Merkezi farklarda $x_i + h$ ve $x_i - h$ açılır; yok edilecek terime göre katsayılar seçilir.
- Üçüncü dereceye kadar açılan ileri fark formülleri (ödev, ekrandan, 00:35:00)
  - $f'_i = \frac{1}{6h}\left[-11f_i + 18f_{i+1} - 9f_{i+2} + 2f_{i+3}\right]$
  - $f''_i = \frac{1}{h^2}\left[2f_i - 5f_{i+1} + 4f_{i+2} - f_{i+3}\right]$
  - $f'''_i = \frac{1}{h^3}\left[-f_i + 3f_{i+1} - 3f_{i+2} + f_{i+3}\right]$
  - Katsayıların binom katsayılarına benzemesi (1, −2, 1; 1, −3, 3, −1) ileride sonlu farklar konusunda görülecektir.
- Sayısal integral ve Newton-Cotes formülleri (ekrandan, 01:05:00)
  - Bazı integrallerin hesaplanması zordur, bazılarının kapalı biçimde hesaplanamaz. $\int_a^b f(x)\,dx$'i yaklaşık hesaplama fikirlerinin bütününe sayısal integrasyon denir.
  - Newton-Cotes fikri: $f(x)$ yerine bir polinom $f_n(x) = a_0 + a_1x + \ldots + a_nx^n$ konur ve polinomun integrali alınır: $\int_a^b f(x)\,dx \approx \int_a^b f_n(x)\,dx$. Polinom doğru, parabol ya da kübik olabilir.
- Tek yamuk ve bileşik yamuk (trapez) yöntemi (ekrandan, 01:10:00, 01:20:00)
  - Tek yamuk: $(a, f(a))$ ile $(b, f(b))$ birleştirilir. Alan $A = \frac{(f(a) + f(b))(b - a)}{2}$. Bu, iki noktadan geçen $mx + n$ doğrusunun $a$'dan $b$'ye integraliyle aynıdır.
  - Aralığın ortası $c$ alınıp iki yamuk kullanılırsa ($A_1 + A_2$) hata azalır. Ortadaki $f(c)$ iki formülde de geçer.
  - Aralık $n$ eşit parçaya bölünür: $h = \frac{b - a}{n}$, $y_k = f(x_0 + kh)$. Her parça $S_k = \frac{1}{2}h(y_{k-1} + y_k)$.
  - Toplam: $S = h\left[\frac{y_0 + y_n}{2} + \sum_{k=1}^{n-1} y_k\right]$. Uçlar bir kez, aradaki değerler iki kez sayılır (yarım katsayı yüzünden toplamda tek $h$ ile çarpılır).
- Parabol ve kübik uydurma (Simpson, kısaca)
  - Doğru için iki, parabol için üç, kübik için dört nokta gerekir. Parabol $\alpha x^2 + \beta x + \gamma$ üç noktadan geçirilip integrali alınır (ekrandan, 01:15:00). Simpson 1/3 ve 3/8 kuralları bu fikre dayanır; ayrıntısı sonraki derse kaldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sayısal integralde analitik integral alınmaz
  - Yamuk yöntemi sorusunda her alt aralıkta $\int$ alıp analitik çözmek en sık yapılan hatadır. Amaç analitik hesaplamadan kaçmaktır. Yalnız düğüm noktalarındaki fonksiyon değerleri hesaplanıp formüle konur.
- Çok noktalı türev formülleri ezberlenmez
  - Formül tabloları ders kitabında vardır. Gerekirse katsayılar verilir; önemli olan türetme mantığıdır.
- Hata türü
  - Taylor açılımı belli bir yerde durdurulduğu için sayısal türevin hatası kesme hatasıdır.
- $h$ seçimi
  - $h$ olabildiğince küçük seçilmelidir. Ayrık veride en küçük $h$ 1'dir.
- Dersin özü
  - Hoca, sayısal analizi "karmaşık bir problemi lise matematiğiyle bilgisayara çözdürmek" diye özetledi.

## Kısa Tekrar Notları

- Geri fark: $\frac{f(x_i) - f(x_i - h)}{h}$; ileri fark: $\frac{f(x_i + h) - f(x_i)}{h}$; merkezi fark: $\frac{f(x_i + h) - f(x_i - h)}{2h}$.
- $f(x) = e^x$, $x = 1$, $h = 0.1$: ileri ≈ 2.8588, geri ≈ 2.5868, merkezi ≈ 2.7228, analitik 2.7183 (python ile hesaplandı).
- Üç noktalı ileri fark: $f'_i = \frac{-3f_i + 4f_{i+1} - f_{i+2}}{2h}$, $f''_i = \frac{f_i - 2f_{i+1} + f_{i+2}}{h^2}$.
- Üç noktalı geri fark: $f'_i = \frac{3f_i - 4f_{i-1} + f_{i-2}}{2h}$.
- Ayrık dizinin türevi ardışık farklardır ($h = 1$).
- Bileşik yamuk: $S = h\left[\frac{y_0 + y_n}{2} + \sum_{k=1}^{n-1} y_k\right]$, $h = \frac{b-a}{n}$.
- $\int_0^1 \frac{dx}{1+x^2}$, $n = 4$: $S \approx 0.78279$; gerçek değer $\pi/4 \approx 0.78540$; hata ≈ 0.0026. $n = 9$ ile hata ≈ 0.0005.

## Detaylı Açıklamalar

- Sayısal türev neden gerekir?
  - Newton-Raphson gibi yöntemlerde her iterasyonda $f'(x_t)$ gerekir. Fonksiyon karmaşıksa sembolik türev zahmetlidir. Fonksiyonun yalnız değerini hesaplamak ise her zaman kolaydır. Bu yüzden türev, fonksiyonun yakın iki ya da daha fazla noktadaki değerinden yaklaşık hesaplanır.
- $e^x$ örneği (ekrandan, 00:15:00)
  - Soru: $f(x) = e^x$ fonksiyonunun $x = 1$ noktasındaki türevini $h = 0.1$ kullanarak üç yöntemle hesaplayınız.
  - İleri fark $\frac{e^{1.1} - e^{1}}{0.1} \approx 2.8588$, geri fark $\frac{e^{1} - e^{0.9}}{0.1} \approx 2.5868$, merkezi fark $\frac{e^{1.1} - e^{0.9}}{0.2} \approx 2.7228$. Analitik çözüm $e \approx 2.7183$. Hoca ileri farkı yaklaşık 2.86, geri farkı 2.59 diye okudu.
  - Ekrandaki grafikte ileri fark eğrisi analitik eğrinin üstünde, geri fark altında, merkezi fark ise analitik eğriye çok yakın kalıyor.
  - Ders sonrası not: Hoca merkezi farkın analitik çözüme "birebir oturduğunu" söyledi. Python ile hesaplanan merkezi fark 2.7228'dir; analitik değere çok yakındır ama birebir eşit değildir (fark ≈ 0.0045).
- Ayrık dizide türev
  - Sürekli fonksiyonda $x$'ten sonraki değer sonsuz yakındır; dizide ise bir sonraki eleman bir sonraki indistir. Bu yüzden $h = 1$ alınır ve türev $f(x+1) - f(x)$ olur. 1, 4, 9, 16, 25 dizisinin farkları 3, 5, 7, 9'dur; bu $2x + 1$ gibi davranır, ikinci fark 2 sabittir, üçüncü fark 0'dır. Bu, $x^2$'nin türevleri ($2x$, $2$, $0$) ile yaklaşık örtüşür.
- Üç noktalı ileri fark türetmesi (ekrandan, 00:30:00)
  - $f(x_i + h) = f(x_i) + h f'(x_i) + \frac{h^2}{2!}f''(x_i)$ ve $f(x_i + 2h) = f(x_i) + 2h f'(x_i) + \frac{(2h)^2}{2!}f''(x_i)$.
  - Birinci $-4$ ile çarpılır: $-4f(x_i + h) = -4f(x_i) - 4h f'(x_i) - 2h^2 f''(x_i)$. İkinci: $f(x_i + 2h) = f(x_i) + 2h f'(x_i) + 2h^2 f''(x_i)$.
  - Toplanınca $f''$ terimleri gider: $-4f(x_i+h) + f(x_i+2h) = -3f(x_i) - 2h f'(x_i)$, buradan $f'(x_i) = \frac{1}{2h}\left[-3f(x_i) + 4f(x_i + h) - f(x_i + 2h)\right]$.
  - İkinci türev için birinci denklem $-2$ ile çarpılır; $f'$ terimleri gider ve $f(x_i+2h) - 2f(x_i+h) = -f(x_i) + h^2 f''(x_i)$ kalır.
- Yamuk yöntemi örneği (ekrandan, 01:25:00)
  - Soru: $\int_0^1 \frac{1}{1+x^2}\,dx$ integralini $n = 4$ alarak trapez yöntemi ile hesaplayınız.
  - $x_0 = 0$, $x_n = 1$, $h = (1 - 0)/4 = 0.25$.
  - Tablo: $x$ = 0, 0.25, 0.5, 0.75, 1; $f(x)$ = 1, 0.94118, 0.8, 0.64, 0.5.
  - $S = 0.25\left[\frac{1 + 0.5}{2} + 0.94118 + 0.8 + 0.64\right] = 0.25 \cdot 3.13118 \approx 0.78279$.
  - Gerçek değer $\arctan 1 = \pi/4 \approx 0.78540$ (hoca bunu "45 derece, yaklaşık 0.78" diye anlattı). Hoca, $n = 9$ alınırsa hatanın 0.001'den de küçük olacağını söyledi; python ile hata ≈ 0.0005 bulundu.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
