# Ders 10 Çalışma Özeti: Flip-Floplar, Uyarma Tabloları ve Ardışıl Devre Analizi

## Genel Konular

- Ardışıl devrelerde hafıza birimi
  - Ardışıl devre kurmak için bir hafıza birimi gerekir. Hafıza birimi, saklanacak durum sayısına göre seçilir.
  - Az sayıda durum için flip-flop, saklayıcı ve tutucu (latch) kullanılır. Durum sayısı arttıkça sayıcı, RAM, ROM ve programlanabilir ardışıl diziler kullanılır.
  - Bir flip-flop bir bit saklar. $n$ flip-flop yan yana konursa $n$ bitlik bir saklama birimi elde edilir ve $2^n$ farklı durum kodlanabilir. Örneğin $2^3 = 8$ farklı durum (ekrandan, 00:20:00).
  - Mikroişlemci ve mikrodenetleyicilerdeki bayrak (flag) değişkenleri flip-floplarda tutulur.
- Flip-flopun genel yapısı
  - İki çıkışı vardır: $Q$ ve $\overline{Q}$. Bu çıkışlar birbirinin tümleyenidir.
  - Saat (clock) girişi vardır. Tetikleme yükselen kenarda, düşen kenarda ya da seviyede (yüksek ya da alçak seviye) olabilir. Sembolde saat girişindeki üçgenin önünde değil işareti yoksa flip-flop yükselen kenarda tetiklenir.
  - Girişteki değerler yalnızca tetikleme anında, flip-flopun geçiş fonksiyonuyla çıkışa yansır.
  - Başlangıç koşullarını belirlemek için "1 ile" (set) ve "0 ile" (reset) uçları bulunur (ekrandan, 00:20:00).
  - Gösterim: $t$ şu anki tetikleme anı, $t+1$ bir sonraki tetikleme anıdır. Şu anki çıkış $y = Q(t)$, bir sonraki çıkış $Y = Q(t+1)$ ile gösterilir.
- D flip-flop
  - Tek girişlidir. Karakteristik denklemi $Q(t+1) = D(t)$, yani $Y = D$ (ekrandan, 00:20:00).
  - Girişte ne varsa bir sonraki tetiklemede çıkışa aktarılır. Şu anki çıkışın bir önemi yoktur.
- SR (Set/Reset) flip-flop
  - İki girişlidir: $S$ ve $R$.
  - Doğruluk tablosu: $SR=00$ durumu korur, $SR=01$ çıkışı sıfırlar (reset), $SR=10$ çıkışı birler (set), $SR=11$ tanımsızdır (ekrandan, 00:30:00).
  - Karnaugh haritasından $Y = S + R'y$ bulunur. Koşul: $R(t)\cdot S(t)=0$ için tanımlı, $R(t)\cdot S(t)=1$ için tanımsız.
- JK flip-flop
  - SR flip-flopun tanımsız $11$ durumunu ortadan kaldırır. $J$ set, $K$ reset gibi davranır.
  - Doğruluk tablosu: $JK=00$ korur, $01$ sıfırlar, $10$ birler, $11$ çıkışı tersine çevirir ($\overline{Q}$) (ekrandan, 00:40:00).
  - Karakteristik denklem: $Q(t+1) = Q(t)\overline{K(t)} + \overline{Q(t)}J(t)$, yani $Y = Jy' + K'y$.
- T (Toggle) flip-flop
  - Tek girişlidir. $T=0$ iken durum korunur, $T=1$ iken durum tersine döner (ekrandan, 00:50:00).
  - Karakteristik denklem: $Q(t+1) = Q(t) \oplus T(t)$, yani $Y = Ty' + T'y = T \oplus y$.
- Uyarma tabloları
  - Şu anki durum $y$ ile bir sonraki durum $Y$ verildiğinde girişe ne uygulanması gerektiğini gösterir. Analiz ve tasarımda kullanılır.
  - D: $00 \to 0$, $01 \to 1$, $11 \to 1$, $10 \to 0$.
  - SR: $00 \to 0\phi$, $01 \to 10$, $11 \to \phi 0$, $10 \to 01$ (ekrandan, 00:40:00).
  - JK: $00 \to 0\phi$, $01 \to 1\phi$, $11 \to \phi 0$, $10 \to \phi 1$ (ekrandan, 00:50:00).
- Zaman diyagramı örnekleri
  - Yükselen kenarda tetiklenen D ve JK flip-flopların çıkışları altı saat darbesi boyunca çizildi. Çıkış yalnızca tetikleme anlarında değişir.
- JK flip-floptan D ve T flip-flop elde etme
  - $K$ girişine $J$'nin tersi verilirse (araya değil kapısı konarak) D flip-flop elde edilir.
  - $J$ ve $K$ birleştirilip (kısa devre edilip) tek $T$ girişi yapılırsa T flip-flop elde edilir.
- Ana-uydu (master-slave) flip-flop
  - İki flip-flop kullanılır. Ana flip-flopa saat işareti, uydu flip-flopa saatin tersi verilir. Böylece ikisi $T/2$ farkla tetiklenir (ekrandan, 01:25:00).
- Tutucular (latch)
  - En bilinen tutucu SR tutucudur ve SR flip-flopun mantığıyla çalışır. Daha ucuza mal edilir.
  - Tahtada çapraz bağlı iki kapıyla çizildi: $Q = \overline{S\,\overline{Q}}$, $\overline{Q} = \overline{RQ}$, birleşince $Q = \overline{S\cdot\overline{RQ}}$ (ekrandan, 01:30:00).
- Ardışıl devre analizi
  - Analiz: verilen devrenin ne iş yaptığını bulmak. Sentez: verilen problemden durumları ve devreyi oluşturmak.
  - Analiz adımları: (1) flip-flop girişlerine ve devre çıkışlarına ait Boole fonksiyonları devreye bakılarak yazılır, (2) flip-flopların geçiş fonksiyonlarıyla bir sonraki durum fonksiyonları elde edilir, (3) durum tablosu oluşturulur, (4) durum diyagramı çizilir.
  - Örnek 1: iki D flip-floplu devre, $D_0 = X\cdot Z$, $D_1 = X + Z$, $Z = \overline{Q_1Q_0}$.
  - Örnek 2: iki JK flip-floplu devre, $J_0 = \overline{X} + \overline{Q_1}$, $K_0 = Q_1$, $J_1 = Q_0$, $K_1 = \overline{X}\,\overline{Q_0}$, $Z = \overline{Q_1}Q_0$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Her flip-flop için iki şeyin bilinmesi gerekir: karakteristik tablo (ya da denklem) ve uyarma tablosu.
  - Bu ikisinden diğer tablolar türetilebilir. Karakteristik tablo girişten sonraki durumu verir. Uyarma tablosu ise istenen geçiş için gereken girişi verir.
- SR flip-flopta $S$ ve $R$ uçlarına aynı anda 1 uygulanmayacak bir tasarım yapılmalıdır.
- Çıkış yalnızca saat darbesinin tetikleme anlarında değişir.
  - Giriş iki tetikleme arasında birkaç kez değişse bile önemli olan tetikleme anındaki değerdir.
- Uyarma tablosunda $\phi$ (önemsiz) değerleri, iki farklı giriş kombinasyonunun aynı geçişi sağlamasından gelir.
- Durum diyagramı, devrenin ne yaptığını görmeyi kolaylaştırır. Flip-flop sayısı arttıkça durum sayısı da artar (3 flip-flop için 8 durum). Hiçbir geçişin olmadığı durumlar diyagramdan silinir.

## Kısa Tekrar Notları

- $n$ flip-flop $\Rightarrow$ $2^n$ durum.
- D: $Y = D$.
- SR: $Y = S + R'y$, $SR=11$ tanımsız.
- JK: $Y = Jy' + K'y$, $JK=11$ tersine çevirir.
- T: $Y = T \oplus y$.
- Uyarma tabloları ($y \to Y$ sırası $00, 01, 11, 10$):
  - D: $0, 1, 1, 0$.
  - SR: $0\phi, 10, \phi 0, 01$.
  - JK: $0\phi, 1\phi, \phi 0, \phi 1$.
- JK'dan D: $K = \overline{J}$. JK'dan T: $J = K = T$.
- Analiz sırası: Boole fonksiyonları, bir sonraki durum fonksiyonları, durum tablosu, durum diyagramı.
- Durum diyagramında oklar "giriş/çıkış" ($X/Z$) ile etiketlenir.

## Detaylı Açıklamalar

- **D flip-flop ve uyarma tablosu.** D flip-flopta bir sonraki çıkış, tetikleme anındaki girişe eşittir. Karnaugh haritasında satırlar şu anki çıkış $y$, sütunlar $D$ olarak çizildiğinde $D=1$ sütunu tamamen 1 olur ve $Y = D$ bulunur (ekrandan, 00:20:00). Uyarma tablosu bunun tersinden okunur: şu anki çıkış 0 ve bir sonraki çıkış 1 ise girişe 1 uygulanmış olmalıdır. Kısaca $D = Y$.

- **SR uyarma tablosunun çıkarılışı.** Şu anki durum 0 iken yine 0'da kalmak için ya $SR=00$ (koru) ya da $SR=01$ (reset) uygulanmıştır. İkisinde de $S=0$ kesindir, $R$ önemsizdir: $0\phi$. 0'dan 1'e geçişi yalnızca set ($SR=10$) sağlar. 1'de kalmak için $SR=00$ ya da $SR=10$ uygulanmıştır: $R=0$ kesin, $S$ önemsiz, yani $\phi 0$. 1'den 0'a geçişi yalnızca reset ($SR=01$) sağlar.

- **JK uyarma tablosunun çıkarılışı.** 0'da kalmak için $JK=00$ ya da $JK=01$ uygulanmıştır: $0\phi$. 0'dan 1'e geçmek için $JK=10$ (set) ya da $JK=11$ (tersine çevir) uygulanmıştır: $1\phi$. 1'de kalmak için $JK=00$ ya da $JK=10$ gerekir: $\phi 0$. 1'den 0'a geçmek için $JK=01$ ya da $JK=11$ gerekir: $\phi 1$.

- **D flip-flop zaman diyagramı (yükselen kenar).** Tetikleme anları $t, t+1, \dots, t+5$. $D$'nin bu anlardaki değerleri sırasıyla $0, 0, 1, 1, 0, 0$. $Q$ başlangıçta 0 kabul edilir. Her tetiklemede $Q$ o anki $D$ değerini alır: $0, 0, 1, 1, 0, 0$. $\overline{Q}$ bunun tersidir (ekrandan, 01:10:00).

- **JK flip-flop zaman diyagramı (yükselen kenar).** Tetikleme anlarında $JK$ değerleri sırasıyla $01, 10, 11, 11, 10, 01$. $Q$ bu anlardan sonra sırasıyla $0$ (reset), $1$ (set), $0$ (tersine), $1$ (tersine), $1$ (set), $0$ (reset) olur. $K$ girişi iki tetikleme arasında birkaç kez değişmiştir, ama bunun çıkışa etkisi yoktur (ekrandan, 01:15:00).

- **JK ile D ve T elde etme.** JK doğruluk tablosunda $J$ ile $K$ birbirinin tersi olduğunda ($01$ ve $10$) bir sonraki çıkış $J$'ye eşittir. Bu yüzden $J$'ye $D$ verilip $K$'ya $\overline{D}$ verilirse D flip-flop elde edilir (ekrandan, 01:20:00). $J$ ile $K$ eşit olduğunda ($00$ ve $11$) davranış T flip-flopunkiyle aynıdır: 00 korur, 11 tersine çevirir. Bu yüzden iki giriş birleştirilip $T$ ucu yapılır.

- **Ana-uydu flip-flop.** Ana flip-flopun saati $A$, uydu flip-flopun saati $B = \overline{A}$'dır. $A$'nın yükselen kenarları ile $B$'nin yükselen kenarları arasında $T/2$ süre vardır. Hoca bu yapının iki flip-flopun farklı anlarda tetiklenmesi sayesinde bir saat çevriminde iki iş yapılmasına olanak verdiğini ve $\frac{1}{T/2} = 2F$ ile çalışma frekansını iki katına çıkardığını söyledi.
  - **Ders sonrası not:** Ders kitaplarında ana-uydu yapının asıl amacı büyük olasılıkla şöyle verilir: ana flip-flop saatin bir yarısında girişi alır, uydu flip-flop diğer yarısında bunu çıkışa aktarır. Böylece çıkış bir saat çevriminde yalnızca bir kez değişir ve geri besleme yarışları önlenir. "Frekansı iki katına çıkarma" yorumu hocanın kendi açıklamasıdır.

- **SR tutucu.** Hoca tutucunun NOR kapılarıyla yapılabildiğini söyledi, ama tahtada değil işaretli VE (NAND) kapılarıyla çizdi ve denklemleri buna göre yazdı: $Q = \overline{S\,\overline{Q}}$, $\overline{Q} = \overline{RQ}$ (ekrandan, 01:30:00). Tahtadaki tabloda $SR=00$ tanımsız, $SR=01$ için $Q(t+1)=0$, $SR=10$ için $Q(t+1)=1$, $SR=11$ için $Q(t+1)=Q(t)$ yazıldı.
  - **Ders sonrası not:** Bu denklemlerle $SR=01$ ($S=0$) iken $Q = \overline{0\cdot\overline{Q}} = 1$ olur. $SR=10$ ($R=0$) iken $\overline{Q}=1$, dolayısıyla $Q=0$ olur. Python ile kontrol edildi. NAND tutucunun girişleri aktif-düşüktür: $S=0$ birler, $R=0$ sıfırlar. Tanımsız $00$ ve koruyan $11$ satırları doğrudur.

- **Örnek 1: D flip-floplu devrenin analizi.** İki D flip-flop vardır: $D_1$ yüksek anlamlı biti (MSB), $D_0$ düşük anlamlı biti (LSB) tutar. Çıkış $Z = \overline{Q_1Q_0}$ bir NAND kapısından alınır. $D_0 = X\cdot Z$ bir VE kapısından, $D_1 = X + Z$ bir VEYA kapısından gelir (ekrandan, 01:45:00). D flip-flopta $Y = D$ olduğu için bir sonraki durum doğrudan $D$ değerleridir. Durum kodları $d_0=00$, $d_1=01$, $d_2=10$, $d_3=11$ ($Q_1Q_0$).

| Şimdiki durum | $D_1D_0$ ($X=0$) | $D_1D_0$ ($X=1$) | Sonraki ($X=0$) | Sonraki ($X=1$) | $Z$ |
|---|---|---|---|---|---|
| $d_0$ (00) | 10 | 11 | $d_2$ | $d_3$ | 1 |
| $d_1$ (01) | 10 | 11 | $d_2$ | $d_3$ | 1 |
| $d_2$ (10) | 10 | 11 | $d_2$ | $d_3$ | 1 |
| $d_3$ (11) | 00 | 10 | $d_0$ | $d_2$ | 0 |

  - Tablo tahtadan alındı ve python ile doğrulandı (ekrandan, 02:00:00).

- **Örnek 2: JK flip-floplu devrenin analizi.** $J_0 = \overline{X} + \overline{Q_1}$, $K_0 = Q_1$, $J_1 = Q_0$, $K_1 = \overline{X}\,\overline{Q_0}$, $Z = \overline{Q_1}Q_0$ (ekrandan, 02:15:00). Bir sonraki durum, JK doğruluk tablosuyla bulunur.

| Şimdiki durum | $J_1K_1\,J_0K_0$ ($X=0$) | $J_1K_1\,J_0K_0$ ($X=1$) | Sonraki ($X=0$) | Sonraki ($X=1$) | $Z$ |
|---|---|---|---|---|---|
| $d_0$ (00) | 01 10 | 00 10 | $d_1$ | $d_1$ | 0 |
| $d_1$ (01) | 10 10 | 10 10 | $d_3$ | $d_3$ | 1 |
| $d_2$ (10) | 01 11 | 00 01 | $d_1$ | $d_2$ | 0 |
| $d_3$ (11) | 10 11 | 10 01 | $d_2$ | $d_2$ | 0 |

  - Tablo tahtadan alındı ve python ile doğrulandı (ekrandan, 02:35:00). Durum diyagramı: $d_0 \xrightarrow{-/0} d_1$, $d_1 \xrightarrow{-/1} d_3$, $d_2 \xrightarrow{0/0} d_1$, $d_2 \xrightarrow{1/0} d_2$, $d_3 \xrightarrow{-/0} d_2$ (ekrandan, 02:40:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
