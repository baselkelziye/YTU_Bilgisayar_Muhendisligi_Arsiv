# Ders 7 Çalışma Özeti

## Genel Konular

- Dersin yeri ve kaynağı
  - Ders, Mano ve Kime'nin "Logic and Computer Design Fundamentals" kitabının "Computer Design Basics" bölümünü (Şekil 9-1 ve devamı) izler. Anlatım kitap slaytları ve dijital beyaz tahta üzerinde el çizimiyle yürür.
  - Amaç, tek çevrimli bilgisayarın (single cycle computer) veri yolunu tamamlamaktır: yazmaç dosyası, fonksiyon birimi (ALU + kaydırıcı), kontrol kelimesi ve sonunda komut biçimleri.
- Veri yolu tekrarı (ekrandan, 00:10:00)
  - Yazmaç dosyası (register file): yazmaçlar, yükleme (Load) girişleri, yazılacak yazmacı seçen kod çözücü (D address) ve A/B veri yollarına hangi yazmacın çıkacağını seçen iki MUX (A select, B select). Yazmaçlara yükleme yalnız Load etkin olduğunda ve saatin yükselen kenarında olur.
  - MUX B: B yoluna yazmaç değeri (0) ya da dışarıdan sabit (Constant in, 1) koyar. Bus A belleğe adres, Bus B veri olarak da çıkar (Address out, Data out).
  - Fonksiyon birimi: ALU ve kaydırıcı (Shifter); çıkışı MUX F seçer. MUX D, yazmaçlara geri yazılacak değeri fonksiyon biriminden (0) ya da bellekten gelen veriden (Data in, 1) seçer.
  - Tek çevrim: bir saat çevrimi içinde işlem hesaplanır ve sonuç bir sonraki saat kenarında yazılır.
- Aritmetik birim tasarımı (ekrandan, 00:20:00 ve 00:30:00)
  - n bitlik paralel toplayıcının X girişine $A_i$, Y girişine B giriş lojiğinin çıkışı, elde girişine $C_{in}$ bağlanır. Bütün fonksiyonlarda A bulunduğu için A giriş lojiğine gerek kalmaz.
  - Seçim $S_1 S_0$ ve $C_{in}$ ile sekiz işlem: $A$, $A+B$, $A+\overline{B}$, $A-1$, $A+1$, $A+B+1$, $A+\overline{B}+1$, $A$.
  - Karnaugh haritasından bit kesiti ifadesi: $Y_i = S_1 \overline{B_i} + S_0 B_i$. Her bit kesitine aynı devre kopyalanır.
- MUX ile giriş lojiği (ekrandan, 00:40:00)
  - Karnaugh haritası yerine her bit kesitinde 4'e 1 MUX kullanılabilir. MUX'un $i$. girişine tablonun $i$. satırında istenen değer bağlanır.
  - Alıştırma: $S_1S_0 = 00 \to A$, $01 \to B$, $10 \to A+B$, $11 \to A-B$. Bu durumda B tek başına çıkacağı için A tarafında da giriş lojiği gerekir.
- Lojik birim (ekrandan, 00:45:00)
  - Her bit kesitinde AND, OR, XOR ve NOT kapılarının çıkışları 4'e 1 MUX ile seçilir: $00$ AND, $01$ OR, $10$ XOR, $11$ NOT ($\overline{A}$).
- ALU (ekrandan, 00:50:00)
  - Aritmetik ve lojik bit kesitlerinin çıkışları 2'ye 1 MUX ile birleşir; seçimi $S_2$ yapar ($0$ aritmetik, $1$ lojik). Toplam 12 işlem elde edilir.
- Geçmiş yıl sınav sorusu ve ödev sorusu (ekrandan, 01:00:00 ve 01:15:00 – 01:25:00)
  - $X_i = A_i$, $Y_i = \overline{B_i}S + B_i\overline{C_{in}}$ verilen bir aritmetik devrenin işlemlerini bulma ve tam toplayıcı + MUX ile çizme.
  - 4 seçim uçlu, 8 bitlik, AU ve LU alt birimlerinden oluşan bir ALU tasarımı ($C_{in} = S_0$ kısıtıyla).
- Kaydırıcı ve döndürücü (ekrandan, 01:30:00 ve 01:35:00)
  - Kaydırıcı: $H$ select $00$ ise $H = B$, $01$ ise sağa kaydırma (sr), $10$ ise sola kaydırma (sl); boşalan bite $I_R$ / $I_L$ (burada 0) girer.
  - 4 bitlik döndürücü (barrel shifter): dört adet 4'e 1 MUX ile 0–3 bit döndürme.
- Fonksiyon birimi ve durum bitleri (ekrandan, 01:40:00)
  - Fonksiyon seçimi FS(3:0) ile 15 mikro işlem; FS'den MF select, G select ve H select üretilir. Kullanılmayan alt birimin seçim uçları X (don't care) olur.
  - Bayraklar: V (taşma, son iki eldenin XOR'u), C (elde, son elde), N (sonucun en anlamlı biti), Z (bütün bitlerin NOR'u).
- Kontrol kelimesi (ekrandan, 01:45:00 – 02:25:00)
  - 16 bitlik kontrol kelimesi: DA(15–13), AA(12–10), BA(9–7), MB(6), FS(5–2), MD(1), RW(0).
  - Tablo 9-6'daki yedi mikro işlemin kontrol kelimeleri adım adım çıkarılır.
- Bellek, program sayacı ve komut biçimleri (ekrandan, 02:30:00 ve 02:35:00)
  - Komut belleği $2^{15} \times 16$, veri belleği $2^{15} \times 16$, yazmaç dosyası $8 \times 16$. Program sayacı 15 bit olmalıdır.
  - Üç komut biçimi: Register (Opcode, DR, SA, SB), Immediate (Opcode, DR, SA, 3 bitlik OP), Jump and Branch (Opcode, AD sol, SA, AD sağ).

## Hocanın Özellikle Vurguladığı Kısımlar

- Mimariyi tanımak
  - Hangi işlemin hangi yoldan geçtiği bilinmeden kontrol kelimesi yazılamaz: kaydırma B yolu üzerinden yapılır, sabit B yoluna MUX B ile konur, belleğe yazmada adres A yoluna, veri B yoluna çıkar.
  - CMP gibi bir komutta bayraklar değişir ama sonuç yazmaca yazılmaz; Load (RW) verilmezse yoldaki değer yazmaca girmez.
- Bit kesiti düşüncesi
  - Tasarım tek bir bit kesiti için yapılır, sonra kopyalanır. Sınavda ya da ödevde ilk bit, son bit ve ortadaki bir bitin bağlantılarını çizmek yeterlidir; ilk bitte dışarıdan gelen kontrol ve elde sinyallerinin nasıl bağlandığı önemlidir.
- MUX ile tasarım kolaylığı
  - Hoca, öğrenci olsa Karnaugh haritasıyla uğraşmak yerine MUX'lu çözümü seçeceğini söyler: tablonun her satırındaki değer MUX'un o girişine yazılır.
- $C_{in}$ girişinin etkisi
  - $Y_i = 0$ iken $C_{in} = 1$ ise sonuç $A$ değil $A+1$ olur; elde girişini gözden kaçırmamak gerekir.
- Hiyerarşik tasarım
  - Kalabalık bir tasarıma genelden özele başlanır: önce AU, LU ve çıkış MUX'u kapalı kutu olarak çizilir, sonra içleri doldurulur.
- Her assembly komutunun arkasında bir donanım
  - Fonksiyon tablosuna yeni bir satır eklemek (ör. $F = 0$) yeni bir komut (ör. bir yazmacı sıfırlayan bir komut) türetmek demektir.

## Kısa Tekrar Notları

- Aritmetik birim: $X_i = A_i$, $Y_i = S_1\overline{B_i} + S_0 B_i$, elde $= C_{in}$.
- $\overline{B} + 1 = -B$ (ikiye tümleyen), bu yüzden $A + \overline{B} + 1 = A - B$.
- Bütün bitleri 1 olan sayı ikiye tümleyende $-1$'dir; $A + 1111 = A - 1$.
- Lojik birim: $00$ AND, $01$ OR, $10$ XOR, $11$ NOT.
- ALU: $S_2 = 0$ aritmetik, $S_2 = 1$ lojik; 8 + 4 = 12 işlem. Fonksiyon birimi kaydırıcıyla birlikte 15 işlem (FS = 1111 boş).
- Kaydırıcı: $00 \to B$, $01 \to$ sr B, $10 \to$ sl B.
- Bayraklar: $V = C_{n} \oplus C_{n-1}$, $C = C_n$, $N = G_{n-1}$, $Z = \overline{G_0 + G_1 + \dots + G_{n-1}}$.
- Kontrol kelimesi: DA | AA | BA | MB | FS | MD | RW = 3 | 3 | 3 | 1 | 4 | 1 | 1 bit.
- Örnek: $R1 \leftarrow R2 - R3$ için `001 010 011 0 0101 0 1`.
- $R5 \leftarrow 0$: fonksiyon tablosunda $F = 0$ yoktur; bir yazmaç kendisiyle XOR'lanır ($R0 \oplus R0$).
- $2^{15}$ satırlık komut belleği için PC 15 bit olmalıdır.
- Immediate biçimde sabit 3 bittir, 0–7 arası değer alabilir.

## Detaylı Açıklamalar

- Aritmetik birimin çıkarılışı (ekrandan, 00:20:00)
  - Tablodaki istenen işlemler (sütunlar: $C_{in}$, $S_1$, $S_0$, G, $X_i$, $Y_i$):

    | $C_{in}$ | $S_1$ | $S_0$ | G | $X_i$ | $Y_i$ |
    |---|---|---|---|---|---|
    | 0 | 0 | 0 | $A$ | $A_i$ | 0 |
    | 0 | 0 | 1 | $A+B$ | $A_i$ | $B_i$ |
    | 0 | 1 | 0 | $A+\overline{B}$ | $A_i$ | $\overline{B_i}$ |
    | 0 | 1 | 1 | $A-1$ | $A_i$ | 1 |
    | 1 | 0 | 0 | $A+1$ | $A_i$ | 0 |
    | 1 | 0 | 1 | $A+B+1$ | $A_i$ | $B_i$ |
    | 1 | 1 | 0 | $A+\overline{B}+1$ | $A_i$ | $\overline{B_i}$ |
    | 1 | 1 | 1 | $A$ | $A_i$ | 1 |

  - $X_i$ her satırda $A_i$ olduğundan doğrudan bağlanır; elde girişi $C_{in}$'e eşittir. Yalnız $Y_i$'yi $B_i$, $S_1$, $S_0$ cinsinden yazmak kalır. $C_{in}$ bu fonksiyonu etkilemez. Karnaugh haritasındaki gruplama $Y_i = S_1\overline{B_i} + S_0 B_i$ verir. Kontrol: $S_1 S_0 = 00$ iken $Y_i = 0$ çıkar.
  - Son satırda $A + 1111 + 1 = A$ olur (taşma atılır).
  - Devrede (Şekil 9-5) her bit kesitinde bir NOT, iki AND ve bir OR kapısı vardır: üst AND $B_i S_0$, alt AND $\overline{B_i} S_1$ üretir.
- MUX ile aynı devre ve alıştırma (ekrandan, 00:40:00)
  - İstenen: $00 \to A$, $01 \to B$, $10 \to A+B$, $11 \to A-B$. Tahtadaki tablo: $X_i$ sırasıyla $A_i, 0, A_i, A_i$; $Y_i$ sırasıyla $0, B_i, B_i, \overline{B_i}$; elde yalnız $11$ satırında 1.
  - Her bit kesitinde X için bir 4'e 1 MUX (girişler $A_0, 0, A_0, A_0$) ve Y için bir 4'e 1 MUX (girişler $0, B_0, B_0, \overline{B_0}$) konur; seçim uçları $S_1 S_0$'dır ve bütün kesitlerde ortaktır.
  - $01$ satırında A'nın sıfırlanması gerektiğinden bu tasarımda A giriş lojiği de gerekir.
- Lojik birim ve ALU (ekrandan, 00:45:00 ve 00:50:00)
  - Lojik bit kesiti: $A_i$ ve $B_i$ AND, OR, XOR kapılarına, $A_i$ ayrıca NOT kapısına girer; dört çıkış MUX'un 0–3 girişlerine bağlanır.
  - ALU bit kesitinde aritmetik ve lojik kesitlerin çıkışı 2'ye 1 MUX'a girer, seçimi $S_2$ yapar. Kitap tablosunda lojik işlemler G select = 1X00, 1X01, 1X10, 1X11 ile verilir: lojik birim $S_1$'i kullanmaz, bu yüzden $S_1$ X'tir.
  - Ders sonrası not: Hoca bir yerde lojik birimin $S_1$ ve $S_0$ ile seçildiğini söyler. Ekrandaki şekilde ise lojik kesitin iki seçim girişi $S_0$ ve $C_{in}$ hatlarına bağlıdır ve tablo da $S_1$'i X verir; yani lojik işlemi $S_0$ ve $C_{in}$ seçer (ör. 1X10: $S_0 = 1$, $C_{in} = 0$, XOR).
- Fonksiyon birimi (ekrandan, 01:40:00)
  - FS 0000–0111 aritmetik ($F = A$, $A+1$, $A+B$, $A+B+1$, $A+\overline{B}$, $A+\overline{B}+1$, $A-1$, $A$), 1000–1011 lojik ($A \wedge B$, $A \vee B$, $A \oplus B$, $\overline{A}$), 1100–1110 kaydırıcı ($F = B$, sr B, sl B). Kaydırıcı satırlarında MF select = 1 ve G select = XXXX; ALU satırlarında H select = XX.
- Kontrol kelimeleri (ekrandan, 02:10:00 ve 02:25:00)

  | Mikro işlem | DA | AA | BA | MB | FS | MD | RW |
  |---|---|---|---|---|---|---|---|
  | $R1 \leftarrow R2 - R3$ | 001 | 010 | 011 | 0 | 0101 | 0 | 1 |
  | $R4 \leftarrow \mathrm{sl}\ R6$ | 100 | XXX | 110 | 0 | 1110 | 0 | 1 |
  | $R7 \leftarrow R7 + 1$ | 111 | 111 | XXX | X | 0001 | 0 | 1 |
  | $R1 \leftarrow R0 + 2$ | 001 | 000 | XXX | 1 | 0010 | 0 | 1 |
  | Data out $\leftarrow R3$ | XXX | XXX | 011 | 0 | XXXX | X | 0 |
  | $R4 \leftarrow$ Data in | 100 | XXX | XXX | X | XXXX | 1 | 1 |
  | $R5 \leftarrow 0$ | 101 | 000 | 000 | 0 | 1010 | 0 | 1 |

  - Kodlar ekrandaki Tablo 9-6 ve kodlama tablosundan çıkarılmıştır. $R1 \leftarrow R0 + 2$'de Constant in = 2 verilir.
- Komut biçimleri (ekrandan, 02:35:00)
  - `ADD R1, R2, R3`: Opcode (15–9), DR = R1 (8–6), SA = R2 (5–3), SB = R3 (2–0).
  - `ADD R1, R2, #3`: son üç bit sabittir (OP).
  - Jump/Branch biçiminde 6 bitlik AD ikiye bölünür: sol 3 bit 8–6'da, sağ 3 bit 2–0'da. 16 = 010000 için sol kısım 010, sağ kısım 000 olur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
