# Ders 9 Çalışma Özeti

## Genel Konular

- JK flip-flop ile senkron ardışıl devre sentezi (havuz platformu örneği)
  - Problem: Bir atlama platformu en çok 3 kişi taşıyabiliyor. Dördüncü kişi çıkınca platform eğilip herkesi havuza döküyor, sonra eski hâline dönüyor (ekrandan, 00:10:00).
  - Giriş $P$: $P=0$ ise platformdaki kişi sayısı değişmiyor, $P=1$ ise platforma bir kişi daha çıkıyor.
  - Çıkış $F$: $F=0$ platform normal konumda, $F=1$ platform düşme konumunda.
  - Dört durum var (platformda 0, 1, 2, 3 kişi), bu yüzden iki flip-flop ($Q_1$, $Q_0$) yeterli.
  - Durum diyagramında oklar "giriş/çıkış" ($P/F$) biçiminde etiketlenir. $3$ durumundan $1/1$ ile $0$ durumuna dönülür, diğer bütün geçişlerde $F=0$ (ekrandan, 00:15:00).
  - Durum tablosu, JK uyarma tablosu, Karnaugh haritaları ve devre çizimiyle tasarım tamamlanır. Sonuç: $J_1=K_1=Q_0P$, $J_0=K_0=P$, $F=Q_1Q_0P$ (ekrandan, 00:30:00).
- Saklayıcılar (register)
  - Flip-floplar ve tutucular bir bitlik temel bellek birimleridir. Yan yana konunca saklayıcı, sayıcı ve bellek elemanları oluşur.
  - Saklayıcı n bitlik veriyi tutar. Öteleme, sıfırlama ve birleme dışında işlem yapmaz. Aritmetik ve mantıksal işlemlerin işlenenlerini ve sonuçlarını tutmak için kullanılır.
  - 4 bitlik saklayıcı: dört D flip-flop, ortak saat, ortak sıfırlama (reset) ucu, paralel giriş ve paralel çıkış.
  - Ötelemeli saklayıcı (shift register): flip-floplar seri bağlanır, veri her saat çevriminde bir hücre kayar. Sağa ya da sola öteleme yapılabilir. Dışarı çıkan bit halka yapısında başa döner, değilse boşalan yere 0 girer.
  - Giriş/çıkış türlerine göre PIPO, SIPO, SISO, PISO saklayıcılar ve bunlardan birine programlanabilen evrensel saklayıcılar.
- Sayıcılar (counter)
  - Her saat çevriminde tuttuğu değeri belirli bir sırayla değiştiren saklayıcılardır. Girişe değil içindeki değere göre çalışır.
  - Sınıflandırma: bit sayısı, sayma modu (yukarı, aşağı, özel), tek modlu/çok modlu, durum sayısı (modulo), geçişlerin zamanlaması (senkron/asenkron).
  - Bilinen türler: ikili sayıcı, ondalık sayıcı (0000–1001), Gray kod sayıcı, halka sayıcı, modulo-N sayıcı, ripple (asenkron) sayıcı.
  - Örnek: paralel yüklemeli 4 bitlik modulo-16 sayıcıyla 3–14 arası sayan devre (ekrandan, 00:55:00).
- Bellekler
  - RAM (rastgele erişimli bellek), ROM (yalnız okunur), PROM, EPROM, EEPROM ve içerikle adreslenen bellek (CAM).
  - $2^k \times n$ bellek: $2^k$ göz (oda), her gözde n bit. k adres hattı, Oku/$\overline{\text{Yaz}}$ ucu, n bitlik veri girişi/çıkışı.
  - Statik RAM (flip-flop/tutucu) ve dinamik RAM (kapasitör + transistör, tazeleme gerekir).
  - RAM iç yapısı: saklama hücreleri, adres kod çözücüsü, denetim birimi (Oku/Yaz, giriş/çıkış, etkinleştirme).
  - Programlanabilir ardışıl devreler: flip-floplar ve programlanabilir kombinezonsal yapıların birlikte bulunduğu genel amaçlı devreler.

## Hocanın Özellikle Vurguladığı Kısımlar

- Durum sayısını doğru belirlemek
  - Sentez problemlerinde önce durum diyagramı doğru kurulmalıdır. Durum sayısı flip-flop sayısını belirler (4 durum için 2 flip-flop).
  - Her düğümden, girişin bütün kombinasyonları için bir ok çıkmalıdır (tek girişte 0 ve 1; iki girişte 00, 01, 10, 11).
- Uyarma tablosunda doğru yere bakmak
  - JK doldururken her flip-flop için şimdiki durum ($y$) ile bir sonraki durum ($Y$) ikilisine bakılır: $0\to0$: $0\phi$, $0\to1$: $1\phi$, $1\to0$: $\phi1$, $1\to1$: $\phi0$.
- Karnaugh haritasında $\phi$ (önemsiz) değerleri
  - $\phi$'ler istenirse 1, istenirse 0 alınır. Amaç en büyük komşuluğu kurmaktır. İşe yaramayan $\phi$'ler 0 alınır, yoksa fazladan terim gerekir.
  - $\phi$'lerin hepsini 0 ya da hepsini 1 almak konunun özünü kaçırmaktır.
- Çıkış fonksiyonunu unutmamak
  - $F$ için ayrı Karnaugh haritası kurulur. $F$ sütununda $\phi$ yoktur, tek bir 1 olduğu için $F=Q_1Q_0P$ olur.
- Negatif sayının ikili gösterimi
  - Önce sayının mutlak değeri ikili yazılır, tümleyeni alınıp 1 eklenir (ikiye tümleyen). Hoca bunun temel ama kolayca atlanan bir adım olduğunu vurguladı.

## Kısa Tekrar Notları

- Platform örneği: 4 durum, 2 JK flip-flop; $J_1=K_1=Q_0P$, $J_0=K_0=P$, $F=Q_1Q_0P$.
- JK uyarma tablosu: $00\to0\phi$, $01\to1\phi$, $10\to\phi1$, $11\to\phi0$.
- Saklayıcı = yan yana flip-floplar + ortak saat. Yalnız saklama, öteleme, sıfırlama, birleme.
- Ötelemeli saklayıcı: flip-floplar seri bağlı. 4 bit veri 4 saat çevriminde yüklenir.
- PIPO, SIPO, SISO, PISO; evrensel saklayıcı dördüne de programlanabilir.
- Ondalık sayıcı 0000–1001; Gray kod sayıcıda her adımda tek bit değişir (0000, 0001, 0011, 0010 ...); n bitlik halka sayıcıda n durum vardır.
- Modulo-N sayıcı 0 ile N−1 arasında sayar.
- 3–14 arası sayıcı: 14 (1110) görülünce $Q_3Q_2Q_1\overline{Q_0}$ VE kapısı "yükle" ucunu tetikler, girişlerdeki 0011 yüklenir.
- $2^k\times n$ bellek: k adres biti, n veri biti. $2^{10}=1024=1\text{K}$, $2^{20}=1\,048\,576=1\text{M}$.
- Oku/$\overline{\text{Yaz}}$: 1 okuma, 0 yazma (üst çizgi sıfırda etkin demektir).
- SRAM: flip-flop, pahalı, tazeleme yok. DRAM: kapasitör + transistör, ucuz, tazeleme gerekir; PC'lerde DRAM kullanılır.
- ROM: bir kez yazılır, okunur. PROM: kullanıcı bir kez programlar. EPROM: morötesi ışıkla silinir. EEPROM: elektrikle silinir.
- CAM: adres yerine verinin bir kısmı (etiket, tag) verilerek erişilir.

## Detaylı Açıklamalar

- **Platform probleminin çözümü.** Durumlar platformdaki kişi sayısıdır ve $Q_1Q_0$ ile kodlanır: $00$ (0 kişi), $01$ (1 kişi), $10$ (2 kişi), $11$ (3 kişi). $P=0$ iken her durum kendinde kalır ($0/0$ döngüleri). $P=1$ iken bir sonraki duruma geçilir. $11$ durumunda $P=1$ gelirse platform eğilir ($F=1$) ve $00$ durumuna dönülür. Durum tablosunda girişler $Q_1Q_0P$ sırasıyla $000$'dan $111$'e yazılır. Bir sonraki durum ve çıkış sütunları şöyledir (ekrandan, 00:25:00):

  ```text
  Q1 Q0 P | Q1+ Q0+ | F | J1 K1 | J0 K0
   0  0 0 |  0   0  | 0 | 0  φ  | 0  φ
   0  0 1 |  0   1  | 0 | 0  φ  | 1  φ
   0  1 0 |  0   1  | 0 | 0  φ  | φ  0
   0  1 1 |  1   0  | 0 | 1  φ  | φ  1
   1  0 0 |  1   0  | 0 | φ  0  | 0  φ
   1  0 1 |  1   1  | 0 | φ  0  | 1  φ
   1  1 0 |  1   1  | 0 | φ  0  | φ  0
   1  1 1 |  0   0  | 1 | φ  1  | φ  1
  ```

  $J_1$ haritasında tek 1 ($Q_1Q_0P=011$) ve $Q_1=1$ sütunlarındaki $\phi$'ler kullanılarak $J_1=Q_0P$ bulunur. $K_1$ haritasında tek 1 ($111$) ve $Q_1=0$ sütunlarındaki $\phi$'lerle $K_1=PQ_0$ çıkar. $J_0$ ile $K_0$ derste çıkarılmadı, sonuç olarak $J_0=K_0=P$ verildi. Devrede iki JK flip-flopun saati ortaktır. $Q_0$ ve $P$ bir VE kapısıyla $J_1$ ve $K_1$'e, $P$ doğrudan $J_0$ ve $K_0$'a bağlanır. $F$ için $Q_1$, $Q_0$ ve $P$ üç girişli bir VE kapısına verilir.

- **Saklayıcılar ve öteleme.** Paralel yüklemeli saklayıcıda her flip-flopun girişine ayrı bir bit verilir ve çıkışlar aynı anda okunur. Ötelemeli saklayıcıda bir flip-flopun çıkışı bir sonrakinin girişine bağlanır. Hoca 1011 bilgisinin 4 saat çevriminde bitler birer hücre kayarak saklayıcıya yerleştiğini adım adım gösterdi. Örneğin bir saklayıcıya "sağa bir birim ötele" komutu verildiğinde en sağdaki bit dışarı çıkar, diğerleri bir sağa kayar, en sola halka yapısındaysa çıkan bit, değilse 0 girer.

- **Paralel yüklemeli sayıcıyla 3–14 arası sayma.** 4 bitlik ikili (modulo-16) sayıcının paralel girişlerine $G_3G_2G_1G_0=0011$ bağlanır. Çıkışta $1110$ (14) görüldüğünde 1 veren tetik fonksiyonu $Q_3Q_2Q_1\overline{Q_0}$'dır. Karnaugh haritasında tek bir 1 olduğundan bu, dört girişli bir VE kapısıyla (bir girişinde DEĞİL kapısı olan) gerçeklenir. VE çıkışı sayıcının "yükle" ucuna bağlanır. Böylece sayıcı 14'ten 15'e geçmek yerine 3'ü yükler (ekrandan, 00:55:00).

- **Bellek boyutu.** Bellek, saklayıcıların üst üste konmasıyla düşünülebilir. 8 adresli (000–111) ve her gözü 8 bit olan bellek $8\times8$'dir. Aynı 8 göz 2 bitlik olsaydı $8\times2$ olurdu. $1\text{M}\times8$ bir bellek $2^{20}$ gözlü ve gözü 8 bitliktir.

- **RAM yapısı.** En küçük eleman hücredir: giriş, çıkış, seçme (etkinleştirme) ve Oku/Yaz uçları vardır. $2^k\times n$ bellekte her satırda n hücre bulunur. k bitlik adres bir kod çözücüye verilir. Kod çözücünün $2^k$ çıkışından yalnız biri etkin olur ve o satır seçilir. Denetim birimine Oku/Yaz, n bitlik veri giriş/çıkışı ve etkinleştirme bilgisi verilir (ekrandan, 01:10:00). ROM'un en temel hâlinde Oku/Yaz ucu olmayabilir, yalnız adres verilip veri okunur. Programlanabilir türlerde Oku/Yaz ucu ve iki yönlü veri hatları eklenir (ekrandan, 01:15:00).

- **İçerikle adreslenen bellek (CAM, asosyatif bellek).** Standart bellekte bir veriyi bulmak için adresini bilmek gerekir, bilinmiyorsa gözler tek tek aranır. CAM'de verinin bir kısmı etiket (tag) olarak adres gibi verilir. Maskeleme ile olası gözler bulunur ve "bulundu/bulunamadı" bilgisi döner. Okuma ve yazma için kullanılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
