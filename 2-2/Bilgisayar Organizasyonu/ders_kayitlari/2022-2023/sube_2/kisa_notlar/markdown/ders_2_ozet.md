# Ders 2 Çalışma Özeti

## Genel Konular

- Ders, lojik devreler dersinden gereken kombinasyonel ve ardışıl yapı taşlarının tekrarıdır. Hem tekrar hem de dersin sonunda kurulacak tek çevrimli bilgisayarın (single cycle computer) ALU'su ve bellek adresleme birimleri için hazırlıktır. Anlatım İngilizce slaytlar ve beyaz tahta üzerinde el çizimiyle yürür.
- Dekoderler
  - Enable (bazı kaynaklarda chip select) ucu pasifse bütün çıkışlar 0 olur. Enable aktifken girişteki ikili sayının ondalık karşılığı olan çıkış aktif olur.
  - 2x4 dekoderin her çıkışı bir mintermdir: $y_0 = En\,\bar w_1 \bar w_0$, $y_1 = En\,\bar w_1 w_0$, $y_2 = En\,w_1 \bar w_0$, $y_3 = En\,w_1 w_0$ (ekrandan, 00:10:00).
  - Tasarlanan devre bir kutu (blok) içine alınıp iç yapısı düşünülmeden kullanılır. Buna soyutlama (abstraction) denir; soyut bloklarla daha büyük bloklar kurmaya hiyerarşik tasarım denir.
  - Aktif 0 çıkışlı 3x8 dekoderde seçilen çıkış 0, diğerleri 1 olur. Her çıkış bir maksterm verir: $Y_0 = A + B + C$, $Y_1 = \bar A + B + C$, ..., $Y_7 = \bar A + \bar B + \bar C$ (girişler $C$ en anlamlı olacak biçimde $CBA$).
  - Beş tane 2x4 dekoderle 4x16 dekoder kurulur (dekoder ağacı). Üst katmandaki dekoder $w_3 w_2$ ile alt katmandaki dört dekoderden birinin enable'ını açar, o dekoder de $w_1 w_0$ ile çıkışı seçer (ekrandan, 00:20:00).
- Dekoderle lojik fonksiyon gerçekleme
  - Aktif 1 çıkışlı dekoder mintermleri hazır verir. Fonksiyonun 1 olduğu satırların çıkışları bir OR kapısına bağlanır.
  - Tam toplayıcı 3x8 dekoderle: $C_{out} = \sum m(3,5,6,7)$, $S = \sum m(1,2,4,7)$, iki OR kapısı (ekrandan, 00:35:00).
  - Aktif 0 çıkışlı dekoderle fonksiyonun 0 olduğu satırların çıkışları bir AND kapısına bağlanır (makstermlerin çarpımı): $C_{out}$ için 0, 1, 2, 4; $S$ için 0, 3, 5, 6 numaralı çıkışlar.
- Demultiplexer (DEMUX)
  - MUX'un tersidir: tek veri girişini $\log_2 n$ seçim ucuyla $n$ çıkıştan birine yönlendirir, diğer çıkışlar 0 olur (ekrandan, 00:40:00).
  - 1x4 DEMUX: $Q_0 = \bar S_1 \bar S_0 A$, $Q_1 = \bar S_1 S_0 A$, $Q_2 = S_1 \bar S_0 A$, $Q_3 = S_1 S_0 A$; her çıkış üç girişli bir AND kapısıdır (ekrandan, 00:45:00).
- Enkoder ve öncelik enkoderi
  - $2^n \times n$ enkoder dekoderin tersidir. Girişlerden yalnız birinin 1 olduğu varsayılır, çıkış o girişin numarasının ikili karşılığıdır.
  - 4x2 enkoderde 16 satırdan yalnız 4'ü tanımlıdır, kalan 12'si don't care'dir. Karnaugh haritasıyla $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$ bulunur; $w_0$ hiç kullanılmaz (ekrandan, 01:00:00).
  - Öncelik enkoderinde birden fazla giriş 1 olabilir; en yüksek öncelikli (en anlamlı) giriş kodlanır. Hiçbir giriş 1 değilse geçerlilik çıkışı $z = 0$ olur. Mikroişlemcilerde birden fazla kesme geldiğinde öncelikli olanı seçmek için kullanılır (ekrandan, 01:05:00).
- Toplayıcılar
  - Yarım toplayıcı: $C_{out} = AB$, $S = \bar A B + A \bar B = A \oplus B$. Elde girişi olmadığı için ardışık bağlanamaz.
  - Tam toplayıcı: $C_{out} = C_{in}(A \oplus B) + AB$, $S = A \oplus B \oplus C_{in}$ (ekrandan, 01:30:00).
  - İki yarım toplayıcı ve bir OR kapısıyla tam toplayıcı kurulur. OR kapısının yerine üçüncü bir yarım toplayıcı konup onun $S$ çıkışı alınırsa yalnız yarım toplayıcılarla da kurulabilir (ekrandan, 01:40:00).
- Çok bitli bloklar
  - Kablo üstüne çapraz çizgi ve sayı yazmak o hattın çok bitli bir yol (bus) olduğunu gösterir.
  - 8 bitlik 4x1 MUX, sekiz tane 1 bitlik 4x1 MUX'un seçim uçları ortak bağlanarak kurulur; her MUX bir bit dilimini (bit slice) seçer.
  - 16 bitlik ripple-carry toplayıcı, 16 tam toplayıcının eldeleri zincirlenerek kurulur. Girişte ve çıkışta elde tek bittir (ekrandan, 01:55:00).
  - İki tane 16 bitlik toplayıcıyla 32 bitlik toplayıcı: alt 16 bit ilkine, üst 16 bit ikincisine verilir, ilkinin $C_{out}$'u ikincinin $C_{in}$'ine bağlanır.
- Toplayıcı/çıkarıcı birimi
  - $A - B = A + \bar B + 1$ (ikiye tümleyen). $B$'nin her biti, Add/Sub kontrol biti ile XOR'lanır; aynı kontrol biti $c_0$ elde girişine de verilir. Kontrol 0 ise toplama, 1 ise çıkarma yapılır (ekrandan, 02:00:00).
- Eşitlik karşılaştırıcısı
  - Her bit çifti XOR'lanır, XOR çıkışları bir NOR kapısına girer. Sayılar eşitse bütün XOR çıkışları 0, NOR çıkışı 1 olur (ekrandan, 02:20:00).
- Üç durumlu tampon (tri-state buffer)
  - $e = 1$ iken çıkış girişe eşittir; $e = 0$ iken çıkış yüksek empedanstır (Z), yani açık devre gibidir (ekrandan, 02:25:00).
  - Birden fazla bloğun çıkışı aynı hatta bağlanacaksa her birinin ucuna tri-state buffer konur; aynı anda yalnız biri etkin edilir.
  - Aktif 0 enable'lı ve çıkışı terslenmiş türleri de vardır.
- Ardışıl devreler
  - Ardışıl devre, kombinasyonel devreye ek olarak durum tutan hafıza elemanları (flip-flop) ve geri besleme içerir. Hafıza elemanının içindeki değer şimdiki durum $S(t)$, işlem sonrası değer sonraki durum $S(t+1)$'dir (ekrandan, 02:30:00).
  - Latch seviye tetiklemelidir (clock 1 olduğu sürece giriş çıkışa yansır); flip-flop kenar tetiklemelidir (genelde yükselen kenarda girişi alır, sembolünde clock ucunda çentik vardır).
  - D-FF: yükselen kenarda $Q = D$, diğer zamanlarda eski durum korunur. T-FF: $T = 0$ ise durum korunur, $T = 1$ ise tersine döner. JK-FF: 00 korur, 01 sıfırlar, 10 birler, 11 tersler (ekrandan, 02:40:00).
  - Preset (set) ve clear (reset) uçları flip-flopun başlangıç değerini atamak içindir.
  - Senkron tasarımda bütün bloklar aynı saat işaretiyle çalışır. Asenkron clear çıkışı hemen 0 yapar; senkron clear ise saatin yükselen kenarında 0 yapar (ekrandan, 02:45:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Dekoder çıkışları minterm (aktif 1) ya da maksterm (aktif 0) verir
  - Bu sayede tek bir dekoder ve bir OR ya da AND kapısıyla her fonksiyon gerçeklenebilir. Bir sonraki konudaki programlanabilir lojik (PLD, FPGA) da aynı mantığa dayanır.
- Soyutlama ve hiyerarşik tasarım
  - Bir blok bir kez tasarlandıktan sonra içindeki kapılar, akımlar düşünülmez; blok kutu olarak daha büyük tasarımda kullanılır. 4x16 dekoder, çok bitli MUX ve 32 bitlik toplayıcı bu yolla kuruldu.
- Elde tek bittir
  - 16 bitlik toplayıcının $C_{in}$ ve $C_{out}$ uçları 16 bit değil, 1 bittir. Hoca bunun sık yapılan bir yanlış olduğunu söyledi.
- Ripple-carry toplayıcının sorunu gecikmedir
  - Bütün tam toplayıcılar aynı anda çalışmaya başlar, ama her elde bir öncekinin kapı gecikmesinden sonra kesinleşir. Sonuç ancak bütün elde zinciri kararlı hale gelince doğrudur. Zaman sorunu yoksa tasarım iyidir.
- Aynı hatta iki çıkış doğrudan bağlanmaz
  - Biri 0, diğeri 1 verirse birinden diğerine akım akar. Bu yüzden tri-state buffer ile yalnız biri hatta bağlı tutulur.
- Senkron tasarım tercih edilir
  - Bütün bloklara aynı saat verilir; asenkron tasarımdan olabildiğince kaçınılır.

## Kısa Tekrar Notları

- $n \times 2^n$ dekoder: girişin ondalık karşılığı olan çıkış aktif; enable pasifse hepsi 0.
- Aktif 1 dekoder + OR → mintermlerin toplamı; aktif 0 dekoder + AND → makstermlerin çarpımı.
- Tam toplayıcı: $C_{out} = \sum m(3,5,6,7)$, $S = \sum m(1,2,4,7)$.
- 4x16 dekoder = 5 tane 2x4 dekoder.
- 1x4 DEMUX: $Q_i$ = seçim uçlarının mintermi $\cdot$ veri girişi.
- 4x2 enkoder: $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$.
- Öncelik enkoderi: en anlamlı 1 kazanır, $z$ geçerlilik çıkışı.
- Yarım toplayıcı: $AB$, $A \oplus B$. Tam toplayıcı: $AB + C_{in}(A \oplus B)$, $A \oplus B \oplus C_{in}$.
- Tam toplayıcı = 2 HA + OR = 3 HA.
- $A - B = A + \bar B + 1$: XOR'lar ve $c_0$ = Add/Sub kontrolü.
- Eşitlik: bit bit XOR, sonra NOR.
- Tri-state: $e = 0$ → Z (açık devre).
- Latch seviye, flip-flop kenar tetiklemeli.
- Asenkron clear hemen, senkron clear saat kenarında etkili.

## Detaylı Açıklamalar

- **Dekoderle tam toplayıcı.** Tam toplayıcının doğruluk tablosunda $C_{out}$ 3, 5, 6 ve 7 numaralı satırlarda, $S$ ise 1, 2, 4 ve 7 numaralı satırlarda 1'dir. $A$, $B$, $C_{in}$ dekoderin girişlerine en anlamlıdan başlayarak yukarıdan aşağı bağlanır. Aktif 1 çıkışlı dekoderin $Y_i$ çıkışı $i$ numaralı mintermi verdiği için $Y_3, Y_5, Y_6, Y_7$ bir OR kapısına bağlanınca $C_{out} = \bar A B C_{in} + A \bar B C_{in} + A B \bar C_{in} + A B C_{in}$ elde edilir; $Y_1, Y_2, Y_4, Y_7$ başka bir OR kapısına bağlanınca $S$ elde edilir. Bir öğrencinin sorduğu gibi bu ifadeler Karnaugh haritasıyla sadeleşebilir, ama dekoder mintermleri zaten hazır verdiği için tasarım daha kolaydır. Aktif 0 çıkışlı dekoder kullanılırsa her çıkış bir maksterm olur; bu durumda fonksiyonun 0 olduğu satırlar seçilir ve AND kapısıyla birleştirilir: $C_{out}$ için 0, 1, 2, 4; $S$ için 0, 3, 5, 6.
- **4x16 dekoderin testi.** Giriş $w_3 w_2 w_1 w_0 = 0011$ ise beklenen çıkış $y_3$'tür. Üst dekoderin girişi $w_3 w_2 = 00$ olduğu için yalnız ilk alt dekoderin enable'ı 1 olur, diğer üçü pasifleşir. İlk alt dekoder $w_1 w_0 = 11$ ile kendi 3 numaralı çıkışını, yani $y_3$'ü seçer. Giriş $1000$ olursa üst dekoder $10$ ile üçüncü alt dekoderi açar, o da $00$ ile kendi ilk çıkışını, yani $y_8$'i seçer. En anlamlı bitteki tek bir değişim seçilen çıkışı 0'dan 8'e götürür.
- **4x2 enkoderin sadeleştirilmesi.** Minterm ile yazılırsa $y_0 = \bar w_3 \bar w_2 w_1 \bar w_0 + w_3 \bar w_2 \bar w_1 \bar w_0$ gibi karmaşık bir ifade çıkar. Oysa 4 girişle 16 satır olabilecekken yalnız 4'ü tanımlıdır; kalan 12 satır don't care'dir. Karnaugh haritasına iki 1, iki 0 ve 12 tane X konunca dörder ve sekizer kutulu büyük gruplar alınabilir ve $y_0 = w_1 + w_3$, $y_1 = w_2 + w_3$ bulunur. Slayttaki devre de tam olarak iki OR kapısıdır; $w_0$ ucu boşta kalır (ekrandan, 00:50:00 ve 01:00:00).
- **Yarım toplayıcılardan tam toplayıcı.** Tam toplayıcı üç biti toplar. İlk yarım toplayıcı $A$ ile $B$'yi toplar, ikinci yarım toplayıcı onun $S$ çıkışını $C_{in}$ ile toplar; ikinci toplayıcının $S$ çıkışı tam toplayıcının $S$ çıkışıdır. İki yarım toplayıcının eldeleri bir OR kapısıyla birleşince $C_{out}$ elde edilir. Örneğin $A=0, B=1, C_{in}=1$ için ilk toplayıcı $S=1, C=0$, ikinci toplayıcı $S=0, C=1$ verir; sonuç $S=0, C_{out}=1$'dir. Lojik kapı kullanmak yasaksa OR kapısının yerine üçüncü bir yarım toplayıcı konur ve onun $S$ çıkışı alınır, çünkü iki elde aynı anda 1 olamaz ve bu durumda XOR, OR ile aynı sonucu verir.
- **Toplayıcı/çıkarıcı.** Çıkarma, ikiye tümleyenle toplamaya dönüştürülür: $-B = \bar B + 1$. XOR kapısının bir girişine 1 verilirse çıkış diğer girişin tersi, 0 verilirse aynısı olur. Bu yüzden $B$'nin her biti Add/Sub kontrol biti ile XOR'lanır; kontrol biti aynı zamanda $c_0$'a verilerek "+1" sağlanır. Böylece tek bir kontrol bitiyle aynı devre hem toplayıcı hem çıkarıcı olur.
- **Senkron clear'li D flip-flop.** Clear ve $D$ bir AND kapısından geçip flip-flopun $D$ girişine bağlanır. Clear 1 iken $D$ aynen geçer; clear 0 olunca flip-flopun girişi 0 olur ve bir sonraki yükselen kenarda $Q$ sıfırlanır. Asenkron clear ise saati beklemeden $Q$'yu hemen sıfırlar (ekrandan, 02:45:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
