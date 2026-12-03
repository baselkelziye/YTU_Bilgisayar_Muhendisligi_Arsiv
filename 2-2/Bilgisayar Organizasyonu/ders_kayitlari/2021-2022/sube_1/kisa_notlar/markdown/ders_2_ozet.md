# Ders 2 Çalışma Özeti

## Genel Konular

- Ders, bilgisayar organizasyonuna giriş için lojik devrelerin tekrarıdır (slayt dosyası: dijital lojik tekrarı). Anlatım kâğıt üzerinde el çizimi ve slaytlarla yürür.
- Latch ve flip-flop farkının hatırlatılması
  - Latch'te enable ucu seviye tetiklemelidir; enable aktifken girişteki değişim doğrudan çıkışa geçer.
  - Flip-flop kenar tetiklemelidir; yükselen kenardaki giriş değerine göre çıkış üretilir ve bir sonraki yükselen kenara kadar korunur.
- JK flip-flop ile T flip-flop gerçekleme (ekrandan, 00:20:00)
  - JK tanım bağıntısı: $00 \to q$, $01 \to 0$, $10 \to 1$, $11 \to \bar q$. T tanım bağıntısı: $T=0 \to q$, $T=1 \to \bar q$.
  - JK ters tanım bağıntısı ($q \to Q$ geçişi için JK): $0\to0$: $0X$, $0\to1$: $1X$, $1\to0$: $X1$, $1\to1$: $X0$.
  - Tasarım tablosu ve Karnaugh haritasıyla $J = T$, $K = T$ bulunur. Yani dışarıdan gelen T girişi hem J'ye hem K'ya bağlanır. Bu sonuç, önce mantık yürüterek bulunan cevapla doğrulanır.
- Seri toplayıcı tasarımı (ekrandan, 00:30:00 ve 00:40:00)
  - İki sayının bitleri en düşük anlamlı bitten başlayarak her saat darbesinde birer birer ($x_i$, $y_i$) gelir.
  - Dışarıdan iki giriş vardır: $x_i$ ve $y_i$. Elde (carry) dışarıdan gelmez; önceki adımın sonucudur, bu yüzden durum değişkenidir.
  - İki durum yeter: A (önceki işlemden elde yok, kod 0) ve B (elde var, kod 1). Bir flip-flop yeterlidir.
  - Çıkış (toplam biti) hem duruma hem girişlere bağlı olduğu için makine Mealy tipidir.
  - Durum diyagramı: A'da $00/0$, $01/1$, $10/1$ ile A'da kalınır, $11/0$ ile B'ye gidilir. B'de $01/0$, $10/0$, $11/1$ ile B'de kalınır, $00/1$ ile A'ya dönülür.
  - Sonuçlar: $Z = x_i \oplus y_i \oplus q$; JK ile $J = x_i y_i$, $K = \bar x_i \bar y_i$; T ile $T = \bar x_i \bar y_i q + x_i y_i \bar q$.
  - Girişler, saat ucu ortak olan seri kaydırmalı iki yazmaçtan alınır.
- Yazmaçlar (register)
  - Flip-flop 1 bit saklar; $n$ bitlik yazmaç $n$ flip-flop'tan oluşan genelleştirilmiş yapıdır.
  - Paralel yüklemeli yazmaç: her flip-flop'un ayrı veri girişi vardır, ortak saatin yükselen kenarında tüm bitler birlikte yüklenir.
  - JK flip-flop ile paralel yüklemeli yazmaç: JK, D gibi kullanılır ($J = D$, $K = \bar D$).
  - İki 4 bitlik yazmaçtan 8 bitlik yazmaç: yalnız saat uçları ortaklanır.
  - Kaydırmalı (shift) yazmaç: her flip-flop'un çıkışı bir sonrakinin girişine bağlıdır, seri giriş (serial in) en uçtaki flip-flop'a girer. 4 bitlik yazmaca 4 saat darbesinde 4 bit yüklenir.
  - Sağa ve sola kaydırma, hangi ucun en düşük anlamlı bit sayıldığına bağlıdır.
- Paralel yüklemeli kaydırmalı yazmaç (ekrandan, 01:15:00)
  - Girişler: saat, seri giriş, 4 bitlik paralel giriş ve $\overline{\text{Shift}}/\text{Load}$ kontrol ucu.
  - $\overline{S}/L = 1$: paralel yükleme ($Q_3Q_2Q_1Q_0 \leftarrow P_3P_2P_1P_0$). $\overline{S}/L = 0$: sağa kaydırma (seri giriş $Q_3$'e girer, $Q_0$ kaybolur).
  - Kapılarla: $D_3 = \overline{SL}\cdot S_{in} + SL \cdot P_3$; diğer katlarda seri giriş yerine bir üst bitin çıkışı gelir.
  - MUX ile: her kat için bir 2'ye 1 MUX, seçim ucu $\overline{S}/L$; 0 girişine seri giriş (ya da üst bitin çıkışı), 1 girişine paralel giriş bağlanır (ekrandan, 01:30:00).
- Senkron sayıcılar ve keyfi sayıcı
  - 3, 5, 1, 2 sırasıyla sayan keyfi sayıcı (D flip-flop ile): dışarıdan giriş yoktur, geçişi saat sağlar; çıkış yalnız duruma bağlıdır (Moore). 3 bit çıkış, 4 durum için 2 flip-flop.
  - Durum kodları 00, 01, 10, 11 sırayla verilir; $D_1 = q_1 \oplus q_2$, $D_2 = \bar q_2$; çıkışlar (en anlamlıdan) $q_1'q_2$, $q_1 \odot q_2$ (XNOR), $\bar q_1 + \bar q_2$.
  - 1, 3, 2, 7, 6, 4 dizisi: 6 durum için $\lceil \log_2 6 \rceil = 3$ flip-flop; kullanılmayan 0 ve 5 durumları için sayıcının döngüye dönüp dönmediğine bakılır.
  - Self-correcting (kendini düzelten) sayıcı: kullanılmayan bir durumdan başlanınca sonunda sayma döngüsüne dönen sayıcı.
  - 0, 2, 3 sayıcı örneği: $D_1 = \bar q_2$, $D_2 = q_1 \bar q_2$; don't care'ler 0 alındığı için 01 durumundan 00'a gidilir, sayıcı kendini düzeltir.
- Sınırlandırılmış aralıkta sayma (ekrandan, 02:20:00)
  - Enable ve load uçlu 4 bitlik senkron yukarı sayıcıyla 6–12 arası sayma: girişlere 6 (0110) bağlanır, 12 yakalanınca load verilir.
  - 12 için tam ifade $\bar Q_0 \bar Q_1 Q_2 Q_3$ yerine, 6–12 aralığında $Q_2$ ve $Q_3$ ilk kez 12'de birlikte 1 olduğundan $Q_2 Q_3$ yeterlidir.
- Asenkron (ripple) sayıcı
  - Sayıcı dalga şekillerinde en düşük bit her saatte, her üst bit bir alttakinin yarı frekansında değişir.
  - $J=K=1$ (ya da $T=1$) verilen flip-flop'lar kaskat bağlanır; her birinin çıkışı bir sonrakinin saatine girer. Her kat frekansı ikiye böler.
  - Yükselen kenar tetiklemeli ve çıkışlar Q'dan alınırsa sayıcı geri sayar (0, 7, 6, 5, ...).
  - Yukarı saymak için iki yol: çıkışları $\bar Q$'lardan almak ya da flip-flop'ları düşen kenar tetiklemeli yapmak.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ardışıl devre tasarım adımları
  - Sözel tanımdan durum diyagramına, durum tablosuna, Karnaugh haritasıyla flip-flop giriş fonksiyonlarına ve devre şemasına geçilir.
  - Öğrencilerin en çok karıştırdığı yer tablodaki girdi ve çıktının ne olduğudur: $x_i, y_i, q$ girdi; $Q$, flip-flop girişleri ve $Z$ ayrı ayrı çıktı gibi düşünülür.
- Durum değişkeni ile dış giriş ayrımı
  - Seri toplayıcıda elde dış giriş değildir, durumdur. Keyfi sayıcıda saat dış giriş sayılmaz; giriş yoktur.
- Çıkış bit sayısı ile flip-flop sayısı farklı şeylerdir
  - 3, 5, 1, 2 sayıcısında 4 durum için 2 flip-flop yeter, ama 5'i göstermek için 3 bit çıkış gerekir.
- Durum kodlaması keyfidir ama elde edilen devreyi değiştirir.
- Kullanılmayan durumlar ve self-correcting
  - Kullanılmayan durumlara ilk değer ataması ya da dış bir bozucu etki (ör. güçlü bir elektromanyetik dalga) yüzünden düşülebilir. Sayıcının döngüye dönüp dönmediği kontrol edilmelidir.
- Konuyu oturtmak için pratik yapmak önemlidir.

## Kısa Tekrar Notları

- JK ters tanım: $0\to0: 0X$, $0\to1: 1X$, $1\to0: X1$, $1\to1: X0$. T ters tanım: geçiş varsa 1, yoksa 0. D ters tanım: $D = Q$.
- JK'dan T: $J = K = T$. JK'dan D: $J = D$, $K = \bar D$.
- Seri toplayıcı: Mealy, 2 durum, 1 flip-flop; $Z = x \oplus y \oplus q$, $J = xy$, $K = \bar x \bar y$, $T = \bar x \bar y q + x y \bar q$.
- Yazmaç = flip-flop topluluğu; genişletmek için saatler ortaklanır.
- Paralel yüklemeli kaydırmalı yazmaç: her kat için 2'ye 1 MUX, seçim ucu $\overline{S}/L$.
- Keyfi sayıcı: giriş yok, Moore; flip-flop sayısı $\lceil \log_2(\text{durum sayısı}) \rceil$.
- Self-correcting: kullanılmayan durumdan döngüye dönüş; gerekirse don't care seçimi değiştirilir.
- 6–12 sayıcı: girişlere 6, load = $Q_2 Q_3$.
- Ripple sayıcı: $J=K=1$ kaskat; yükselen kenar + Q çıkışı geri sayar; $\bar Q$ çıkışı ya da düşen kenar ileri sayar.

## Detaylı Açıklamalar

- **JK'dan T flip-flop.** T flip-flop $T=0$'da durumunu korur, $T=1$'de tersine çevirir. JK'da bu iki davranış $00$ ve $11$ satırlarında vardır; J ve K'ya aynı değeri vermek T davranışını verir. Tasarım yolu: $q$ ve $T$ için sonraki durum $Q$ yazılır (00→0, 01→1, 10→1, 11→0). Her satırdaki $q \to Q$ geçişi JK ters tanım tablosundan okunarak J ve K sütunları doldurulur: $0X, 1X, X0, X1$. Karnaugh haritalarında don't care'ler uygun alınınca $J = T$ ve $K = T$ çıkar (ekrandan, 00:20:00).

- **Seri toplayıcı.** Her saatte bir bit çifti işlenir ve önceki adımdan gelen elde bir flip-flop'ta saklanır. Durum tablosu (ekrandan, 00:40:00):

| $x_i$ | $y_i$ | $q$ | $Q$ | $Z$ | $J$ | $K$ | $T$ |
|---|---|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 0 | X | 0 |
| 0 | 0 | 1 | 0 | 1 | X | 1 | 1 |
| 0 | 1 | 0 | 0 | 1 | 0 | X | 0 |
| 0 | 1 | 1 | 1 | 0 | X | 0 | 0 |
| 1 | 0 | 0 | 0 | 1 | 0 | X | 0 |
| 1 | 0 | 1 | 1 | 0 | X | 0 | 0 |
| 1 | 1 | 0 | 1 | 0 | 1 | X | 1 |
| 1 | 1 | 1 | 1 | 1 | X | 0 | 0 |

  - Buradan $Z = x_i \oplus y_i \oplus q$ (paralel toplayıcıdaki toplam biti), $J = x_i y_i$, $K = \bar x_i \bar y_i$, $T = \bar x_i \bar y_i q + x_i y_i \bar q$ bulunur. Çıkış fonksiyonu flip-flop türünden bağımsızdır; yalnız flip-flop girişine bağlanan lojik değişir. Tablo ve fonksiyonlar python ile doğrulandı.
  - Devrede $x_i$ ve $y_i$, ortak saatli iki sağa kaydırmalı yazmacın en düşük bit çıkışlarından alınır. JK çözümünde J'ye bir AND, K'ya tersleri alınmış girişlerin AND'i, Z'ye üç girişli bir XOR bağlanır. T çözümünde T ucuna iki AND kapısının OR'u bağlanır.

- **Paralel yüklemeli kaydırmalı yazmaç.** En üst kat için doğruluk tablosu $\overline{S}/L$, $P_3$ ve $S_{in}$ girişleriyle kurulur; $\overline{S}/L=0$ iken $D = S_{in}$, $\overline{S}/L=1$ iken $D = P_3$ olur. Karnaugh haritası $D_3 = \overline{SL}\cdot S_{in} + SL\cdot P_3$ verir (hoca tabloyu önce ters doldurup düzeltti). Alt katlarda $S_{in}$ yerine bir üst bitin çıkışı gelir: $D_2$ için $q_3$, $D_1$ için $q_2$, $D_0$ için $q_1$. Aynı fonksiyon 2'ye 1 MUX'tur; slayttaki kapı yapısı (ekrandan, 01:15:00) her kat için iki AND ve bir OR'dan oluşan bu MUX'u gösterir.

- **Keyfi sayıcı 3, 5, 1, 2.** Durumlar 00→01→10→11→00 sırasıyla kodlanır ve D flip-flop'un ters tanımı $D = Q$ olduğundan $D_1 = q_1 \oplus q_2$, $D_2 = \bar q_2$ olur. Çıkış bitleri her durumun değerini verir: 00→011 (3), 01→101 (5), 10→001 (1), 11→010 (2). En anlamlı bit $\bar q_1 q_2$, orta bit $q_1 \odot q_2$, en düşük bit $\bar q_1 + \bar q_2$ (NAND) çıkar (ekrandan, 01:45:00 ve 01:50:00). Python ile doğrulandı.

- **0, 2, 3 sayıcısı ve self-correcting.** Durumlar 00 (0), 10 (2), 11 (3); 01 kullanılmaz, çıkışlar durum kodlarına eşittir ($Z_1 = q_1$, $Z_2 = q_2$). $D_1$ tablosu 00→1, 01→X, 10→1, 11→0; en küçük ifade $D_1 = \bar q_2$ (X = 0 alınmış olur). $D_2$ tablosu 00→0, 01→X, 10→1, 11→0; $D_2 = q_1 \bar q_2$ (X = 0). Böylece 01'den sonraki durum 00 olur ve sayıcı kendiliğinden döngüye döner.

- **Ripple sayıcı.** Üç JK flip-flop $J=K=1$ ile kaskat bağlanır, ilkinin saatine CLK, diğerlerine bir öncekinin Q çıkışı girer. Yükselen kenar tetiklemede $Q_2Q_1Q_0$ dizisi 0, 7, 6, 5, ... olur (geri sayıcı). Bitlerin sırasını ters çevirmek 0, 7, 3, 5 gibi anlamsız bir dizi verir; bitlerin değilini almak ise 7, 0, 1, 2, 3, ... yukarı sayma verir. Bu yüzden çıkışlar $\bar Q$'lardan alınır ya da flip-flop'lar düşen kenar tetiklemeli yapılır (Q'dan 0, 1, 2, 3, ...). Her flip-flop'un saati farklı kaynaktan geldiği için devre asenkrondur; "ripple" adı tetiklemenin düşük bitten yüksek bite dalga gibi ilerlemesindendir. Diziler python ile doğrulandı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
