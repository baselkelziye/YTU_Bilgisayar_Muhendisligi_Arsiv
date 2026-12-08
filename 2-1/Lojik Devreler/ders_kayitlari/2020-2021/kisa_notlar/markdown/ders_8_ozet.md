# Ders 8 Çalışma Özeti: Kod Çözücü, Kodlayıcı, ALU, Yedi Parçalı Gösterge, Üç Durumlu Tamponlar ve Maliyet

## Genel Konular

- MUX ve DEMUX tekrarı
  - $2^n \times 1$ MUX: $2^n$ veri girişi ($I_0 \dots I_{2^n-1}$), $n$ seçim ucu, tek çıkış. Seçim uçlarında hangi bitin düşük anlamlı (LSB) olduğu belli olmalıdır.
  - $1 \times 2^n$ DEMUX: tek giriş, $n$ seçim ucu, $2^n$ çıkış (örneğin 8 çıkışı seçmek için 3 seçim ucu).
- 2x1 MUX'larla yarı toplayıcı
  - Üç adet 2x1 MUX ile, girişlere $x$, $y$, sabit 0 ve sabit 1 bağlanarak toplam ve elde çıkışları elde edilir.
  - Çözüm tek değildir; MUX ile yapmak kapılara göre maliyetlidir ama işlevsel olarak mümkündür.
- Kod çözücü (decoder)
  - $n$ bitlik girişi çözer ve $2^n$ çıkıştan yalnız birini aktif yapar ($n \times 2^n$ decoder). Seçim ucu yoktur.
  - Normal çıkışlı türde aktif çıkış 1, diğerleri 0'dır. Tümleyen çıkışlı türde aktif çıkış 0, diğerleri 1'dir.
  - Tam toplayıcı, 3x8 decoder ve iki adet 4 girişli OR kapısıyla kurulur.
- Kodlayıcı (encoder)
  - $2^n$ girişi $n$ bitlik çıkışa kodlar. Derste 4 girişli, 2 çıkışlı ve "Ready" (hazır) çıkışlı öncelikli bir kodlayıcı tablosu kuruldu.
  - Çıkış, 1 olan en anlamlı girişin konumunu verir; hiçbir giriş 1 değilse Ready 0 olur.
- Aritmetik lojik birim (ALU)
  - $n$ bitlik A ve B girişleri, $m$ bitlik işlem kodu, elde girişi ($E_g$), elde çıkışı ($E_{\text{ç}}$) ve $n$ bitlik F çıkışı vardır.
  - Örnek: 4 bitlik, 4 işlemli ALU ($m_1 m_0$ ile toplama, çıkarma, B'nin tümleyeni, A'yı 1 bit sağa öteleme). Bloklar: 4 bit toplayıcı, 4 bit çıkarıcı, 4 bit tümleyici, 4 bit öteleyici ve dört adet 4x1 MUX.
- Yedi parçalı gösterge (7-segment display)
  - a-g olarak adlandırılan yedi LED (bazen nokta için sekizinci LED) vardır. Ortak anotlu ve ortak katotlu olmak üzere iki yapı vardır.
  - BCD girişten ($X_3X_2X_1X_0$) yedi çıkışlı bir kod çevirici tasarlanır; 10-15 girişleri don't care olur. Hazır tümdevre olarak 7447 kullanılır.
- Çıkışların birbirine bağlanması
  - Lojik birimlerin çıkışları, aksi söylenmedikçe birbirine bağlanmaz; bağlanırsa belirsiz (kararsız) durum oluşur.
  - Ortak hat kullanımı için üç durumlu (tri-state) tamponlar ya da açık kolektörlü çıkışlar kullanılır.
- Maliyet faktörü ve karmaşıklık hesabı (Bölüm 8)
  - Sayısal tasarımda en önemli iki ölçüt maliyet ve çalışma hızıdır.
  - Karmaşıklık, eleman karmaşıklığı (component complexity) ve zaman karmaşıklığı (time complexity) olarak ikiye ayrılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hazır bloklarla (MUX, decoder) fonksiyon gerçekleştirme soruları
  - Bu tür sorular mantık kurma becerisini ölçer ve sınavlarda çıkabilir. Önemli olan doğru bağlantı düzenini bulmaktır; farklı doğru çözümler olabilir.
- MUX/DEMUX'ta seçim uçlarının anlamlılık sırası
  - Hangi seçim bitinin LSB olduğu belirtilmezse hangi girişin seçileceği belirsiz kalır.
- Normal ve tümleyen çıkışlı decoder farkı
  - Normal çıkışta 1 aktif, 0 pasiftir. Tümleyen çıkışta (çıkışta yuvarlak/değil işareti) 0 aktif, 1 pasiftir.
- ALU'da tüm bloklar aynı anda çalışır
  - A ve B bütün bloklara gider, hepsi işlem yapar; MUX'lar işlem koduna göre yalnız istenen sonucu çıkışa aktarır.
- Çıkışlar doğrudan birleştirilmez
  - Bir çıkış 1, diğeri 0 üretirse ortak noktada ne olacağı belirsizdir; çözüm üç durumlu tamponlardır.

## Kısa Tekrar Notları

- MUX: $2^n$ giriş, $n$ seçim, 1 çıkış. DEMUX: 1 giriş, $n$ seçim, $2^n$ çıkış.
- 3 adet 2x1 MUX ile yarı toplayıcı: $\bar{y}$ üreten MUX, $S = \bar{x}y + x\bar{y}$ ve $E = xy$.
- Decoder: $n$ giriş, $2^n$ çıkış, her girişte tek çıkış aktif. 3x8 decoder'da 110 girişi $D_6$'yı aktif yapar.
- Tam toplayıcı: $T(E_g,a,b) = \sum(1,2,4,7)$, $E(E_g,a,b) = \sum(3,5,6,7)$; decoder çıkışları OR'lanır.
- Öncelikli kodlayıcı: en anlamlı 1'in konumunu verir; Ready, girişte en az bir 1 olduğunu bildirir.
- ALU işlem kodu: $m$ bit ile $2^m$ işlem seçilir. 4 işlem için 2 bit yeterlidir.
- 1 bit sağa öteleme: 1011 → 0101, dışarı çıkan bit elde çıkışına gider.
- 7 parçalı gösterge: ortak anotta 0 verilen, ortak katotta 1 verilen LED yanar.
- 0 için g dışındaki tüm parçalar, 1 için yalnız b ve c, 8 için tüm parçalar yanar.
- Tri-state tampon: çıkış izni aktifken giriş çıkışa aktarılır, değilse çıkış yüksek empedanstır (hat kopmuş gibi).
- Tasarımda maliyet: tümdevre sayısı, farklı tümdevre türü sayısı, uç sayısı; hız: katman sayısı ve gecikme, en kötü durum.
- Çıkış yüklenme kapasitesi (fan-out): bir çıkışa ancak belli sayıda giriş bağlanabilir.

## Detaylı Açıklamalar

- **2x1 MUX'larla yarı toplayıcı.** Yarı toplayıcının doğruluk tablosu: $xy = 00 \to T{=}0, E{=}0$; $01 \to 1, 0$; $10 \to 1, 0$; $11 \to 0, 1$. Toplam XOR, elde AND'dir. Derste gösterilen çözüm (ekrandan, 00:25:00): birinci MUX'ta $I_0 = 1$, $I_1 = 0$, seçim $= y$ olduğundan çıkışı $\bar{y}$'dir. İkinci MUX'ta $I_0 = y$, $I_1 = \bar{y}$ (birinci MUX'un çıkışı), seçim $= x$ olduğundan çıkış $S = \bar{x}y + x\bar{y} = x \oplus y$ olur. Üçüncü MUX'ta $I_0 = 0$, $I_1 = y$, seçim $= x$ olduğundan çıkış $E = xy$ olur. Hoca dört giriş durumunun hepsini tek tek kontrol etti; sonuç doğruluk tablosuyla aynıdır (python ile doğrulandı).
- **Kod çözücü.** $n = 3$ için girişler $x$ (MSB), $y$, $z$ (LSB), çıkışlar $D_0 \dots D_7$'dir. 000 girişinde yalnız $D_0 = 1$, 110 girişinde yalnız $D_6 = 1$ olur. Tümleyen çıkışlı decoder'da 110 girişinde yalnız $D_6 = 0$, diğerleri 1 olur (ekrandan, 00:35:00). Hangisinin kullanılacağı, çıkışın bağlandığı devrenin aktif seviyesine göre seçilir.
- **Decoder ile tam toplayıcı.** Girişler elde girişi $E_g$ (MSB), $a$, $b$ (LSB) olarak sıralandığında toplam $T = \sum(1,2,4,7)$, elde $E = \sum(3,5,6,7)$ olur. Normal çıkışlı 3x8 decoder her minterm için bir çıkış verdiğinden, $D_1, D_2, D_4, D_7$ bir 4 girişli OR'a, $D_3, D_5, D_6, D_7$ ikinci bir 4 girişli OR'a bağlanır (ekrandan, 00:40:00). <!-- BELİRSİZ: Bu bölümün sözlü anlatımı altyazıda Whisper halüsinasyonu (00:37:58-00:44:08 arası sayı sayma) yüzünden kayıp; devre kareden alındı. -->
- **Öncelikli kodlayıcı.** Derste 4 girişli ($I_3$ MSB, $I_0$ LSB), 2 çıkışlı ($D_1$, $D_2$) ve Ready çıkışlı tablo kuruldu (ekrandan, 01:00:00): 0000 → çıkışlar $\phi\phi$, Ready 0; 0001 → 00, Ready 1; 001φ → 01, Ready 1; 01φφ → 10, Ready 1; 1φφφ → 11, Ready 1. Buradaki φ, o girişin 0 ya da 1 olmasının önemsiz olduğunu gösterir; önemli olan en anlamlı 1'in yeridir. Ready çıkışı, girişte geçerli bir değer olduğunu diğer devrelere haber verir. Hoca bu yapının sayı sistemi dönüşümlerinde en yüksek biti saptamakta kullanıldığını söyledi. <!-- BELİRSİZ: Kodlayıcı anlatımı 00:44:09-00:45:57 arasında altyazıda bozuk; tablo kareden alındı. -->
- **ALU örneği.** 4 bitlik A ($a_3$ MSB) ve B ($b_3$ MSB) girişleri, $E_g$ ve $E_{\text{ç}}$, 4 bitlik $F = f_3f_2f_1f_0$ sonucu ve 2 bitlik $m_1m_0$ işlem kodu vardır (ekrandan, 00:50:00). İşlem tablosu (ekrandan, 01:05:00): 00 → $F = A + B$; 01 → $F = A - B$; 10 → $F = \bar{B}$; 11 → A 1 bit sağa ötelenir. Tümleyici yalnız B'yi, öteleyici yalnız A'yı kullanır; toplayıcı ve çıkarıcı hem A hem B'yi ve $E_g$'yi alır. Öteleyicide $E_g \to f_3$, $a_3 \to f_2$, $a_2 \to f_1$, $a_1 \to f_0$, $a_0 \to E_{\text{ç}}$ bağlantısı yapılabilir. Her bloğun 4 bitlik çıkışı, $m_1m_0$ ile seçilen dört adet 4x1 MUX'a girer ve F oluşur. Elde çıkışı toplayıcı, çıkarıcı ve öteleyiciden gelebilir; derste bunlar bir OR kapısıyla birleştirildi, bir öğrencinin sorusu üzerine elde çıkışını da $m_1m_0$ ile bir MUX'tan seçmenin daha mantıklı olduğu kabul edildi.
- **Yedi parçalı gösterge.** LED, ileri yönde yeterli gerilim olduğunda ışık yayar. Ortak anotlu yapıda tüm LED'lerin anodu +5 V'a bağlıdır ve 0 verilen parça yanar. Ortak katotlu yapıda tüm katotlar toprağa bağlıdır ve 1 verilen parça yanar. Ortak katotlu varsayımla BCD → 7 parça tasarımında 0 için g hariç hepsi, 1 için b ve c, 3 için a, b, g, c, d, 7 için a, b, c, 8 için hepsi, 9 için d ve e hariç hepsi 1 yapılır; 1010-1111 don't care'dir (ekrandan, 01:35:00). a çıkışı için Karnaugh haritasından $a = X_3 + \bar{X_2}\bar{X_0} + X_2X_0 + X_1X_0$ bulundu; $\bar{X_2}\bar{X_0} + X_2X_0$ terimi bir XNOR ile gerçekleştirilebilir. Diğer altı çıkış da aynı yolla tasarlanır. Hazır çözüm olarak 7447 BCD-7 parça sürücüsü dirençlerle göstergeye bağlanır.
- **Tri-state tamponlar ve açık kolektör.** Ortak hatta birden fazla kaynak bağlanacaksa her kaynağın bir seçme (çıkış izni) ucu olur ve aynı anda yalnız biri hatta yazar. Aktif-düşük izinli tamponda izin 0 iken çıkış girişe eşittir, izin 1 iken çıkış yüksek empedanstır (HE). Aktif-yüksek izinli tamponda bunun tersidir (ekrandan, 01:45:00). Yüksek empedans, çıkış ile hat arasına çok büyük bir direnç konmuş, yani tel kopmuş gibi düşünülebilir. İkinci yöntem açık kolektörlü çıkışlardır; ortak hat bir dirençle +5 V'a bağlanır. <!-- BELİRSİZ: açık kolektör anlatımı altyazıda dağınık (01:45:06-01:46:43). -->
- **Maliyet ve karmaşıklık.** Maliyet; tasarım süresi ve üretim maliyetidir, eleman sayısı ve çeşitliliği azaldıkça düşer. Çalışma hızında her katman (değil, MUX, kapı) gecikme ekler, bu yüzden girişten çıkışa geçen süre katman yapısına göre hesaplanır. Eleman karmaşıklığında tümdevre sayısı (her tümdevre ek besleme ve toprak bağlantısı ister), farklı tümdevre türü sayısı ve uç sayısı (uç sayısı fazla tümdevre pahalıdır, bağlantıyı zorlaştırır) önemlidir. Tümdevre en kötü durumda bile beklenen hızı sağlamalıdır. Çıkış uçlarının yüklenme kapasitesi, bir çıkışa en fazla kaç giriş bağlanabileceğini belirtir. Algoritma analizindeki gibi büyük O gösterimi kullanılır; örneğin $O(n^2)$ karmaşıklıkta bit sayısı arttıkça gereksinim karesel artar.
  - **Ders sonrası not:** Hoca $O(n^2)$ örneğinde 8 bit için 64, 16 bit için 65536 dedi. $n^2$ için 16 bitte sonuç $16^2 = 256$'dır; 65536 ise $2^{16}$'dır ve üstel ($O(2^n)$) büyümeye karşılık gelir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
