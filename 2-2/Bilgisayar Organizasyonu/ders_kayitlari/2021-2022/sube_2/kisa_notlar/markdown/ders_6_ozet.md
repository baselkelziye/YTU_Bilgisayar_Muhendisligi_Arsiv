# Ders 6 Çalışma Özeti

## Genel Konular

- Veri yolunun kontrol kelimesi (control word) ile mikro işlemlerin yazılması
  - Mano ve Kime'nin 8 yazmaçlı veri yolunda 16 bitlik kontrol kelimesi şu alanlardan oluşur (ekrandan, 00:10:00): DA (bit 15-13, hedef yazmaç adresi), AA (12-10, A veri yolu kaynağı), BA (9-7, B veri yolu kaynağı), MB (6, MUX B: 0 yazmaç, 1 sabit), FS (5-2, fonksiyon seçimi), MD (1, MUX D: 0 fonksiyon sonucu, 1 dışarıdan veri), RW (0, yazmaca yazma).
  - 3 bitlik adres alanları 8 yazmaç (R0-R7) seçer; R1 için `001`, R4 için `100` yazılır.
  - Fonksiyon biriminde B - A yoktur, A - B vardır ($A + \overline{B} + 1$, FS = `0101`); bu yüzden çıkarmada eksilen A yoluna, çıkan B yoluna konur.
  - Kullanılmayan alanlar "don't care" (X) olur. Sağa/sola kaydırma ve B'yi aktarma B yolu üzerinden yapılır; bu işlemlerde AA önemsizdir. Bir arttırma A üzerinden yapılır; bu işlemde BA ve MB önemsizdir.
  - Sabit ekleme (R1 ← R0 + 2) için MB = 1 ile "Constant in" girişi seçilir. Belleğe yazmada (Data out ← R3) RW = 0'dır, belleğe giden veri B yolundan çıkar. Bellekten okumada (R4 ← Data in) MD = 1'dir.
  - Fonksiyon tablosunda "yazmacı sıfırla" diye bir işlem yoktur; R5 ← 0, bir yazmacı kendisiyle XOR'layarak ya da sabit 0 ile AND'leyerek yapılır.
- Kontrol kelimesi ile komut (instruction) arasındaki fark
  - Kontrol kelimesi geniş ve seyrek bir gösterimdir; komut 16 bitlik yoğun bir gösterimdir. Komut, bir komut çözücü (instruction decoder) devreden geçirilerek kontrol kelimesine çevrilir.
  - Kontrol kelimesi tek başına dallanma ya da sıçrama yapamaz, program sayacına (PC) erişimi yoktur. Bu da komut kümesine ve çözücüye geçme gerekçesidir.
- Basit bilgisayarın bellek yapısı
  - Komut belleği ve veri belleği ayrıdır, her biri $2^{15} \times 16$ bittir; yazmaç dosyası $8 \times 16$ bittir (ekrandan, 00:55:00).
  - Adres $\log_2 2^{15} = 15$ bittir; PC de 15 bit olmalıdır. Veri yolu genişliği 16 bittir.
- Komut biçimleri (16 bit, 7 bitlik opcode bit 15-9)
  - Yazmaç biçimi: DR (8-6), SA (5-3), SB (2-0). Örnek: `ADD R1, R2, R3`.
  - Anlık (immediate) biçim: DR, SA ve 3 bitlik işlenen OP (2-0). Örnek: `ADI R1, R2, 3`. OP 3 bit olduğu için en çok 7 eklenebilir, 8 eklenemez.
  - Sıçrama ve dallanma biçimi: AD adresi ikiye bölünür (sol 3 bit 8-6, sağ 3 bit 2-0), arada SA (5-3) vardır. AD toplam 6 bittir, işaretli olduğu için ileri de geri de dallanılabilir.
- Basit bilgisayarın komut kümesi (Tablo 9-8, ekrandan 01:25:00 ve 01:40:00)
  - Opcode'lar gruplanmıştır: `000...` fonksiyon birimini yazmaçlarla kullanan komutlar, `001` load, `010` store, `100` anlık komutlar, `110` dallanma, `111` jump.
  - LDI ve ADI'de 3 bitlik OP sıfırla doldurulur (zero fill, zf). BRZ ve BRN'de AD işaret genişletilir (sign extend, se).
  - LD'de bellek adresi A yolundan (RA) gelir. ST'de adres RA'da, yazılacak veri RB'dedir. JMP'de PC ← R[SA].
- Bellek içeriğini çözme (Tablo 9-9, ekrandan 01:45:00)
  - 25: SUB R1, R2, R3. 35: `M[R4] ← R5`. 45: R2 ← R7 + 3. 55: R6 = 0 ise PC ← PC − 20.
- Bellek ve dallanma eklenmiş tek çevrimli bilgisayar
  - Yeni birimler: veri belleği ve MW (memory write) biti; durum bayraklarını (V, C, N, Z) kullanan dallanma kontrol birimi; PL (program load), JB (jump/branch), BC (branch condition) bitleri. Kontrol kelimesi 20 bite çıkar.
  - PC üç şekilde değişir: her komuttan sonra +1; dallanmada PC + se AD; sıçramada PC ← R[SA].
  - Anlık komuttaki sabit, komutun 2-0 bitlerinden alınır, sıfırla doldurulup "Constant in" girişine verilir.
- Komut çözücü
  - DA, AA, BA doğrudan DR, SA, SB alanlarından gelir. MB opcode'un 15. bitine bağlıdır. RW 14. bitin tersidir. MD 13. bittir. Geri kalan bitler basit kapılarla üretilir (ekrandan, 02:00:00).
- Kritik yol ve saat frekansı
  - Tek çevrimli bilgisayarda en uzun yol: PC 0.2 + komut belleği 4 + yazmaç okuma 0.6 + MUX B 0.2 + fonksiyon birimi ya da veri belleği 4 + MUX D 0.2 + yazmaç yazma 0.6 = 9.8 ns (ekrandan, 02:25:00).
  - Saat periyodu 9.8 ns'den büyük olmalıdır; 10 ns seçilirse frekans 100 MHz olur.
- Boru hattına (pipeline) giriş
  - İş eşit parçalara bölünür ve parçalar üst üste bindirilerek yürütülür. Çamaşır örneği: yıkama 30, kurulama 20, ütü 10 dakika; üç yük sıralı 3 saat, boru hattıyla 2 saat sürer.
  - Komut aşamaları: komut getirme, çözme, işlenen getirme, yürütme, geri yazma. Her durumda bütün bloklar çalışır, verim (throughput) artar.
  - 4 seviyeli boru hattında $k$ komutun süresi: $(k + \text{seviye} - 1) \times T_{\text{saat}}$.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kontrol kelimesi ile komut aynı şey değildir
  - Komut 16 bittir, kontrol kelimesi önce 16, sonra 20 bittir. Aradaki dönüşümü komut çözücü yapar.
- Komut kümesindeki bir işlemin fonksiyon tablosunda doğrudan karşılığı olmayabilir
  - Yazmacı sıfırlamanın doğrudan bir yolu yoktur ama XOR ya da AND ile yapılabilir. Hoca bu noktanın "çok kilit" olduğunu söyler.
- İşlemin hangi veri yolu üzerinden yapıldığı
  - Kaydırma ve B'yi aktarma işlemleri B yolundan yapılır. Load'da adres A yolundan çıkar. Bunu takip etmek gerekir.
- Anlık işlenenin bit genişliği
  - 3 bitlik işlenenle 8 ve üstü sabitler yazılamaz.
- Zero fill ile sign extend farkı
  - Sabit işlenen sıfırla doldurulur. Dallanma adresi PC'ye eklenip çıkarılabildiği için işaret biti korunarak genişletilir.
- Saat periyodu kritik yoldan kısa seçilirse sistem çalışmaz
  - 5 ns'lik periyotta, iş 9.8 ns sürdüğü için yeni saat darbesi iş bitmeden gelir.
- Benzer bir sınav sorusu tipi
  - Mimari, komut kümesi ve çözücü devresi verilir; bir komutun hangi kontrol kelimesini ürettiği ve ne iş yaptığı sorulur.

## Kısa Tekrar Notları

- Kontrol kelimesi (16 bit): DA | AA | BA | MB | FS | MD | RW.
- Çıkarma: FS = `0101` (A − B). Sola kaydırma: `1110`. Sağa kaydırma: `1101`. +1: `0001`. Toplama: `0010`. AND: `1000`. XOR: `1010`.
- R1 ← R2 − R3: `001 010 011 0 0101 0 1`.
- R4 ← sl R6: `100 XXX 110 0 1110 0 1`.
- R1 ← R0 + 2: `001 000 XXX 1 0010 0 1` (sabit 2 "Constant in" girişinden).
- R5 ← 0: `101 000 000 0 1010 0 1` (R0 ⊕ R0) ya da sabit 0 ile AND.
- Bellek: $2^{15} \times 16$; adres ve PC 15 bit; yazmaç dosyası $8 \times 16$.
- Komut biçimleri: yazmaç (DR, SA, SB), anlık (DR, SA, OP), sıçrama/dallanma (AD sol, SA, AD sağ).
- Opcode grupları: `000` ALU, `001` LD, `010` ST, `100` anlık, `110` dallanma, `111` JMP.
- `101100` işaretli 6 bit = −20.
- 20 bitlik kontrol kelimesi: ek bitler MW, PL, JB, BC.
- Kritik yol 9.8 ns → periyot ≥ 9.8 ns, 10 ns'de 100 MHz.
- Boru hattı süresi: (komut sayısı + seviye − 1) × periyot.
- 4 seviye, 20 komut, 5 ns: 115 ns; boru hattı olmadan 20 × 16 = 320 ns. 8 seviye, 2 ns: 54 ns.
- Dallanma ve veri bağımlılığı boru hattını bozar; modern işlemcilerde dallanma tahmini vardır.

## Detaylı Açıklamalar

- Dersin ilk bölümünde önceki haftanın kontrol kelimesi konusu, kitaptaki Tablo 9-6'daki mikro işlemler tek tek kodlanarak pekiştirilir. Her işlemde önce sonucun nereye yazılacağına (DA ve RW), sonra işlenenlerin hangi yoldan geleceğine (AA, BA, MB), sonra fonksiyona (FS) ve son olarak sonucun nereden alınacağına (MD) bakılır. Sola kaydırmada önce `1101` yazılır, bir öğrencinin uyarısıyla sola kaydırmanın `1110` olduğu düzeltilir. R7 ← R7 + 1'de MB'nin önemsiz olduğu yine bir öğrencinin sorusuyla netleşir: arttırma yalnız A'yı kullandığı için B yolundaki çoklayıcının değeri sonucu etkilemez. Belleğe yazma ve bellekten okuma örneklerinde bellek veri yolunun dışında hayali bir birim gibi çizilir: adres "Address out" ucundan, yazılacak veri "Data out" ucundan çıkar, okunan veri "Data in" ucundan MUX D'ye girer.
- R5 ← 0 örneği, komut kümesi ile fonksiyon tablosu arasındaki farkı gösterir. Kitap R0'ı kendisiyle XOR'lar (FS = `1010`); her bit kendisiyle aynı olduğu için sonuç 0'dır. Bir öğrencinin önerisiyle ikinci yol da yazılır: MB = 1 ile sabit 0 seçilir ve A ∧ 0 (FS = `1000`) yapılır. Sabit doğrudan yazmaca yazılamaz, çünkü "Constant in" fonksiyon biriminden önce girer; sonucun MUX D'ye ulaşması için yine bir fonksiyondan geçmesi gerekir.
- İkinci bölümde komut biçimleri ve Tablo 9-8'deki komut kümesi anlatılır. Komuttaki 3 bitlik alanlar yazmaç adresidir. Anlık komutta son 3 bit sabittir ve yazmaçla toplanmadan önce sıfırla doldurularak 16 bite çıkarılır. Dallanmada 6 bitlik AD işaretli sayıdır ve 15 bitlik PC'ye eklenirken en soldaki bit sola doğru kopyalanır. Tablo 9-9'daki 55. adresteki dallanma komutunda AD = `101 100` birleştirilir; ilk bakışta 44 gibi görünür, ama işaretli olduğu için ikiye tümleyeni alınarak $-20$ bulunur. Bu yüzden komutun anlamı "R6 = 0 ise PC ← PC − 20" olur.
- Üçüncü bölümde Şekil 9-15'teki tek çevrimli bilgisayar ve Şekil 9-16'daki komut çözücü incelenir. Komutun DR, SA, SB alanları doğrudan DA, AA, BA'ya gider. Diğer kontrol bitleri opcode bitlerinden basit kapılarla üretilir. Bu indirgeme, don't care durumlarının Karnaugh haritasıyla sadeleştirilmesinin sonucudur. Ardından kritik yol hesaplanır: her blok bir gecikme ekler; en uzun yolun toplamı 9.8 ns'dir ve saat periyodu bundan uzun olmalıdır. Daha hızlı bir işlemci için komut kümesini sadeleştirmek (RISC), çok çevrimli yapıya geçmek ve işi parçalara bölmek (boru hattı) önerilir.
- Son bölümde boru hattı mantığı çamaşır örneği ve zaman tablosuyla anlatılır. Her turda en yavaş aşama kadar beklenir; bu yüzden aşamaların olabildiğince eşit bölünmesi istenir. 4 seviyeli boru hattında (IF 3 ns, OF 5 ns, EX 5 ns, WB 3 ns) ortak periyot 5 ns seçilir; 20 komut $(20 + 4 - 1) \times 5 = 115$ ns sürer. Aynı iş tek çevrimde $20 \times 16 = 320$ ns'dir. 8 eşit seviyede periyot $16/8 = 2$ ns olur ve süre $(20 + 7) \times 2 = 54$ ns'ye iner (python ile kontrol edildi). Seviye sayısının sınırı vardır: her aşama için ayrı blok ve aşamalar arası aktarım yapısı gerekir. Bir sıçrama komutu boru hattına önceden alınmış komutları geçersiz kılar. Bir komutun sonucunu hemen sonraki komutun kullanması da boru hattında sorun çıkarır. Bu durumlar için dallanma tahmini gibi donanım çözümleri vardır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
