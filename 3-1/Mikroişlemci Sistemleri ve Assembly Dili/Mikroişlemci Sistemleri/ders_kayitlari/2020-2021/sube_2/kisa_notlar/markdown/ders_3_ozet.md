# Ders 3 Çalışma Özeti: Basit Giriş-Çıkış Birimleri ve 8255 PPI

## Genel Konular

- Basit çıkış birimi: 8 LED ile 0F000H adresine yerleştirilmiş çıkış birimi
  - Mikroişlemci dış dünyadaki bir birimle (bellek ya da giriş-çıkış) konuşmak için önce adres yoluna adresi koyar, bu adresle ilgili entegrenin chip select (enable) ucunu aktif eder, sonra veri yolundan okur ya da yazar.
  - Devrede 8086'nın D0-D7 hatları bir 74245 tampon/alıcı-verici entegresinden geçip LED'lere gider. 74245'in DIR ucu 5V'a (lojik 1) bağlıdır, yani veri A tarafından B tarafına (işlemciden LED'lere) akar (ekrandan, 00:15:00).
  - 74245'in E ucu aktif düşüktür. Bu ucu süren NAND kapısının girişlerine A15-A12 doğrudan, A11-A0 terslenerek (bubble ile) bağlanır. Böylece yalnız 0F000H adresinde NAND çıkışı 0 olur ve entegre seçilir. Ayrıca $\overline{WR}+M/\overline{IO}$ sinyali de kapıya girer: yalnız giriş-çıkış yazma çevriminde birim çalışır (ekrandan, 00:20:00).
  - "On-off on-off" deseni için 55H gönderilir: `mov al, 55h`, `mov dx, 0F000h`, `out dx, al` (ekrandan, 00:15:00).
- Basit giriş birimi: 8 düğme ile 0F000H adresine yerleştirilmiş giriş birimi
  - Aynı 74245 kullanılır ama DIR = 0 verilir, böylece veri B'den A'ya (düğmelerden işlemciye) akar. Enable koşulu bu kez $\overline{RD}+M/\overline{IO}$ ile kurulur (ekrandan, 00:30:00).
  - Düğmeler pull-up dirençlerle 5V'a bağlıdır. Basılmayan düğme 1, basılan düğme 0 okunur. Bu yüzden her zaman 0 kontrol edilir.
  - Okuma: `mov dx, 0F000h` ve `in al, dx`. Sürekli izleme için `L1: in al, dx / cmp al, 0FFh / je L1` döngüsü kurulur. Hiçbir düğmeye basılmazsa AL = 0FFH olur ve döngü sürer; örneğin en alt bitteki düğmeye basılınca AL = 0FEH olur ve program döngüden çıkar (ekrandan, 00:30:00).
- Aynı adrese giriş ve çıkış birimi koyma, adres değiştirme, 16 bitlik çıkış birimi
  - Aynı adreste hem okuma hem yazma doğrudan yapılamaz; yön ve seçim ek lojikle ayrılmalıdır.
  - Birimi 0F001H'ye taşımak için A0 girişindeki ters çevirici kaldırılır, A0 doğrudan NAND'a bağlanır.
  - 16 bitlik çıkış birimi için iki 74245 kullanılabilir (biri D0-D7, diğeri D8-D15). Diğer yol BHE (Bus High Enable) sinyalini seçim lojiğine katmaktır.
- Çevre birimlerinin kontrolü: polling ve interrupt
  - Polling'de çevre birimi bir çevrim içinde sürekli kontrol edilir; aranan durum oluşmuşsa işlem yapılır. İki türü vardır: priority polling (öncelikli birim her seferinde önce kontrol edilir) ve round robin polling (birimler sırayla okunur, sonra başa dönülür) (ekrandan, 00:35:00).
  - Interrupt'ta çevre birimi ayarlanır, işlemci sürekli kontrol etmez; aranan durum oluşunca çevre birimi işlemciyi uyarır.
- 8255 PPI (Programmable Peripheral Interface)
  - TTL uyumlu herhangi bir G/Ç cihazını mikroişlemciye bağlamak için kullanılır. 3 adet 8 bitlik genel amaçlı port (A, B, C) içerir ve 8 bitlik veri yolu genişliğine sahiptir (ekrandan, 00:40:00).
  - "Programlanabilir" olması, davranışının kontrol kelimesiyle değiştirilebilmesi demektir. 74245'teki DIR ucunun işini 8255'te programlama yapar.
  - Port A ve Port B 8 bit giriş ya da 8 bit çıkış olarak kullanılır. Port C ise üst (PCH/PC upper, Grup A) ve alt (PCL/PC lower, Grup B) 4'er bitlik iki parça halinde ayrı ayrı programlanabilir; Mod 1 ve Mod 2'de kontrol ve durum sinyali olarak kullanılır (ekrandan, 00:50:00).
- 8255'in A1-A0 uçları ve port seçimi
  - 8255'in kendi A1, A0 uçları entegrenin iç yazmaç seçme uçlarıdır; mikroişlemcinin A1, A0 adres hatlarıyla aynı şey değildir.
  - $\overline{CS}=0$ iken: A1A0 = 00 Port A, 01 Port B, 10 Port C, 11 kontrol kelimesi. $\overline{RD}=0$ ise seçilen port veri yoluna okunur; $\overline{WR}=0$ ise veri yolundaki değer seçilen porta (11 durumunda kontrol yazmacına) yazılır (ekrandan, 00:45:00).
- 16 bitlik veri yolunda 8 bitlik çevre birimi ve adres çözme örnekleri
  - Başlangıç adresi F8H, yalnız çift adresler: Port A = F8H, Port B = FAH, Port C = FCH, kontrol = FEH. A0 hep 0 kaldığı için 8255'in A1-A0'ına işlemcinin A2-A1 hatları bağlanır (ekrandan, 00:55:00).
  - Aynı örneğin 74138 dekoderli devresi: A5, A4, A3 dekoderin seçme girişlerine; $M/\overline{IO}$ ve A0 aktif düşük enable'lara; A7 ve A6'nın AND'i aktif yüksek enable'a bağlanır. Dekoderin 7 numaralı çıkışı 8255'in $\overline{CS}$ ucuna gider (ekrandan, 01:05:00).
  - Başlangıç adresi F9H, yalnız tek adresler: F9H, FBH, FDH, FFH. Tasarım aynıdır; fark yalnız A0'ın 1 olduğunda enable vermesidir (A0 terslenerek bağlanır).
  - Başlangıç C0H, tek ve çift adresler birlikte: C0H, C1H, C2H, C3H. Bu kez işlemcinin A1-A0'ı doğrudan 8255'in A1-A0'ına gider; veri ise A0 ve BHE ile iki 74245 üzerinden alt (D0-D7) ya da üst (D8-D15) sekizliye yönlendirilir (ekrandan, 01:10:00 ve 01:15:00).
  - BHE ve A0: BHE = 0, A0 = 1 iken tek adresteki veri D8-D15 üzerinden; BHE = 1, A0 = 0 iken çift adresteki veri D0-D7 üzerinden aktarılır.
- 8255 kontrol kelimesi ve Mod 0
  - D7 = 1 ise mod seçme (mode set flag), D7 = 0 ise bit set/reset modu. D6-D5 Grup A modu (00 Mod 0, 01 Mod 1, 1X Mod 2), D4 Port A, D3 Port C üst, D2 Grup B modu (0 Mod 0, 1 Mod 1), D1 Port B, D0 Port C alt. Yön bitlerinde 1 = giriş, 0 = çıkış (ekrandan, 01:20:00).
  - Örnek: 1001 0011 = 93H. Mod 0, Port A giriş, Port C üst çıkış, Port B giriş, Port C alt giriş (ekrandan, 01:20:00).
  - Örnek: 1000 0001 = 81H. Mod 0, Port A, Port C üst ve Port B çıkış, Port C alt giriş.
  - Bit set/reset modunda D3-D1 bitleri Port C'nin hangi bitinin set ya da reset edileceğini ikili sayı olarak belirtir.
  - Mod 0: basit giriş çıkış işlemleri içindir, protokol ya da handshaking yoktur. 2 adet 8 bitlik ve 2 adet 4 bitlik port vardır, herhangi bir port giriş ya da çıkış olabilir, toplamda 16 farklı G/Ç konfigürasyonu vardır (ekrandan, 01:25:00).
- Tuş takımı (keypad) ve 7 segment gösterge
  - Tuş takımı sütundan sürülüp satırdan okunur (tarama). Pull-up dirençli yapıda taranan sütuna 0 verilir ve satırlarda 0 aranır; pull-down dirençli yapıda sütuna 1 verilir ve satırlarda 1 aranır (ekrandan, 01:30:00).
  - 7 segmentte ortak anotlu yapıda segment 0 ile yanar, 1 ile söner; ortak katotlu yapıda 1 ile yanar. "0" rakamı için (sıra h g f e d c b a) ortak anotta 1100 0000 = C0H, ortak katotta 0011 1111 = 3FH gönderilir.
- Proteus örnekleri (8255 adresleri 60H, 62H, 64H, 66H)
  - Proteus'taki örnek devrede 74LS137 dekoderin A, B, C girişlerine A5, A6, A7 bağlıdır; Y3 çıkışı 8255'i seçer. Adres bitleri A7..A0 = 0110 0xx0 olur: Port A 60H, Port B 62H, Port C 64H, kontrol 66H (ekrandan, 01:45:00).
  - Tuş takımı örneği: kontrol kelimesi 81H 66H'ya yazılır, Port A'ya 0FDH yazılarak ikinci sütun taranır, Port C okunur ve `test al, 02h` ile 5 tuşu kontrol edilir (ekrandan, 01:45:00).
  - 4 düğme 4 LED örneği: düğmeler PC0-PC3'te (pull-up), LED'ler PC4-PC7'de. Okunan değer 0F0H ile OR'lanır, 0FFH ile karşılaştırılır, fark varsa 4 bit sola kaydırılıp Port C'ye yazılır ve basılan düğmenin LED'i söner (ekrandan, 02:05:00).
  - 7 segment örneği: kontrol kelimesi 80H (bütün portlar çıkış), Port B'ye C0H yazılarak ortak anotlu göstergede 0 gösterilir (ekrandan, 02:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- 8255'in A0-A1 uçlarının mikroişlemcinin A0-A1 adres hatlarıyla karıştırılmaması defalarca vurgulandı. Bunlar entegrenin kendi port seçme uçlarıdır; işlemcinin hangi hattının bağlanacağı adres düzenine göre seçilir.
- Düğme okumada her zaman 0 kontrol edilir, çünkü pull-up dirençli yapıda basılmayan düğme 1 okunur.
- Bir kontrol kelimeli entegre (8255, 8254 ve ileride kesme denetleyicisi gibi) kullanılmadan önce ilk iş kontrol kelimesini göndermektir.
- A0 çift-tek adres ayrımını verir ve tasarımda ayrı bir enable gibi kullanılır. Bu nokta "çok kritik" diye vurgulandı.
- Adres çözme sorularının tek bir doğru çözümü yoktur. Dekoderle ya da kapılarla farklı ama doğru tasarımlar yapılabilir. Amaç doğru adreste chip select üretmek ve port seçme uçlarını doğru hatlara bağlamaktır.
- Pull-up ve pull-down tuş takımı yapısını ve ortak anot-ortak katot farkını anlamak önemlidir; gönderilecek veri buna göre değişir.
- Entegre doğruluk tablolarını ezberlemek gerekmez; dersin "arayüzler" dokümanında hepsi vardır. Önemli olan mantığı anlamaktır.

## Kısa Tekrar Notları

- 74245: DIR = 1 → A'dan B'ye (yazma), DIR = 0 → B'den A'ya (okuma); $\overline{E}=0$ → aktif.
- Basit çıkış: `mov al, 55h / mov dx, 0F000h / out dx, al`.
- Basit giriş: `L1: in al, dx / cmp al, 0FFh / je L1`; basılan düğme 0 okunur.
- IN/OUT komutlarında port adresi DX'tedir (16 bit); 8 bitlik veri AL ile taşınır.
- Polling: priority ve round robin; interrupt: çevre birimi işlemciyi uyarır.
- 8255: 3 port × 8 bit; Port C = üst 4 bit (Grup A) + alt 4 bit (Grup B).
- 8255 A1A0: 00 Port A, 01 Port B, 10 Port C, 11 kontrol kelimesi.
- F8H çift adresler: F8, FA, FC, FE; işlemcinin A2-A1'i 8255'in A1-A0'ına.
- C0H ardışık adresler: C0, C1, C2, C3; işlemcinin A1-A0'ı doğrudan, veri BHE ve A0 ile iki sekizliye.
- Kontrol kelimesi: D7 = 1 mod seçme; D6-D5 Grup A modu; D4 PA; D3 PC üst; D2 Grup B modu; D1 PB; D0 PC alt; 1 = giriş.
- 93H: PA giriş, PCU çıkış, PB giriş, PCL giriş. 81H: yalnız PCL giriş. 80H: hepsi çıkış.
- Ortak anot "0" = C0H, ortak katot "0" = 3FH.
- `test al, 02h` AND gibi çalışır ama sonucu saklamaz, yalnız bayrakları değiştirir; sonuç 0 ise ZF = 1 olur ve `jz` dallanır.

## Detaylı Açıklamalar

- Adres çözmenin mantığı
  - Bir entegreyi belirli bir adrese "yerleştirmek", o adres adres yoluna konduğunda entegrenin chip select ucunu aktif eden bir lojik kurmak demektir. 0F000H örneğinde 16 bitlik adres 1111 0000 0000 0000'dır. NAND kapısının çıkışı yalnız bütün girişleri 1 iken 0 olur; bu yüzden 1 olması gereken A15-A12 doğrudan, 0 olması gereken A11-A0 terslenerek kapıya girer. Kapıya ayrıca $\overline{WR}+M/\overline{IO}$ (çıkışta) ya da $\overline{RD}+M/\overline{IO}$ (girişte) sinyali eklenir; bu sinyal yalnız giriş-çıkış çevriminde ve doğru yönde 0 olur. Aynı adres lojiği $M/\overline{IO}$ terslenmeden kurulursa bu kez bir bellek birimi seçilir; böylece aynı adres değeri hem bellek hem G/Ç için ayrı ayrı kullanılabilir (yalıtılmış G/Ç).
  - Bu çizim yalnız adreslemenin mantığını göstermek içindir. Gerçek 8086 devresinde adres ve veri hatları ortak olduğu için önce adresin latch (74273 gibi) ile tutulması gerekir.
- IN/OUT ve DX
  - Bir öğrencinin sorusu üzerine, `mov dx, 0F000h` komutunda adresin 20 bit değil 16 bit olduğu açıklandı. Baştaki 0, harfle başlayan onaltılık sayıların assembler tarafından sayı olarak tanınması için yazılır.
  - Ders sonrası not: Hoca bu sırada DX'in DS ile birleşerek fiziksel adres oluşturduğunu söyledi. Doğrusu büyük olasılıkla şudur: IN/OUT komutlarında segment kullanılmaz, DX doğrudan 16 bitlik port adresini verir ve G/Ç çevriminde A16-A19 kullanılmaz.
- 8255 ile adres tasarımı
  - 8255'in dört yazmacı (Port A, B, C ve kontrol) dört ayrı adres ister. Yalnız çift adres kullanılacaksa işlemcinin A0'ı hep 0 kalır, bu yüzden port seçimi için A2-A1 kullanılır. F8H örneğinde A1-A0'ı 8255'e bağlamayı denemek işe yaramaz: kontrol kelimesi için 11 vermek adresi FBH, Port B için 01 vermek F9H yapar; bunlar tek adreslerdir ve soru yalnız çift adres istemektedir.
  - Dekoderli çözümde A0 dekoderin aktif düşük bir enable'ına bağlanır, böylece yalnız çift adreslerde seçim olur. Tek adresler istenirse A0 bir ters çeviriciden geçirilir. Dekoderin enable uçlarındaki tersleme dekoderin kendi özelliğidir; tasarımcı yalnız dışarıdaki bağlantıları seçer.
  - Ardışık adreslerde (C0H-C3H) A1-A0 doğrudan 8255'e bağlanır. İşlemcinin 16 bitlik veri yolunda çift adresler alt sekizliye, tek adresler üst sekizliye düştüğü için, 8255'in 8 bitlik veri yolu iki 74245 üzerinden D0-D7'ye ve D8-D15'e bağlanır. Bu tamponların enable'ları dekoder çıkışı ile A0 ve BHE sinyallerinden üretilir.
  <!-- BELİRSİZ: C0H örneğindeki iki 74245'in OE# uçlarını süren OR kapılarının giriş bağlantıları karede tam seçilemiyor; hoca da şemadaki "Y0" etiketinin anlamından emin olmadığını söyledi. -->
- Kontrol kelimesinin kullanımı
  - A1A0 = 11 iken veri yoluna yazılan bayt bir port değeri değil, 8255'in davranışını belirleyen programdır. Hoca bunu BIOS ayarlarının bir anakart atlamasıyla programlanabilmesine benzetti. Program akışında önce kontrol kelimesi kontrol adresine `out` ile yazılır, sonra portlar kullanılır.
  - Grup A ve Grup B için ayrı mod seçme bitleri vardır; böylece iki grup farklı modlarda çalışabilir. Mod 2 handshake gerektirdiği ve iki grubun birlikte çalışmasını istediği için yalnız Grup A'da vardır.
- Tuş takımı örneğinin işleyişi
  - Port A çıkıştır ve sütunları sürer; Port C alt dört biti giriştir ve satırları okur. 0FDH = 1111 1101 ile yalnız PA1'e bağlı ikinci sütun 0 yapılır. Bu sütundaki 5 tuşuna basılırsa ilgili satır 0 okunur, `test al, 02h` sonucu 0 olur, ZF = 1 olur ve program `TUS_VAR` etiketine dallanıp BL'ye 0FFH yazar.
  - Aynı sütundaki 8 tuşu istenirse sütun taraması değişmez, test maskesi 04H olur (satır C'nin biti).
- 4 düğme 4 LED örneğinin işleyişi
  - Önce 81H kontrol kelimesi 66H'ya yazılır, sonra 0FFH Port C'ye (64H) yazılarak bütün LED'ler yakılır. Döngüde Port C okunur, `or al, 0F0h` ile LED bitleri 1'e çekilerek yalnız düğme bitlerine bakılır, 0FFH ile karşılaştırılır. Fark varsa `mov cl, 4` ve `shl al, cl` ile düğme bitleri LED bitlerinin yerine kaydırılır ve Port C'ye yazılır; basılan düğmenin 0'ı aynı sıradaki LED'i söndürür.
  - Ders sonrası not: Hoca anlatırken maskeyi "0F" diye okudu; ekranda kod `or al, 0F0h` biçimindedir (ekrandan, 02:05:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
