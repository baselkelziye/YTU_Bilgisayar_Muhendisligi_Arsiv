# Ders 6 Çalışma Özeti

## Genel Konular

- Veri birimleri: bit, nibble, byte, word, double word
  - 1 nibble 4 bittir ve tek bir onaltılık (hexadecimal) basamakla gösterilir; 1 byte 8 bit, 1 word 2 byte (16 bit), 1 double word 2 word (32 bit) eder (ekrandan, 00:35:00).
  - "High" en soldaki (en anlamlı, most significant) kısım, "low" en sağdaki (en anlamsız, least significant) kısımdır. En yüksek byte, en yüksek nibble, high word ve low word bu yönlere göre bulunur.
  - En soldaki bit (MSB), işaretli sayılarda işaret biti (sign bit) olarak kullanılır.
- Onluk tabandan başka tabanlara dönüşüm
  - Sayı sürekli hedef tabana bölünür, kalanlar yazılır ve kalanlar alttan yukarı okunur.
  - Örnekler: $(157)_{10} = (10011101)_2$, $(842)_{10} = (1512)_8$, $(1600)_{10} = (640)_{16}$ (ekrandan, 00:40:00).
- Başka tabanlardan onluk tabana dönüşüm
  - Her basamak, tabanın basamak konumuna karşılık gelen kuvvetiyle çarpılıp toplanır. Onaltılıkta A=10, B=11, C=12, D=13, E=14, F=15.
  - Örnekler: $(110010)_2 = 50$, $(3220)_8 = 1680$, $(2F0C)_{16} = 12044$ (ekrandan, 00:45:00).
- İkinin kuvveti olan tabanlar arasında gruplayarak dönüşüm
  - $8 = 2^3$ olduğu için ikilik sayı sağdan üçerli, $16 = 2^4$ olduğu için dörderli gruplanır; eksik kalan sol grup başına sıfır eklenir (padding).
  - Örnekler: $(111110001)_2 = (761)_8$, $(1101110010)_2 = (372)_{16}$, $(465)_8 = (100110101)_2$ (ekrandan, 00:50:00).
  - Sekizlikten onaltılığa (ya da tersine) doğrudan geçilmez; önce ortak taban olan ikiliğe, oradan hedef tabana geçilir.
- Bire tümleyen (1's complement)
  - Bütün bitlerin tersi alınır (bit bazında NOT). 8 bitte değer aralığı $-127 \dots +127$'dir; $+0$ ve $-0$ diye iki ayrı sıfır oluşması bu gösterimin sorunudur.
- İkiye tümleyen (2's complement)
  - Önce bire tümleyen alınır, sonra en sağdaki bite 1 eklenir. 8 bitte aralık $-128 \dots +127$'dir.
  - İşaretli sayılar bilgisayarda genelde ikiye tümleyenle gösterilir. Negatif bir sayının ikilik karşılığını bulmanın kolay yolu: önce mutlak değerin ikiliğini yazmak, sonra ikiye tümleyenini almak.
- Excess gösterimi ve 8 bitlik kayan nokta
  - Excess-16 için gereken bit sayısı $2^{N-1} = 16 \Rightarrow N = 5$ (ekrandan, 01:30:00).
  - 8 bitlik kayan nokta biçimi: 1 işaret biti, 3 bit üs (Excess-4), 4 bit mantis (ekrandan, 01:45:00).
  - $29/8$ sayısı `0 110 1110` olarak saklanır; bu değer $3\frac{1}{2}$'dir, yani $1/8$'lik kayıp vardır.
- Kesme hatası (truncation error)
  - Mantise sığmayan en düşük anlamlı bitler atılır ve bu kayıp kesme hatasıdır. $2\frac{7}{8}$ sayısı `0 110 1011` olarak saklanır ve $2\frac{3}{4}$ olur; hata $1/8$'dir.
- Mantık kapıları ve bit bazında işlemler
  - AND, OR, NAND, XOR kapıları; bit bazında (bitwise) işlemde her basamak kendi karşılığıyla işleme girer.
  - NAND = AND'in tersi; kapı çiziminde çıkıştaki küçük daire NOT anlamına gelir.
- İkilik toplama, çıkarma ve taşma (overflow)
  - $9 + 12 = (00010101)_2$; $9 - 12 = 9 + (-12) = (11111101)_2 = -3$; $26 - 12 = (0001110)_2 = 14$ (ekrandan, 02:00:00).
  - İki pozitif sayının toplamı negatif ya da iki negatif sayının toplamı pozitif çıkarsa taşma vardır. Örnek: $01111111 + 01111110 = 11111101$, yani $127 + 126 = 253$ 8 bitlik işaretli sayıya sığmaz (ekrandan, 02:05:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Tümleyen dönüşümleri çok sık kullanılır
  - Uygulamayı yürüten, ikiye tümleyen dönüşümlerini "bilmeniz gereken, çok önemli bir konu" diye niteledi ve tablonun tamamının çözülmesini istedi.
- Genel kural ile pratik yol çelişmez
  - Bir öğrencinin önerdiği pratik yol (sağdan ilk 1'e kadar bitleri aynen yazıp sonrasını ters çevirmek) da doğru sonuç verir. Genel kural ise her zaman çalışır: önce bire tümleyen, sonra +1.
- Kesme hatası ile taşma aynı şey değildir
  - Kesme hatasında sayı sınırlı bir alana sığdırılırken en az önemli bitler atılır. Taşmada iki sayının toplamı alana sığmaz ve sonucun işareti yanlış çıkar.
- Gruplayarak dönüşüm zaman kazandırır
  - İkinin kuvveti olan tabanlar arasında bölme yerine gruplama kullanmak çok daha hızlıdır.
- Sayı sistemi ile bit gösterimi farklı kavramlardır
  - İkilik sayı sistemi bir tabandır; işaretli gösterim ise bitlerin nasıl yorumlandığıyla ilgilidir. Her ikilik sayı işaretli olmak zorunda değildir.

## Kısa Tekrar Notları

- nibble = 4 bit = 1 onaltılık basamak; byte = 8 bit; word = 16 bit; double word = 32 bit.
- Onluktan başka tabana: böl, kalanları alttan yukarı oku.
- Başka tabandan onluğa: basamak × taban$^{\text{konum}}$ toplamı.
- İkilik ↔ sekizlik: üçerli grupla; ikilik ↔ onaltılık: dörderli grupla; sekizlik ↔ onaltılık: ikilik üzerinden geç.
- Bire tümleyen: bitleri ters çevir. İkiye tümleyen: bire tümleyen + 1.
- 8 bit: bire tümleyen $[-127, 127]$, ikiye tümleyen $[-128, 127]$.
- Excess-$K$ için bit sayısı $N$: $2^{N-1} = K$.
- 8 bitlik kayan nokta: işaret (1) + üs (3, Excess-4) + mantis (4); sığmayan bitler kesme hatası doğurur.
- Taşma: aynı işaretli iki sayının toplamının işareti farklı çıkarsa.

## Detaylı Açıklamalar

Bu kayıt, teorik derste işlenen sayı sistemleri konularının bir uygulama (problem çözme) oturumudur. Her slaytta önce sorular gösterildi, katılımcılara birkaç dakika süre verildi, ardından çözümler birlikte tartışıldı.

**Taban dönüşümleri.** Onluk bir sayıyı $b$ tabanına çevirmek için sayı $b$'ye bölünür; bölüm yeniden bölünür ve her adımın kalanı not edilir. Son bölüm sıfıra inince kalanlar alttan yukarı okunur. 157 için kalanlar sırasıyla 1, 0, 1, 1, 1, 0, 0, 1 çıkar ve tersten okununca $10011101$ olur. Tersine, $(2F0C)_{16} = 2\cdot16^3 + 15\cdot16^2 + 0\cdot16 + 12 = 12044$'tür. İkinin kuvveti olan tabanlarda gruplama yeterlidir: $1101110010$ sağdan dörderli gruplanınca `0011 0111 0010` olur ve bu $372_{16}$'dır. $(A1DB)_{16}$ her basamağın dört bitlik karşılığı yazılarak `1010 0001 1101 1011` olur. $(443)_8$ önce `100 100 011` ikiliğine, sonra dörderli gruplamayla $123_{16}$'ya çevrilir.

**Tümleyen gösterimleri.** İkiye tümleyende en soldaki bit 1 ise sayı negatiftir. `1000 0100` örneğinde ikiye tümleyen `0111 1100` = 124 olduğundan sayı $-124$'tür. 13'ün ikiliği `0000 1101`, bire tümleyeni `1111 0010`, ikiye tümleyeni `1111 0011`'dir; bu da $-13$'ün gösterimidir.

**Kayan nokta ve kesme hatası.** $29/8 = 3 + 5/8 = 11.101_2$. Normalleştirilince $0.11101 \times 2^2$ olur. Üs 2, Excess-4'te $2 + 4 = 6 = 110$ ile yazılır. İşaret 0, üs `110`, mantis olarak ilk dört bit `1110` alınır; son 1 biti ($2^{-3} = 1/8$) sığmaz. Saklanan sayı $11.10_2 = 3.5$'tir ve kayıp $29/8 - 28/8 = 1/8$'dir. Aynı mantıkla $2\frac{7}{8} = 10.111_2 = 0.10111 \times 2^2$ olur ve `0 110 1011` biçiminde saklanır; değer $2\frac{3}{4}$, hata $1/8$'dir.

**Toplama, çıkarma, taşma.** Çıkarma iki yolla yapılabilir: $9 - 12 = 9 + (-12)$ şeklinde ikiye tümleyenle toplama (`00001001 + 11110100 = 11111101` = $-3$) ya da onluk sistemdeki gibi borç alarak doğrudan çıkarma (ikilikte bir üst basamaktan alınan borç 2 değerindedir). Toplama sonucunda aynı işaretli iki sayıdan ters işaretli sonuç çıkıyorsa taşma vardır.

> **Ders sonrası not:** Slayttaki ikiye tümleyen tablosunda 63'ün ikiye tümleyeni `0011 1111` yazıyor ve derste düzeltilmedi; doğrusu `1100 0001`'dir (python ile kontrol edildi).

> **Ders sonrası not:** Uygulamayı yürüten, ikiye tümleyende 1'in "en sağdaki byte'a" eklendiğini söyledi; doğrusu 1'in en sağdaki bite (LSB) eklenmesidir.

> **Ders sonrası not:** Uygulamayı yürüten, `0x` önekinin bellek segmentini gösterdiğini söyledi. `0x` büyük olasılıkla C gibi dillerde ve adres yazımında bir sayının onaltılık olduğunu belirten bir önektir; segmentle doğrudan ilgisi yoktur. Sayının değerine bir şey katmadığı doğrudur.

> **Ders sonrası not:** 8 bitlik biçimin neden Excess-4 kullandığı derste karışık açıklandı. Üs alanı 3 bit olduğundan Excess-$K$ formülü $2^{3-1} = 4$ verir; işaret bitinin bu hesapla ilgisi yoktur.

> **Ders sonrası not:** İşaretsiz sayılarda taşmanın "overflow flag" ile yakalandığı söylendi. Büyük olasılıkla doğrusu şudur: işaretsiz taşmayı elde bayrağı (carry flag) gösterir, overflow flag işaretli taşma içindir.

<!-- BELİRSİZ: Mantık kapısı devresinin çizimi ve bit bazında işlem slaytındaki operandlar karelerde görünmüyor; yalnız anlatım aktarıldı. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
