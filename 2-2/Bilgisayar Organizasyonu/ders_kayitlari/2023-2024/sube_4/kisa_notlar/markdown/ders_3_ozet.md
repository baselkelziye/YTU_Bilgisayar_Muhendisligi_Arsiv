# Ders 3 Çalışma Özeti

## Genel Konular

- Mikro mimari (microarchitecture) kavramı
  - Mikro mimari, bir komut kümesi mimarisinin (ISA) donanımda nasıl gerçekleneceğidir. ALU, bellek, yazmaç dosyası gibi dijital bloklar bir yapı inşa eder gibi birleştirilir; ölçek çok küçük olduğu için "mikro" mimari denir (ekrandan, 00:15:00).
  - Bir işlemci iki ana kısımdan oluşur: veri yolu (datapath: fonksiyonel bloklar ve aralarındaki bağlantılar) ve kontrol birimi (control unit: komutu çözüp mux seçimlerini, yazma izinlerini ve ALU işlemini belirleyen kontrol işaretlerini üreten birim).
  - Ders, Harris ve Harris'in "Digital Design and Computer Architecture" kitabının 7. bölümünü (Microarchitecture) izler (ekrandan, 00:05:00).
- Tek çevrimli, çok çevrimli ve boru hattı mimarileri
  - Tek çevrimli (single-cycle): her komut tek bir saat çevriminde biter. Çok çevrimli (multicycle): her komut daha kısa adımlara bölünür. Boru hattı (pipelined): komut adımlara bölünür ve birden çok komut aynı anda yürür (ekrandan, 00:20:00).
  - Saat periyodu $T = 1/f$ ile bulunur. Tek çevrimli işlemcide saat periyodu en uzun süren komuta göre seçilmek zorundadır; bu yüzden frekans yüksek olamaz.
- İşlemci performansı
  - Yürütme süresi = (komut sayısı) × (komut başına çevrim, CPI) × (çevrim süresi, $T_c$) (ekrandan, 00:25:00).
  - Tahtadaki örnek: 100 komut, CPI = 1, $T_c$ = 5 ns ise süre 500 ns olur. Komut başına 4 çevrim gerekseydi CPI yerine 4 yazılırdı.
  - Tasarımda maliyet, güç ve performans kısıtları birlikte gözetilir. Saniyede milyon komut (MIPS) işlemci seçerken bakılan ölçütlerden biridir.
- RISC-V mimari durum elemanları
  - Program sayacı (PC, 32 bitlik yazmaç), komut belleği (instruction memory), 32 yazmaçlı yazmaç dosyası (register file) ve veri belleği (data memory) (ekrandan, 00:35:00).
  - Komut belleği yalnız okunur; saat girişi yoktur, adres verilince içerik hemen çıkışa gelir. 32 bitlik adres $2^{32}$ bellek gözünü adresleyebilir; 32 bitlik bilgisayarların en fazla 4 GB bellek kullanabilmesinin nedeni budur.
  - Yazmaç dosyasının iki okuma kapısı (A1→RD1, A2→RD2), bir yazma kapısı (A3, WD3, WE3) vardır. Adresler 5 bittir, çünkü 32 yazmaç vardır (x0–x31). Yazma saatle eşzamanlıdır.
  - Veri belleğinde adres (A), okunan veri (RD), yazılacak veri (WD) ve yazma izni (WE) vardır.
- Örnek program ve makine kodları (ekrandan, 00:45:00)
  - 0x1000 `L7: lw x6, -4(x9)` (I-tipi, `FFC4A303`), 0x1004 `sw x6, 8(x9)` (S-tipi, `0064A423`), 0x1008 `or x4, x5, x6` (R-tipi, `0062E233`), 0x100C `beq x4, x4, L7` (B-tipi, `FE420AE3`).
  - Komutlar 4 bayt olduğu için adresler 4'er artar; dallanma yoksa PC ← PC + 4.
  - beq'te x4 kendisiyle karşılaştırıldığı için koşul hep doğrudur; program sonsuz döngüye girer.
- Tek çevrimli veri yolunun komut komut kurulması
  - lw: rs1 (bit 19:15) A1'e, rd (bit 11:7) A3'e bağlanır. 12 bitlik sabit (bit 31:20) Extend bloğunda işaret genişletmesiyle 32 bite tamamlanır. ALU toplar, sonuç veri belleğinin adresidir, okunan veri yazmaç dosyasına yazılır (RegWrite = 1, ALUControl = 000) (ekrandan, 01:10:00).
  - PC + 4 ayrı bir toplayıcıyla hesaplanır.
  - sw: sabit {instr[31:25], instr[11:7]}'dedir. Yazılacak veri rs2 (bit 24:20) ile A2'den okunup veri belleğinin WD girişine gider. Yeni kontrol işaretleri ImmSrc ve MemWrite'tır (ekrandan, 01:15:00).
  - R-tipi: ALU'nun ikinci girişine sabit yerine RD2 gelmelidir; bunun için ALUSrc mux'ı eklenir. Sonucun bellekten mi ALU'dan mı geleceğini ResultSrc mux'ı seçer (ekrandan, 01:20:00).
  - beq: ALU çıkarma yapar (ALUControl = 001), Zero bayrağı 1 ise dallanılır. Hedef adres PCTarget = PC + imm ayrı bir toplayıcıyla hesaplanır; PC'nin girişine PCSrc mux'ı eklenir (ekrandan, 01:30:00).
- Kontrol birimi (ekrandan, 02:05:00)
  - İki parçadan oluşur: ana çözücü (main decoder) op alanından RegWrite, ImmSrc, ALUSrc, MemWrite, ResultSrc, Branch ve ALUOp'u üretir. ALU çözücü (ALU decoder) ALUOp, funct3 ve funct7'nin 5. bitiyle ALUControl'ü üretir. PCSrc = Branch AND Zero.
  - Aynı türden komutların op kodu aynıdır: bütün R-tipi komutlarda 51, lw 3, sw 35, bütün dallanmalar 99. İşin genel karakteri op kodunda saklıdır.
- Genişletmeler
  - I-tipi ALU komutları (addi vb., op = 19): R-tipinden tek farkı ALU'nun ikinci girişinin sabitten gelmesidir (ALUSrc = 1) (ekrandan, 02:15:00).
  - jal: her zaman atlar, yeni ImmSrc = 11 (J-tipi sabit) gerekir ve PC + 4, rd'ye yazılmalıdır. Bu yüzden ResultSrc'ye PC+4 için üçüncü bir giriş eklenir ve Jump işareti tanımlanır; PCSrc = (Branch AND Zero) OR Jump (ekrandan, 02:20:00).
- Kritik yol ve tek çevrimli performans (ekrandan, 02:35:00)
  - Kritik yol, saat kenarından sonra en çok bloktan geçen en uzun yoldur; tek çevrimli işlemcide bunu lw belirler.
  - $T_{c\_single} = t_{pcq\_PC} + 2t_{mem} + t_{RFread} + t_{ALU} + t_{mux} + t_{RFsetup} = 750$ ps, yani en fazla yaklaşık 1,33 GHz. 100 milyar komutluk bir program 75 saniyede biter.
  - Bellek hiyerarşisi: yazmaç en hızlı, ana bellek (RAM) daha yavaş, disk en yavaştır. Bellek erişimi kritik yolu en çok uzatan etkendir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kontrol biriminin önemi
  - Her yeni komut desteği yeni bir mux ya da blok ekler, eklenen her şey de yeni bir kontrol işareti gerektirir. Bütün olası seçimleri kontrol birimi belirler.
- Komut alanlarının yerleri
  - rs1 her zaman bit 19:15, rs2 bit 24:20, rd bit 11:7, op bit 6:0'dadır. Bu düzenli tasarım sayesinde yazmaç dosyasının bağlantıları komut tipinden bağımsızdır.
  - Sabitlerin bitleri tiplere göre dağınıktır (S, B, J). Bunu Extend bloğu ImmSrc'ye göre düzenler. Hocaya göre işi en çok karıştıran kısım budur.
- Don't care değerleri
  - sw ve beq yazmaç dosyasına yazmadığı için (RegWrite = 0) ResultSrc'nin değeri önemsizdir (X). R-tipinde sabit kullanılmadığı için ImmSrc önemsizdir.
- Kritik yol ve saat periyodu
  - Saat periyodu kritik yoldan kısa seçilemez; aksi halde komut bitmeden bir sonraki komut başlar. Kritik yolu çoğunlukla bellek erişimi uzatır.
- Kendi başınıza çalışma önerisi
  - Birkaç komutun makine kodunu kitabın son sayfasındaki tabloyla elle oluşturun, mikro mimarinin bu kodu nasıl çözdüğünü ve kontrol işaretlerinin ne olması gerektiğini baştan sona izleyin.

## Kısa Tekrar Notları

- Mikro mimari = veri yolu + kontrol birimi.
- Yürütme süresi = komut sayısı × CPI × $T_c$; tek çevrimlide CPI = 1.
- Tek çevrimlide $T_c$ en yavaş komuta (kritik yola, lw) göre seçilir.
- Durum elemanları: PC, komut belleği, yazmaç dosyası, veri belleği.
- 32 yazmaç → 5 bitlik yazmaç adresi; 32 bitlik adres → $2^{32}$ göz (4 GB).
- PC her komutta 4 artar (bayt adresleme, 32 bitlik komut).
- lw: adres = rs1 + işaret genişletilmiş imm; okunan veri rd'ye.
- sw: rs2'deki veri, rs1 + imm adresine; MemWrite = 1, RegWrite = 0.
- R-tipi: ALUSrc = 0, ResultSrc = 0, RegWrite = 1, ALUOp = 10.
- beq: ALU çıkarma yapar, Zero = 1 ise PC ← PC + imm; ImmSrc = 10, Branch = 1, ALUOp = 01.
- ALUControl: 000 toplama, 001 çıkarma, 010 AND, 011 OR, 101 slt.
- Op kodları: lw 3, sw 35, R-tipi 51, beq 99, I-tipi ALU 19.
- jal: ImmSrc = 11, Jump = 1, rd ← PC + 4.
- Örnek: $T_c$ = 750 ps → en fazla yaklaşık 1,33 GHz.

## Detaylı Açıklamalar

- Mikro mimari ve soyutlama
  - Ders, daha önce görülen mantık kapıları, ALU ve bellek bloklarının birleştirilerek komut kümesini çalıştıran bir donanıma dönüştürülmesidir. Bellekler ve ALU birer kutu olarak kullanılır, içleriyle uğraşılmaz. Hoca bunu soyutlamanın gücüne örnek gösterir: aynı yaklaşımla bir işlemci kutusu kopyalanarak çok çekirdekli tasarımlar da yapılabilir.
  - Kontrol biriminin işi şöyle örneklenir: `add r1, r2, r3` için ALU'nun bir girişine r2, diğerine r3 gelmeli, ALU'ya toplama yapacağı söylenmeli ve çıkış r1'e yazılmalıdır. ALU'nun pek çok yeteneği vardır; komutu çözüp bütün bileşenleri buna göre ayarlayan kontrol birimidir.
- Tek çevrimli tasarımda saat seçimi
  - Hoca varsayımsal bir örnek verir: add tüm bloklardan geçince 5 ns, beq 2 ns, mul 10 ns sürüyorsa tek çevrimli işlemcinin saati en yavaş komuta, yani 10 ns'ye göre seçilmelidir. Kısa komutlar bu sürede zaten biter. Çok çevrimli tasarımda ise çarpma gibi uzun bir komut örneğin 2,5 ns'lik dört parçaya bölünür ve her saat kenarında bir parçası yürütülür.
- Program sayacı ve bellekler
  - PC, saat kenarında girişini (PCNext) çıkışına aktaran 32 bitlik bir yazmaçtır; flip-flop gibi düşünülebilir.
  - Komut belleği çalışırken değiştirilmez, yalnız okunur; saat girişi olmadığından adres verilir verilmez 32 bitlik komut çıkışa gelir. Bir öğrenci saatsiz bu davranışın latch'lere benzediğini söyler, hoca onaylar.
  - Adresleme kapasitesi için hoca 2 bitlik bir bellekten başlar: 00, 01, 10, 11 olmak üzere $2^2$ göz adreslenir. Aynı mantıkla 32 bitlik adres $2^{32}$ göz adresler.
  - Yazmaç dosyasında `add x1, x2, x3` için A1'e 00010, A2'ye 00011 verilir; RD1'de x2, RD2'de x3 çıkar. WE3 = 1 ve A3 = 00001 ile sonuç x1'e yazılır.
  - Veri belleğine 0x200 adresinde 5 yazılması örneğinde WE = 1 verildiğinde o adreste ne olursa olsun yerine 5 yazılır.
- Örnek programın çalışması
  - Başlangıç değerleri: bellekte 0x2000 adresinde 10, x5 = 6, x9 = 0x2004.
  - lw x6, -4(x9): adres 0x2004 − 4 = 0x2000, okunan 10 değeri x6'ya yazılır.
  - sw x6, 8(x9): adres 0x2004 + 8 = 0x200C; bu adrese x6'daki 10 yazılır.
  - or x4, x5, x6: x5 ile x6'nın bit bit OR'u x4'e yazılır.
  - beq x4, x4, L7: koşul hep doğru olduğu için PC 0x100C'den 0x1000'e döner.
- Makine kodunun çözülmesi
  - lw için rd = 6 → 00110, rs1 = 9 → 01001, funct3 = 010, op = 0000011. Sabit 111111111100'dır; ikiye tümleyenle tersi alınıp 1 eklenince 4 bulunur, işaret negatif olduğundan değer −4'tür. Bitler 4'erli gruplanınca `FFC4A303` elde edilir; program belleğine yazılan sayı budur (ekrandan, 00:55:00).
  - sw'de sabit iki parçadır (imm[11:5] = 0000000, imm[4:0] = 01000); birleştirilince 8 olur.
  - beq'te sabit karışık sıralanmıştır (imm[12], imm[10:5], imm[4:1], imm[11]). Bitler yerine dizilince −12 bulunur; 0x100C − 12 = 0x1000, yani programın başına dönülür.
- Kontrol tablosu (ekrandan, 02:15:00)

  ```text
  op  Komut   RegWrite ImmSrc ALUSrc MemWrite ResultSrc Branch ALUOp
  3   lw      1        00     1      0        1         0      00
  35  sw      0        01     1      1        X         0      00
  51  R-tipi  1        XX     0      0        0         0      10
  99  beq     0        10     0      0        X         1      01
  19  I-tipi  1        00     1      0        0         0      10
  ```

  - ALUOp = 00 ise (lw, sw) ALU toplama, 01 ise (beq) çıkarma yapar; 10 ise işlemi funct3 ve funct7 belirler (add/sub 000/001, slt 101, or 011, and 010) (ekrandan, 02:10:00).
- Performans hesabı
  - Gecikmeler (ps): $t_{pcq\_PC}$ = 40, $t_{setup}$ = 50, $t_{mux}$ = 30, $t_{AND-OR}$ = 20, $t_{ALU}$ = 120, $t_{dec}$ = 25, $t_{ext}$ = 35, $t_{mem}$ = 200, $t_{RFread}$ = 100, $t_{RFsetup}$ = 60 (ekrandan, 02:35:00).
  - $T_c = 40 + 2(200) + 100 + 120 + 30 + 60 = 750$ ps; $f = 1/750\text{ ps} \approx 1{,}33$ GHz. 100 milyar komut × 750 ps = 75 s.
  - Çok çevrimli mantığa giriş: işler yaklaşık 250, 200 ve 160 ps'lik üç pakete bölünürse saat periyodu 250 ps seçilebilir; bu, 750 ps'nin üçte biridir.
  - Ders sonrası not: hoca frekansı yuvarlayarak 1,2 GHz'in üç katı "3,6 GHz" dedi; 250 ps'lik periyodun tam karşılığı $1/250\text{ ps} = 4$ GHz'dir. Ayrıca bir komutun artık birden çok çevrim sürdüğü (CPI > 1) unutulmamalıdır.
  - Ders sonrası not: hoca 10 MIPS'i "saniyede $10^6$ komut" diye açıkladı; doğrusu saniyede $10 \times 10^6 = 10^7$ komuttur.
  - Ders sonrası not: hoca 2,2 GHz için periyodu yuvarlak bir örnek olarak "2 ns gibi" söyledi; $1/2{,}2\text{ GHz} \approx 0{,}45$ ns'dir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
